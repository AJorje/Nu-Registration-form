package com.gojo.nu_ordering_system;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;
import java.util.ArrayList;
import android.widget.Toast;

public class DashboardActivity extends AppCompatActivity {

    ArrayList<String> cartItemNames = new ArrayList<>();
    ArrayList<Integer> cartItemPrices = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_dashboard);

        TextView txtWelcome = findViewById(R.id.txtWelcome);

        String username = getIntent().getStringExtra("username");

        if (username == null || username.isEmpty()) {
            username = "Guest";
        }

        txtWelcome.setText("Welcome, " + username + "!");

        findViewById(R.id.itemCheeseburger).setOnClickListener(v ->
                addToCart("Cheeseburger", 85));

        findViewById(R.id.itemChickenMeal).setOnClickListener(v ->
                addToCart("Chicken Meal", 120));

        findViewById(R.id.itemPizza).setOnClickListener(v ->
                addToCart("Pizza", 95));

        findViewById(R.id.itemFrenchFries).setOnClickListener(v ->
                addToCart("French Fries", 55));

        findViewById(R.id.itemIcedCola).setOnClickListener(v ->
                addToCart("Iced Cola", 35));

        findViewById(R.id.itemIcedTea).setOnClickListener(v ->
                addToCart("Iced Tea", 30));

        findViewById(R.id.itemOrangeJuice).setOnClickListener(v ->
                addToCart("Orange Juice", 40));

        findViewById(R.id.itemBottledWater).setOnClickListener(v ->
                addToCart("Bottled Water", 20));

        Button btnCart = findViewById(R.id.btnCart);

        btnCart.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, OrderSummaryActivity.class);

            intent.putStringArrayListExtra("cartItemNames", cartItemNames);
            intent.putIntegerArrayListExtra("cartItemPrices", cartItemPrices);

            startActivity(intent);
        });

        Button btnShare = findViewById(R.id.btnShare);

        btnShare.setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Hello! I would like to share my NU order.");

            Intent chooser = Intent.createChooser(shareIntent, "Share Order Via");
            startActivity(chooser);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);

        cartItemNames.clear();
        cartItemPrices.clear();
    }
    private void addToCart(String itemName, int itemPrice) {
        cartItemNames.add(itemName);
        cartItemPrices.add(itemPrice);

        Toast.makeText(this,
                itemName + " added to cart!",
                Toast.LENGTH_SHORT).show();
    }

}