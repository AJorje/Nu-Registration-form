package com.gojo.nu_ordering_system;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.view.View;
import android.widget.Toast;
import android.content.Intent;

public class CheckoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_checkout);

        int totalAmount = getIntent().getIntExtra("totalAmount", 0);

        TextView txtCheckoutTotal = findViewById(R.id.txtCheckoutTotal);

        txtCheckoutTotal.setText("₱" + totalAmount + ".00");

        RadioGroup radioPaymentMethod = findViewById(R.id.radioPaymentMethod);
        Spinner spinnerPaymentProvider = findViewById(R.id.spinnerPaymentProvider);
        TextView txtPaymentProvider = findViewById(R.id.txtPaymentProvider);
        Button btnPay = findViewById(R.id.btnPay);

        String[] paymentOptions = {
                "Select Cashless Payment Option",
                "GCash",
                "Maya",
                "Credit/Debit Card",
                "Apple Pay",
                "Google Pay"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                paymentOptions
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerPaymentProvider.setAdapter(adapter);

        radioPaymentMethod.setOnCheckedChangeListener((group, checkedId) -> {

            if (checkedId == R.id.radioCashless) {

                txtPaymentProvider.setVisibility(View.VISIBLE);
                spinnerPaymentProvider.setVisibility(View.VISIBLE);
                btnPay.setText("Pay");

            } else if (checkedId == R.id.radioPayCounter) {

                txtPaymentProvider.setVisibility(View.GONE);
                spinnerPaymentProvider.setVisibility(View.GONE);
                btnPay.setText("Place Order");

            }

        });

        btnPay.setOnClickListener(v -> {

            int selectedPayment = radioPaymentMethod.getCheckedRadioButtonId();

            if (selectedPayment == R.id.radioPayCounter) {

                Intent intent = new Intent(
                        CheckoutActivity.this,
                        PaymentConfirmationActivity.class
                );

                intent.putExtra("totalAmount", totalAmount);
                intent.putExtra("paymentMethod", "Pay at the Counter");

                startActivity(intent);

            } else if (selectedPayment == R.id.radioCashless) {

                String paymentProvider =
                        spinnerPaymentProvider.getSelectedItem().toString();

                if (spinnerPaymentProvider.getSelectedItemPosition() == 0) {

                    Toast.makeText(this,
                            "Please select a payment provider.",
                            Toast.LENGTH_SHORT).show();

                } else {

                    Intent intent = new Intent(
                            CheckoutActivity.this,
                            PaymentConfirmationActivity.class
                    );

                    intent.putExtra("totalAmount", totalAmount);
                    intent.putExtra("paymentMethod", paymentProvider);

                    startActivity(intent);

                }

            } else {

                Toast.makeText(this,
                        "Please select a payment method.",
                        Toast.LENGTH_SHORT).show();

            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}