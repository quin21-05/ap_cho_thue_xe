package com.example.uddd_oto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.SampleData;
import com.example.uddd_oto.models.User;

import java.util.List;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        ImageView ivLogo = findViewById(R.id.ivLogo);
        ivLogo.setOnClickListener(v -> {
            etEmail.setText("");
            etPassword.setText("");
            Toast.makeText(this, "Trang đã được đặt lại", Toast.LENGTH_SHORT).show();
        });

        tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString();
            String password = etPassword.getText().toString();

            List<User> users = SampleData.getUsers();
            User authenticatedUser = null;

            for (User u : users) {
                if (u.getEmail().equals(email) && u.getPassword().equals(password)) {
                    authenticatedUser = u;
                    break;
                }
            }

            if (authenticatedUser != null) {
                if (authenticatedUser.getStatus().equals("inactive")) {
                    Toast.makeText(this, "Account is disabled", Toast.LENGTH_SHORT).show();
                } else {
                    navigateTo(authenticatedUser);
                }
            } else {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void navigateTo(User user) {
        Intent intent;
        if (user.getRole().equals("admin")) {
            intent = new Intent(LoginActivity.this, AdminActivity.class);
        } else {
            intent = new Intent(LoginActivity.this, UserActivity.class);
        }
        intent.putExtra("user_email", user.getEmail());
        startActivity(intent);
        finish();
    }
}
