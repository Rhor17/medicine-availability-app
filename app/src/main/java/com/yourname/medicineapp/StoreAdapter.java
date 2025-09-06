package com.yourname.medicineapp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class StoreAdapter extends BaseAdapter {
    private Context context;
    private List<Store> stores;
    private LayoutInflater inflater;

    public StoreAdapter(Context context, List<Store> stores) {
        this.context = context;
        this.stores = stores;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() { return stores.size(); }

    @Override
    public Object getItem(int position) { return stores.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.store_item, parent, false);
        }

        Store store = stores.get(position);

        TextView storeName = convertView.findViewById(R.id.store_name);
        TextView storeAddress = convertView.findViewById(R.id.store_address);
        TextView storeDistance = convertView.findViewById(R.id.store_distance);
        TextView storeAvailability = convertView.findViewById(R.id.store_availability);
        TextView storePrice = convertView.findViewById(R.id.store_price);
        TextView storeHours = convertView.findViewById(R.id.store_hours);
        Button callButton = convertView.findViewById(R.id.call_button);

        storeName.setText(store.getName());
        storeAddress.setText(store.getAddress());
        storeDistance.setText(store.getDistance());
        storeAvailability.setText(store.getAvailability());
        storePrice.setText(store.getPrice());
        storeHours.setText(store.getHours());

        // Set availability color
        if ("Available".equals(store.getAvailability())) {
            storeAvailability.setTextColor(0xFF4CAF50); // Green
        } else if ("Limited Stock".equals(store.getAvailability())) {
            storeAvailability.setTextColor(0xFFFF9800); // Orange
        } else {
            storeAvailability.setTextColor(0xFFF44336); // Red
        }

        callButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + store.getPhone()));
                context.startActivity(callIntent);
            }
        });

        return convertView;
    }
}
