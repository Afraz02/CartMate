package com.example.cartmate.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cartmate.Adapters.OrderAdapter;
import com.example.cartmate.R;
import com.example.cartmate.models.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderFragment extends Fragment {

    RecyclerView recyclerView;
    List<Order> orderitem;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_order, container, false);
        Toast.makeText(getContext(), "Order history loaded", Toast.LENGTH_SHORT).show();

        recyclerView = view.findViewById(R.id.rvOrder);

        orderitem = new ArrayList<>();
        orderitem.add(new Order(1, R.drawable.basmati_rice, 150, "Basmati Rice"));
        orderitem.add(new Order(2, R.drawable.milk, 50, "Milk"));
        orderitem.add(new Order(3, R.drawable.masala_chai, 50, "Masala Chai Mix"));
        orderitem.add(new Order(4, R.drawable.onion, 30, "Red Onion"));
        orderitem.add(new Order(5, R.drawable.instant_oats, 250, "Instant Oats"));


        OrderAdapter orderAdapter = new OrderAdapter(getActivity(), orderitem);
        recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        recyclerView.setAdapter(orderAdapter);

        return view;
    }
}
