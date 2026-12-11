package com.example.eventregistrationscreen;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    public static final String EXTRA_NAME =
            "com.example.eventregistrationscreen.EXTRA_NAME";
    public static final String EXTRA_EMAIL =
            "com.example.eventregistrationscreen.EXTRA_EMAIL";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        EditText nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        TextView statusLabel = findViewById(R.id.statusLabel);
        Button button = findViewById(R.id.button);
        statusLabel.setVisibility(TextView.INVISIBLE);
        button.setOnClickListener(view -> {
            String name = nameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            if (name.isEmpty()) {
                statusLabel.setText("Enter your full name first.");
                statusLabel.setVisibility(TextView.VISIBLE);
                return;
            }
            if (email.isEmpty()) {
                statusLabel.setText("Enter your student email first.");
                statusLabel.setVisibility(TextView.VISIBLE);
                return;
            }
            Intent intent = new Intent(
                    MainActivity.this,
                    RegistrationDetailsActivity.class
            );
            intent.putExtra(EXTRA_NAME, name);
            intent.putExtra(EXTRA_EMAIL, email);
            startActivity(intent);
        });
    }
}