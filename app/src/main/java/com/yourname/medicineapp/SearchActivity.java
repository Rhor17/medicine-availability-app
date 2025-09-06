package com.yourname.medicineapp;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SearchActivity extends AppCompatActivity {

    private TextView searchResultTitle;
    private ListView storesList;
    private String medicineName;
    private List<Store> stores;
    private StoreAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // Get medicine name from intent
        medicineName = getIntent().getStringExtra("medicine_name");

        initViews();
        setupSearchResults();
    }

    private void initViews() {
        searchResultTitle = findViewById(R.id.search_result_title);
        storesList = findViewById(R.id.stores_list);
    }

    private void setupSearchResults() {
        searchResultTitle.setText("Results for: " + medicineName);

        // Get stores data
        stores = getStoresWithMedicine(medicineName);

        // Sort stores by distance
        sortStoresByDistance();

        adapter = new StoreAdapter(this, stores);
        storesList.setAdapter(adapter);

        if (stores.isEmpty()) {
            Toast.makeText(this, "No stores found with " + medicineName,
                    Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Found " + stores.size() + " stores nearby",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private List<Store> getStoresWithMedicine(String medicine) {
        List<Store> storeList = new ArrayList<>();

        // Mock data - replace with actual database queries later
        storeList.add(new Store("Apollo Pharmacy", "123 Main St, Downtown",
                2.1, "Available", "₹150", "9876543210", "Open 24/7"));

        storeList.add(new Store("MedPlus Health Services", "456 Park Ave, Central",
                3.5, "Available", "₹145", "9876543211", "9 AM - 10 PM"));

        storeList.add(new Store("Wellness Forever", "789 Health St, North",
                4.2, "Limited Stock", "₹155", "9876543212", "8 AM - 11 PM"));

        storeList.add(new Store("Guardian Pharmacy", "321 Care Road, South",
                1.8, "Available", "₹148", "9876543213", "24 Hours"));

        storeList.add(new Store("LifeCare Medicines", "654 Wellness Blvd, East",
                5.1, "Out of Stock", "₹160", "9876543214", "7 AM - 9 PM"));

        return storeList;
    }

    private void sortStoresByDistance() {
        Collections.sort(stores, new Comparator<Store>() {
            @Override
            public int compare(Store store1, Store store2) {
                return Double.compare(store1.getDistanceKm(), store2.getDistanceKm());
            }
        });
    }
}
