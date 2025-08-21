package com.example.cartmate.Activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cartmate.Adapters.ProductAdapter;
import com.example.cartmate.R;
import com.example.cartmate.models.Product;

import java.util.ArrayList;
import java.util.List;

public class CategoryItemActivity extends AppCompatActivity {

    TextView categoryTitle;
    RecyclerView recyclerView;
    List<Product> productList = new ArrayList<>();
    String category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_item);

        categoryTitle = findViewById(R.id.categoryTitle);
        recyclerView = findViewById(R.id.recyclerView);

        category = getIntent().getStringExtra("category");
        categoryTitle.setText(category);

        if (category.equals("Fruits")) {
            productList.add(new Product("Apple", "₹120/kg", R.drawable.apple));
            productList.add(new Product("Banana", "₹50/dozen", R.drawable.banana));
            productList.add(new Product("Mango", "₹100/kg", R.drawable.mango));
        } else if (category.equals("Vegetables")) {
            productList.add(new Product("Tomato", "₹30/kg", R.drawable.tomatto));
            productList.add(new Product("Carrot", "₹40/kg", R.drawable.carrot));
            productList.add(new Product("Onion", "₹25/kg", R.drawable.onion));
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ProductAdapter(productList));
    }
}
