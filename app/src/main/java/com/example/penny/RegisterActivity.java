package com.example.penny; // Replace with your actual package name

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity {

    // Declaring Views based on XML IDs
    private ImageView ivLogo;
    private TextView tvTitle;
    private MaterialCardView cardName;
    private EditText etName;
    private MaterialCardView cardPhone;
    private EditText etPhone;
    private View backgroundGlow;
    private MaterialCardView cardDob;
    private EditText etDob;
    private MaterialButton btnContinue;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // Links to your registration XML

        // Initialize Views
        initViews();

        // Setup Click Listeners
        setupListeners();
    }

    private void initViews() {
        ivLogo = findViewById(R.id.iv_logo);
        tvTitle = findViewById(R.id.tv_title);
        cardName = findViewById(R.id.card_name);
        etName = findViewById(R.id.et_name);
        cardPhone = findViewById(R.id.card_phone);
        etPhone = findViewById(R.id.et_phone);
        backgroundGlow = findViewById(R.id.background_glow);
        cardDob = findViewById(R.id.card_dob);
        etDob = findViewById(R.id.et_dob);
        btnContinue = findViewById(R.id.btn_continue);
        tvBackToLogin = findViewById(R.id.tv_back_to_login);
    }

    private void setupListeners() {
        // Date of Birth Click Logic (Triggers Calendar Popup)
        etDob.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        // Continue Button Click Logic
        btnContinue.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleRegistration();
            }
        });

        // Back to Login Link Click Logic
        tvBackToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Closes this activity and returns to the previous one (LoginActivity)
                finish();
            }
        });
    }

    private void showDatePickerDialog() {
        // Get current date to set as default in picker
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                RegisterActivity.this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        // Months are 0-indexed (0 = January), so add 1 for proper display
                        String formattedDate = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                        etDob.setText(formattedDate);
                    }
                }, year, month, day);

        datePickerDialog.show();
    }

    private void handleRegistration() {
        String fullName = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String dob = etDob.getText().toString().trim();

        // Form Validation
        if (fullName.isEmpty()) {
            etName.setError("Full name is required");
            etName.requestFocus();
            return;
        }

        if (phone.isEmpty()) {
            etPhone.setError("Phone number is required");
            etPhone.requestFocus();
            return;
        }

        if (dob.isEmpty()) {
            etDob.setError("Please select your date of birth");
            showDatePickerDialog(); // Automatically open picker if they forgot
            return;
        }

        // Processing Registration Logic
        Toast.makeText(RegisterActivity.this, "Registration data verified. Proceeding...", Toast.LENGTH_SHORT).show();
        // TODO: Pass data via Intent to next registration step or send to your database/API
    }
}