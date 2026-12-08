package com.gojo.nu_ordering_system;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class PaymentConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_payment_confirmation);

        int totalAmount = getIntent().getIntExtra("totalAmount", 0);

        String paymentMethod = getIntent().getStringExtra("paymentMethod");

        TextView txtConfirmationTitle = findViewById(R.id.txtConfirmationTitle);
        TextView txtConfirmationMessage = findViewById(R.id.txtConfirmationMessage);
        TextView txtConfirmationAmount = findViewById(R.id.txtConfirmationAmount);
        Button btnBackToMenu = findViewById(R.id.btnBackToMenu);

        if (paymentMethod != null && paymentMethod.equals("Pay at the Counter")) {

            txtConfirmationTitle.setText("Order Confirmed!");

            txtConfirmationMessage.setText(
                    "Your order has been placed. Please pay at the counter."
            );

        } else {

            txtConfirmationTitle.setText("Thank You for Paying!");

            txtConfirmationMessage.setText(
                    "Your payment has been successfully recorded."
            );

        }

        txtConfirmationAmount.setText("Total: ₱" + totalAmount + ".00");

        btnBackToMenu.setOnClickListener(v -> {

            Intent intent = new Intent(
                    PaymentConfirmationActivity.this,
                    DashboardActivity.class
            );

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
            );

            startActivity(intent);
            finish();

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}