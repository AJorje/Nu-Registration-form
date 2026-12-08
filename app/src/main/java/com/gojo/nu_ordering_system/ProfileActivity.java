package com.gojo.nu_ordering_system;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.content.Intent;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_profile);

        TextView txtProfileName = findViewById(R.id.txtProfileName);
        TextView txtProfileAddress = findViewById(R.id.txtProfileAddress);
        TextView txtProfileEmail = findViewById(R.id.txtProfileEmail);
        TextView txtProfileContact = findViewById(R.id.txtProfileContact);

        Button btnConfirmProfile = findViewById(R.id.btnConfirmProfile);

        Intent intent = getIntent();

        Bundle registrationData = intent.getBundleExtra("registrationData");

        if (registrationData != null) {

            String fullName = registrationData.getString("fullName");
            String address = registrationData.getString("address");
            String email = registrationData.getString("email");
            String contact = registrationData.getString("contact");

            txtProfileName.setText(fullName);
            txtProfileAddress.setText(address);
            txtProfileEmail.setText(email);
            txtProfileContact.setText(contact);

            btnConfirmProfile.setOnClickListener(v -> {

                Intent confirmationIntent = new Intent(
                        ProfileActivity.this,
                        ConfirmationActivity.class);

                confirmationIntent.putExtra("fullName", fullName);

                startActivity(confirmationIntent);
            });

        } else {
            Toast.makeText(this,
                    "Registration information not found!",
                    Toast.LENGTH_SHORT).show();

            finish();
            return;
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}