package com.example.cartmate.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.interfaces.ItemClickListener;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.cartmate.Activities.CategoryItemActivity;
import com.example.cartmate.Activities.PlaybackActivity;
import com.example.cartmate.Adapters.ProductAdapter;
import com.example.cartmate.Common.NetworkDetails;
import com.example.cartmate.NoInternetActivity;
import com.example.cartmate.R;
import com.example.cartmate.models.Product;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class HomeFragment extends Fragment {

    private ImageSlider imageSlider;
    private CardView cardFruits, cardVegetables;
    private Button shopNowBtn;
    private TextView greetingText;
    GridLayout glhome;

    String[] productNames = {
            "Fresh Mangoes", "Organic Tomatoes", "Basmati Rice", "California Almonds",
            "Farm Eggs", "Whole Wheat Atta", "Cow Ghee", "Fresh Milk (1L)",
            "Red Onions", "Green Chillies", "Groundnut Oil (Cold Pressed)", "Baby Spinach",
            "Sweet Corn Pack", "Masala Chai Mix", "Turmeric Powder", "Frozen Peas",
            "Garlic Cloves", "Choco Spread", "Instant Oats", "Dishwashing Liquid"
    };

    String[] productPrices = {
            "₹120/kg", "₹80/kg", "₹90/kg", "₹750/kg", "₹60/6 pcs", "₹45/kg",
            "₹500/litre", "₹55/litre", "₹30/kg", "₹25/100g", "₹160/litre",
            "₹35/bunch", "₹40/pack", "₹99/100g", "₹60/100g", "₹70/500g",
            "₹50/250g", "₹180/jar", "₹65/500g", "₹55/bottle"
    };

    String[] productDetails = {
            "Juicy Alphonso mangoes, handpicked for quality.",
            "Pesticide-free organic tomatoes fresh from farms.",
            "Long grain aromatic basmati rice ideal for biryani.",
            "Crunchy almonds sourced from California.",
            "Fresh farm eggs, high in protein.",
            "Stone-ground whole wheat flour, rich in fiber.",
            "Pure cow ghee with rich aroma and taste.",
            "Toned milk packed fresh daily.",
            "Firm red onions perfect for cooking.",
            "Spicy green chillies to add heat.",
            "Cold pressed oil, retains nutrients & flavor.",
            "Tender baby spinach, ready to cook.",
            "Boil & eat sweet corn, great for snacks.",
            "Blend of Indian spices for perfect chai.",
            "Organic haldi for health & flavor.",
            "Frozen green peas, no preservatives.",
            "Fresh garlic, strong aroma & flavor.",
            "Creamy chocolate spread for bread or roti.",
            "Instant oats, ready in minutes.",
            "Removes grease effectively, gentle on hands."
    };

    String[] productOffers = {
            "10% off", "5% off", "15% off", "20% off", "10% off", "8% off",
            "18% off", "5% off", "6% off", "12% off", "15% off", "10% off",
            "5% off", "25% off", "10% off", "5% off", "6% off", "15% off",
            "8% off", "10% off"
    };

    int[] productImages = {
            R.drawable.fresh_mangoes, R.drawable.tomatto, R.drawable.basmati_rice,
            R.drawable.california_almonds, R.drawable.farm_egg, R.drawable.whole_wheat_atta,
            R.drawable.cow_ghee, R.drawable.fresh_milk, R.drawable.red_onion,
            R.drawable.green_chillies, R.drawable.groundnut_oil, R.drawable.baby_spinach,
            R.drawable.sweet_corn, R.drawable.masala_chai, R.drawable.turmuric_powder,
            R.drawable.frozen_peace, R.drawable.garlic_clove, R.drawable.choco_spread,
            R.drawable.instant_oats, R.drawable.dishwashing_liquid
    };

    public HomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        imageSlider = view.findViewById(R.id.Ismain);
        cardFruits = view.findViewById(R.id.cvFruits);
        cardVegetables = view.findViewById(R.id.cvVeggies);
        shopNowBtn = view.findViewById(R.id.shopNowBtn);
        greetingText = view.findViewById(R.id.greetingText);
        glhome = view.findViewById(R.id.glhome);
        RecyclerView horizontalGridRecycler = view.findViewById(R.id.horizontalGridRecycler);

        greetingText.setText(getGreetingMessage());

        setupImageSlider();

        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2, GridLayoutManager.HORIZONTAL, false);
        horizontalGridRecycler.setLayoutManager(gridLayoutManager);

        List<Product> horizontalProducts = new ArrayList<>();
        horizontalProducts.add(new Product("Fresh Mangoes", "₹120/kg", R.drawable.fresh_mangoes));
        horizontalProducts.add(new Product("Organic Tomatoes", "₹80/kg", R.drawable.tomatto));
        horizontalProducts.add(new Product("Basmati Rice", "₹90/kg", R.drawable.basmati_rice));
        horizontalProducts.add(new Product("California Almonds", "₹750/kg", R.drawable.california_almonds));

        ProductAdapter horizontalAdapter = new ProductAdapter(horizontalProducts);
        horizontalGridRecycler.setAdapter(horizontalAdapter);

        cardFruits.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), CategoryItemActivity.class);
            intent.putExtra("category", "Fruits");
            startActivity(intent);
        });

        cardVegetables.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), CategoryItemActivity.class);
            intent.putExtra("category", "Vegetables");
            startActivity(intent);
        });

        shopNowBtn.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), CategoryItemActivity.class);
            intent.putExtra("category", "All");
            startActivity(intent);
        });

        LayoutInflater layoutInflater = LayoutInflater.from(getActivity());

        for (int i = 0; i < productNames.length; i++) {
            View productView = layoutInflater.inflate(R.layout.custum_list_products, null);

            ImageView ivProduct = productView.findViewById(R.id.ivCustomCourseImage);
            ImageView ivHeart = productView.findViewById(R.id.ivHeartIcon);
            TextView tvProductName = productView.findViewById(R.id.tvCustomCourseName);
            TextView tvProductOffer = productView.findViewById(R.id.tvCustomCourseOffer);
            TextView tvProductDetail = productView.findViewById(R.id.tvCustomCourseDetail);
            TextView tvProductPrice = productView.findViewById(R.id.tvCustomCoursePrice);

            ivProduct.setImageResource(productImages[i]);
            tvProductName.setText(productNames[i]);
            tvProductOffer.setText(productOffers[i]);
            tvProductDetail.setText(productDetails[i]);
            tvProductPrice.setText(productPrices[i]);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = ViewGroup.LayoutParams.MATCH_PARENT;
            params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            params.setMargins(16, 16, 16, 16);
            productView.setLayoutParams(params);

            glhome.addView(productView);
        }

        return view;
    }

    private String getGreetingMessage() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        String greeting;
        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning";
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon";
        } else if (hour >= 17 && hour < 21) {
            greeting = "Good Evening";
        } else {
            greeting = "Good Night";
        }

        return greeting + ", " + "Afraz" + "! What would you like to order today?";
    }

    private void setupImageSlider() {
        ArrayList<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.ic_grocery_banner, ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.image1, ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.image2, ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.image3, ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.ic_grocery_banner, ScaleTypes.CENTER_CROP));

        imageSlider.setImageList(slideModels, ScaleTypes.CENTER_CROP);

        imageSlider.setItemClickListener(new ItemClickListener() {
            @Override
            public void onItemSelected(int position) {
                Intent intent = new Intent(getContext(), PlaybackActivity.class);
                intent.putExtra("slideIndex", position);
                startActivity(intent);
            }

            @Override
            public void doubleClick(int i) {
            }
        });
    }

    @Override
    public void onStart() {
        super.onStart();
        if (!NetworkDetails.isConnectedToInternet(requireContext())) {
            Intent intent = new Intent(requireContext(), NoInternetActivity.class);
            startActivity(intent);
        }
    }
}
