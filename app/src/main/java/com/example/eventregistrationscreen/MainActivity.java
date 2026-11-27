package com.example.eventregistrationscreen;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText emailInput = findViewById(R.id.emailInput);
        emailInput.setFocusable(true);
        emailInput.setFocusableInTouchMode(true);
        emailInput.setEnabled(true);

        TextView statusLabel = findViewById(R.id.statusLabel);
        statusLabel.setVisibility(TextView.INVISIBLE);

        Button button = findViewById(R.id.button);

        button.setOnClickListener(view -> {
            String email = emailInput.getText().toString(). trim();
            if (email.isEmpty()) {
                statusLabel.setVisibility(TextView.VISIBLE);
                statusLabel.setText("Enter your student email first");
            } else {
                statusLabel.setVisibility(TextView.VISIBLE);
                statusLabel.setText("Registered: " + email);
            }
        });
    }
}