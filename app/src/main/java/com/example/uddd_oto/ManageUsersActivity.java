package com.example.uddd_oto;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.uddd_oto.models.SampleData;
import com.example.uddd_oto.models.User;

import java.util.List;
import java.util.Locale;

public class ManageUsersActivity extends AppCompatActivity {

    private LinearLayout userListContainer;
    private List<User> users;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_users);

        findViewById(R.id.toolbar).setOnClickListener(v -> finish());
        userListContainer = findViewById(R.id.userListContainer);
        users = SampleData.getUsers();

        loadUsers();

        findViewById(R.id.fabAddUser).setOnClickListener(v -> showUserDialog(null));
    }

    private void loadUsers() {
        userListContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (User user : users) {
            View view = inflater.inflate(R.layout.item_manage_user, userListContainer, false);
            
            ImageView ivAvatar = view.findViewById(R.id.ivAvatar);
            TextView tvName = view.findViewById(R.id.tvUserName);
            TextView tvRole = view.findViewById(R.id.tvUserRole);
            TextView tvStatus = view.findViewById(R.id.tvStatus);

            tvName.setText(user.getFullName());
            tvRole.setText(user.getRole().toUpperCase());
            tvStatus.setText(user.getStatus());

            if (user.getStatus().equalsIgnoreCase("Hoạt động") || user.getStatus().equalsIgnoreCase("active")) {
                tvStatus.setTextColor(getResources().getColor(R.color.success));
            } else {
                tvStatus.setTextColor(getResources().getColor(R.color.error));
            }

            Glide.with(this)
                    .load(user.getProfileImage())
                    .placeholder(R.drawable.ic_app_logo)
                    .into(ivAvatar);

            view.setOnClickListener(v -> showUserDialog(user));

            userListContainer.addView(view);
        }
    }

    private void showUserDialog(User user) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_edit_user, null);
        builder.setView(dialogView);

        EditText etName = dialogView.findViewById(R.id.etFullName);
        EditText etEmail = dialogView.findViewById(R.id.etEmail);
        EditText etPhone = dialogView.findViewById(R.id.etPhone);
        EditText etPassword = dialogView.findViewById(R.id.etPassword);
        View tilPassword = dialogView.findViewById(R.id.tilPassword);

        if (user != null) {
            builder.setTitle("Thông tin người dùng");
            etName.setText(user.getFullName());
            etEmail.setText(user.getEmail());
            etPhone.setText(user.getPhone());
            tilPassword.setVisibility(View.GONE); // Hide password field when editing existing user
        } else {
            builder.setTitle("Thêm người dùng mới");
        }

        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String name = etName.getText().toString();
            String email = etEmail.getText().toString();
            String phone = etPhone.getText().toString();

            if (user != null) {
                user.setFullName(name);
                user.setEmail(email);
                user.setPhone(phone);
            } else {
                String password = etPassword.getText().toString();
                String newId = "user" + String.format(Locale.getDefault(), "%03d", users.size() + 1);
                users.add(new User(newId, name, email, password, phone, "000000000", "B1-00000", "user", "Hoạt động", "https://img.icons8.com/color/144/user-male-circle--v1.png", "2026-06-17", true));
            }
            loadUsers();
            Toast.makeText(this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
        });

        if (user != null) {
            builder.setNeutralButton("Khóa tài khoản", (dialog, which) -> {
                new AlertDialog.Builder(this)
                    .setTitle("Xác nhận khóa")
                    .setMessage("Khóa tài khoản của " + user.getFullName() + "?")
                    .setPositiveButton("Khóa", (d, w) -> {
                        user.setStatus("Khóa");
                        loadUsers();
                        Toast.makeText(this, "Đã khóa tài khoản", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
            });
        }

        builder.setNegativeButton("Đóng", null);
        builder.show();
    }
}
