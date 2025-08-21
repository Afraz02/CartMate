package com.example.cartmate.fragments;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.speech.tts.Voice;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cartmate.Common.NetworkDetails;
import com.example.cartmate.R;
import com.example.cartmate.models.Product;
import com.example.cartmate.Adapters.ProductAdapter;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SearchFragment extends Fragment {

    private EditText searchInput;
    private ImageButton searchButton;
    private RecyclerView searchRecyclerView;
    public ProductAdapter productAdapter;
    private final List<Product> fullProductList = new ArrayList<>();

    private static final int REQUEST_CODE_SPEECH_INPUT = 1;
    private TextToSpeech textToSpeech;

    public SearchFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_search, container, false);

        searchInput = view.findViewById(R.id.searchInput);
        searchButton = view.findViewById(R.id.searchButton);
        searchRecyclerView = view.findViewById(R.id.searchRecyclerView);

        searchRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        productAdapter = new ProductAdapter(new ArrayList<>());
        searchRecyclerView.setAdapter(productAdapter);

        loadSampleProducts();

        searchButton.setOnClickListener(v -> {
            // Check internet before doing speech search
            if (!NetworkDetails.isConnectedToInternet(getContext())) {
                showNoInternetSnackbar(v);
                return;
            }

            Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.getDefault());
            intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak Now");

            try {
                startActivityForResult(intent, REQUEST_CODE_SPEECH_INPUT);
            } catch (Exception e) {
                Toast.makeText(getActivity(), " " + e, Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void showNoInternetSnackbar(View anchorView) {
        Snackbar snackbar = Snackbar.make(anchorView, "No Internet Connection", Snackbar.LENGTH_INDEFINITE);
        snackbar.setBackgroundTint(getResources().getColor(android.R.color.holo_red_dark));
        snackbar.setTextColor(getResources().getColor(android.R.color.white));
        snackbar.setAction("Retry", v -> {
            if (NetworkDetails.isConnectedToInternet(getContext())) {
                snackbar.dismiss();
            } else {
                showNoInternetSnackbar(anchorView); // Keep retrying
            }
        });
        snackbar.show();
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_SPEECH_INPUT && resultCode == RESULT_OK && data != null) {
            ArrayList<String> result = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (result != null && result.size() > 0) {
                String spokenText = result.get(0);
                searchInput.setText(spokenText);
                performSearch(spokenText);

                textToSpeech = new TextToSpeech(getActivity(), status -> {
                    if (status == TextToSpeech.SUCCESS) {
                        Locale selectedLocale = new Locale("hi", "IN");
                        int langResult = textToSpeech.setLanguage(selectedLocale);

                        if (langResult == TextToSpeech.LANG_MISSING_DATA || langResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                            Toast.makeText(getContext(), "Language not supported", Toast.LENGTH_SHORT).show();
                        } else {
                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                                try {
                                    for (Voice voice : textToSpeech.getVoices()) {
                                        if ((voice != null) &&
                                                (voice.getLocale() != null) &&
                                                (voice.getName() != null) &&
                                                voice.getLocale().equals(selectedLocale) &&
                                                voice.getName().toLowerCase().contains("male")) {
                                                textToSpeech.setVoice(voice);
                                            break;
                                        }
                                    }
                                } catch (Exception e) {
                                    Toast.makeText(getContext(), "Voice select error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                                }
                            }

                            textToSpeech.speak(spokenText, TextToSpeech.QUEUE_FLUSH, null, null);
                        }
                    } else {
                        Toast.makeText(getContext(), "TTS init failed!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        }
    }

    private void performSearch(String query) {
        if (!NetworkDetails.isConnectedToInternet(getContext())) {
            showNoInternetSnackbar(searchRecyclerView);
            return;
        }

        if (TextUtils.isEmpty(query)) {
            Toast.makeText(getContext(), "Please enter a search term", Toast.LENGTH_SHORT).show();
        } else {
            List<Product> filteredList = new ArrayList<>();
            for (Product product : fullProductList) {
                if (product.getName().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(product);
                }
            }

            if (filteredList.isEmpty()) {
                Toast.makeText(getContext(), "No matching products found.", Toast.LENGTH_SHORT).show();
            }

            productAdapter.updateList(filteredList);
        }
    }

    private void loadSampleProducts() {
        fullProductList.add(new Product("Apple", "₹120/kg", R.drawable.apple));
        fullProductList.add(new Product("Banana", "₹50/dozen", R.drawable.banana));
        fullProductList.add(new Product("Milk", "₹60/litre", R.drawable.milk));
        fullProductList.add(new Product("Spinach","₹150",R.drawable.baby_spinach));
        fullProductList.add(new Product("Basmati Rice","₹200/kg",R.drawable.basmati_rice));
    }
}
