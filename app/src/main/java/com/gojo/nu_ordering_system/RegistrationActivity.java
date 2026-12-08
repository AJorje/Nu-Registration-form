package com.gojo.nu_ordering_system;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Toast;
import android.content.Intent;

public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_registration);

        EditText edtFullName = findViewById(R.id.edtFullName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContact = findViewById(R.id.edtContact);
        EditText edtRegPassword = findViewById(R.id.edtRegPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        Button btnSubmitRegistration = findViewById(R.id.btnSubmitRegistration);

        btnSubmitRegistration.setOnClickListener(v -> {

            String fullName = edtFullName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtRegPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            if (fullName.isEmpty() || address.isEmpty() ||
                    email.isEmpty() || contact.isEmpty() ||
                    password.isEmpty() || confirmPassword.isEmpty()) {

                Toast.makeText(RegistrationActivity.this,
                        "Please complete all fields!",
                        Toast.LENGTH_SHORT).show();

                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                edtEmail.setError("Enter a valid email address");
                edtEmail.requestFocus();

                return;
            }

            if (!contact.matches("09[0-9]{9}")) {

                edtContact.setError("Enter a valid 11-digit mobile number");
                edtContact.requestFocus();

                return;
            }

            if (password.length() < 6) {

                edtRegPassword.setError("Password must be at least 6 characters");
                edtRegPassword.requestFocus();

                return;
            }

            if (!password.equals(confirmPassword)) {

                edtConfirmPassword.setError("Passwords do not match");
                edtConfirmPassword.requestFocus();

                return;
            }

            Bundle registrationData = new Bundle();

            registrationData.putString("fullName", fullName);
            registrationData.putString("address", address);
            registrationData.putString("email", email);
            registrationData.putString("contact", contact);

            Intent intent = new Intent(
                    RegistrationActivity.this,
                    ProfileActivity.class);

            intent.putExtra("registrationData", registrationData);

            startActivity(intent);

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}