package com.gojo.nu_ordering_system;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        setContentView(R.layout.activity_confirmation);

        TextView txtConfirmationName = findViewById(R.id.txtConfirmationName);

        Button btnShareSummary = findViewById(R.id.btnShareSummary);
        Button btnHome = findViewById(R.id.btnHome);

        String fullName = getIntent().getStringExtra("fullName");

        if (fullName != null) {
            txtConfirmationName.setText(fullName);
        } else {
            Toast.makeText(this,
                    "Student name not received!",
                    Toast.LENGTH_SHORT).show();

            finish();
            return;
        }

        btnShareSummary.setOnClickListener(v -> {

            String summary = "NU Student Registration\n\n"
                    + "Registration Status: Complete\n"
                    + "Student Name: " + fullName;

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(Intent.EXTRA_TEXT, summary);

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share Registration Summary"));

        });

        btnHome.setOnClickListener(v -> {

            Intent home = new Intent(
                    ConfirmationActivity.this,
                    MainActivity.class);

            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK
                    | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(home);

            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}