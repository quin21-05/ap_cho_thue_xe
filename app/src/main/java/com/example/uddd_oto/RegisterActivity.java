package com.example.uddd_oto;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.SampleData;
import com.example.uddd_oto.models.User;

import java.util.List;
import java.util.Locale;

public class RegisterActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etPhone, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            String name = etFullName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            List<User> users = SampleData.getUsers();
            
            // Check if email already exists
            for (User u : users) {
                if (u.getEmail().equalsIgnoreCase(email)) {
                    Toast.makeText(this, "Email này đã được sử dụng", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            // Create new user
            String newId = "user" + String.format(Locale.getDefault(), "%03d", users.size() + 1);
            User newUser = new User(
                    newId,
                    name,
                    email,
                    password,
                    phone,
                    null, // idCard
                    null, // driverLicense
                    "user",
                    "Hoạt động",
                    "https://img.icons8.com/color/144/user-male-circle--v1.png",
                    "2026-06-17",
                    false // isLegalVerified
            );

            users.add(newUser);
            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
