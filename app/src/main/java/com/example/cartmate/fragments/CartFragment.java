package com.example.cartmate.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.cartmate.R;

public class CartFragment extends Fragment {

    private Button checkoutButton;

    public CartFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        checkoutButton = view.findViewById(R.id.checkoutButton);

        checkoutButton.setOnClickListener(v ->
                Toast.makeText(getContext(), "Proceeding to Checkout", Toast.LENGTH_SHORT).show()
        );

        return view;
    }
}
