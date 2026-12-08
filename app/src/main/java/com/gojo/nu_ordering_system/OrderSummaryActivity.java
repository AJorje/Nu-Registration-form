package com.gojo.nu_ordering_system;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import android.widget.Button;
import android.content.Intent;

public class OrderSummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        ArrayList<String> itemNames =
                getIntent().getStringArrayListExtra("cartItemNames");

        ArrayList<Integer> itemPrices =
                getIntent().getIntegerArrayListExtra("cartItemPrices");

        Map<String, Integer> itemQuantities = new LinkedHashMap<>();
        Map<String, Integer> itemUnitPrices = new LinkedHashMap<>();

        for (int i = 0; i < itemNames.size(); i++) {

            String name = itemNames.get(i);
            int price = itemPrices.get(i);

            if (itemQuantities.containsKey(name)) {
                itemQuantities.put(name, itemQuantities.get(name) + 1);
            } else {
                itemQuantities.put(name, 1);
                itemUnitPrices.put(name, price);
            }
        }

        TextView txtOrderItems = findViewById(R.id.txtOrderItems);
        TextView txtTotal = findViewById(R.id.txtTotal);

        StringBuilder orderSummary = new StringBuilder();
        int total = 0;

        for (String name : itemQuantities.keySet()) {

            int quantity = itemQuantities.get(name);
            int price = itemUnitPrices.get(name);
            int subtotal = quantity * price;

            total += subtotal;

            orderSummary.append(name)
                    .append(" x")
                    .append(quantity)
                    .append("    ₱")
                    .append(subtotal)
                    .append("\n\n");
        }

        txtOrderItems.setText(orderSummary.toString());
        txtTotal.setText("Total: ₱" + total + ".00");

        int finalTotal = total;

        Button btnCheckout = findViewById(R.id.btnCheckout);

        btnCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(OrderSummaryActivity.this, CheckoutActivity.class);

            intent.putExtra("totalAmount", finalTotal);

            startActivity(intent);
        });

    }
}