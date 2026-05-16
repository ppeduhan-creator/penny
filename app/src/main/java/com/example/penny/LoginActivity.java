package com.example.penny;

import android.content.Intent; // Required import for explicit navigation routing
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

public class LoginActivity extends AppCompatActivity {

    // Declaring Views based on XML IDs
    private ImageView ivLogo;
    private TextView tvTitle;
    private MaterialCardView cardEmail;
    private EditText etEmail;
    private MaterialCardView cardPassword;
    private EditText etPassword;
    private View backgroundGlow;
    private MaterialButton btnLogin;
    private TextView tvForgotPassword;
    private TextView tvCreateAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize Views
        initViews();

        // Setup Click Listeners
        setupListeners();
    }

    private void initViews() {
        ivLogo = findViewById(R.id.iv_logo);
        tvTitle = findViewById(R.id.tv_title);
        cardEmail = findViewById(R.id.card_email);
        etEmail = findViewById(R.id.et_email);
        cardPassword = findViewById(R.id.card_password);
        etPassword = findViewById(R.id.et_password);
        backgroundGlow = findViewById(R.id.background_glow);
        btnLogin = findViewById(R.id.btn_login);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
        tvCreateAccount = findViewById(R.id.tv_create_account);
    }

    private void setupListeners() {
        // Login Button Click Logic
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });

        // Forgot Password Click Navigation Routing
        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Instantiates a context bridge vector pointing directly to your forgot screen sequence
                Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
                startActivity(intent);
            }
        });

        // Create Account Click Navigation Routing
        tvCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Instantiates a context bridge vector pointing directly to your registration/signup screen sequence
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }

    private void handleLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Simple validation
        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }

        // Processing login logic
        Toast.makeText(LoginActivity.this, "Logging in status: Processing...", Toast.LENGTH_SHORT).show();

        // TODO: Insert your authentication logic (Firebase, Retrofit REST API, etc.) here.
        // Upon successful server authentication response, you can redirect straight to your Dashboard using:
        // Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        // startActivity(intent);
        // finish();
    }
}