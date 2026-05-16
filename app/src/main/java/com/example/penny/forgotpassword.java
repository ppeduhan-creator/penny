package com.example.penny; // Replace with your actual project package name

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class ForgotPasswordActivity extends AppCompatActivity {

    // Declaring Views based on your XML component IDs
    private ImageView ivLogo;
    private TextView tvTitle;
    private MaterialCardView cardEmail;
    private EditText etEmail;
    private TextView tvSubtitle;
    private MaterialButton btnSendLink;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password); // Inflates your provided XML layout

        // Initialize all layout view configurations
        initViews();

        // Setup interaction event execution layers
        setupListeners();
    }

    private void initViews() {
        ivLogo = findViewById(R.id.iv_logo);
        tvTitle = findViewById(R.id.tv_title);
        cardEmail = findViewById(R.id.card_email);
        etEmail = findViewById(R.id.et_email);
        tvSubtitle = findViewById(R.id.tv_subtitle);
        btnSendLink = findViewById(R.id.btn_send_link);
        tvBackToLogin = findViewById(R.id.tv_back_to_login);
    }

    private void setupListeners() {
        // Send Reset Link Click Handler Logic
        btnSendLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handlePasswordReset();
            }
        });

        // "Back to Login" Navigation Anchor Logic
        tvBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Destroys the activity context, revealing the Login screen sitting beneath it
                finish();
            }
        });
    }

    private void handlePasswordReset() {
        String email = etEmail.getText().toString().trim();

        // Input data presence check
        if (email.isEmpty()) {
            etEmail.setError("Email address is required");
            etEmail.requestFocus();
            return;
        }

        // Structural syntax syntax formatting verification test
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Please enter a valid email address");
            etEmail.requestFocus();
            return;
        }

        // Processing operation execution verification toast update
        Toast.makeText(ForgotPasswordActivity.this, "Reset link dispatched to: " + email, Toast.LENGTH_LONG).show();

        // TODO: Integrate actual background password network task routines here (e.g., Firebase Auth, Retrofit API call)
    }
}