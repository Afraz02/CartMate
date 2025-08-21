package com.example.cartmate.Activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class OrderHistoryActivity extends AppCompatActivity {

    private ListView listView;
    private ArrayAdapter<String> adapter;
    private ArrayList<String> orderList;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        listView = findViewById(R.id.listViewOrders);
        preferences = PreferenceManager.getDefaultSharedPreferences(this);

        orderList = loadOrderHistory();

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, orderList);
        listView.setAdapter(adapter);
    }

    private ArrayList<String> loadOrderHistory() {
        Set<String> set = preferences.getStringSet("order_history", new HashSet<>());
        return new ArrayList<>(set);
    }
}
