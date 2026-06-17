package com.example.uddd_oto;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.uddd_oto.models.Booking;
import com.example.uddd_oto.models.SampleData;
import com.example.uddd_oto.models.User;

import java.util.ArrayList;
import java.util.List;

public class ProfileActivity extends AppCompatActivity {

    private ImageView ivAvatar;
    private TextView tvUserName, tvLegalStatus, tvPhone, tvIdCard, tvDriverLicense;
    private String userEmail;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        userEmail = getIntent().getStringExtra("user_email");
        
        ivAvatar = findViewById(R.id.ivAvatar);
        tvUserName = findViewById(R.id.tvUserName);
        tvLegalStatus = findViewById(R.id.tvLegalStatus);
        tvPhone = findViewById(R.id.tvPhone);
        tvIdCard = findViewById(R.id.tvIdCard);
        tvDriverLicense = findViewById(R.id.tvDriverLicense);

        loadUserData();

        findViewById(R.id.btnClose).setOnClickListener(v -> finish());
        findViewById(R.id.btnSignOut).setOnClickListener(v -> showLogoutDialog());
        
        findViewById(R.id.btnFavorite).setOnClickListener(v -> 
            Toast.makeText(this, "Tính năng Xe yêu thích đang được phát triển", Toast.LENGTH_SHORT).show());
            
        findViewById(R.id.btnMyTrips).setOnClickListener(v -> showBookingHistoryOptions());

        // Cho phép người dùng tự sửa thông tin pháp lý
        setupEditableFields();
    }

    private void setupEditableFields() {
        // Tìm các layout bao quanh textview để dễ click
        LinearLayout layoutPhone = (LinearLayout) tvPhone.getParent();
        LinearLayout layoutIdCard = (LinearLayout) tvIdCard.getParent();
        LinearLayout layoutDriverLicense = (LinearLayout) tvDriverLicense.getParent();

        layoutPhone.setOnClickListener(v -> showEditDialog("Số điện thoại", tvPhone.getText().toString(), (newValue) -> {
            currentUser.setPhone(newValue);
            tvPhone.setText(newValue);
        }));

        layoutIdCard.setOnClickListener(v -> showEditDialog("Căn cước công dân", tvIdCard.getText().toString(), (newValue) -> {
            currentUser.setIdCard(newValue);
            tvIdCard.setText(newValue);
            checkLegalVerification();
        }));

        layoutDriverLicense.setOnClickListener(v -> showEditDialog("Giấy phép lái xe", tvDriverLicense.getText().toString(), (newValue) -> {
            currentUser.setDriverLicense(newValue);
            tvDriverLicense.setText(newValue);
            checkLegalVerification();
        }));
    }

    private void checkLegalVerification() {
        if (currentUser.getIdCard() != null && !currentUser.getIdCard().isEmpty() && !currentUser.getIdCard().equals("Chưa cập nhật") &&
            currentUser.getDriverLicense() != null && !currentUser.getDriverLicense().isEmpty() && !currentUser.getDriverLicense().equals("Chưa cập nhật")) {
            currentUser.setLegalVerified(true);
            tvLegalStatus.setText("Đã xác thực pháp lý");
            tvLegalStatus.setTextColor(getResources().getColor(R.color.success));
        } else {
            currentUser.setLegalVerified(false);
            tvLegalStatus.setText("Chưa xác thực pháp lý");
            tvLegalStatus.setTextColor(getResources().getColor(R.color.error));
        }
    }

    private void showEditDialog(String title, String currentValue, OnValueEditedListener listener) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Sửa " + title);
        
        final EditText input = new EditText(this);
        input.setText(currentValue.equals("Chưa cập nhật") ? "" : currentValue);
        input.setPadding(50, 40, 50, 40);
        builder.setView(input);

        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String newValue = input.getText().toString().trim();
            if (!newValue.isEmpty()) {
                listener.onValueEdited(newValue);
                Toast.makeText(this, "Đã cập nhật " + title, Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Hủy", null);
        builder.show();
    }

    interface OnValueEditedListener {
        void onValueEdited(String newValue);
    }

    private void loadUserData() {
        if (userEmail == null) return;

        List<User> users = SampleData.getUsers();
        for (User user : users) {
            if (user.getEmail().equals(userEmail)) {
                currentUser = user;
                tvUserName.setText(user.getFullName());
                tvPhone.setText(user.getPhone());
                tvIdCard.setText(user.getIdCard() != null ? user.getIdCard() : "Chưa cập nhật");
                tvDriverLicense.setText(user.getDriverLicense() != null ? user.getDriverLicense() : "Chưa cập nhật");
                
                if (user.isLegalVerified()) {
                    tvLegalStatus.setText("Đã xác thực pháp lý");
                    tvLegalStatus.setTextColor(getResources().getColor(R.color.success));
                } else {
                    tvLegalStatus.setText("Chưa xác thực pháp lý");
                    tvLegalStatus.setTextColor(getResources().getColor(R.color.error));
                }

                Glide.with(this)
                        .load(user.getProfileImage())
                        .placeholder(R.drawable.ic_app_logo)
                        .error(R.drawable.ic_app_logo)
                        .into(ivAvatar);
                break;
            }
        }
    }

    private void showBookingHistoryOptions() {
        String[] options = {"Xe đang đặt", "Xe đã trả"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Lịch sử đặt xe");
        builder.setItems(options, (dialog, which) -> {
            List<Booking> userBookings = new ArrayList<>();
            for (Booking b : SampleData.getBookings()) {
                if (b.getUserId().equals(currentUser.getUserId())) {
                    if (which == 0 && (b.getStatus().equals("Chờ xử lý") || b.getStatus().equals("Đã xác nhận"))) {
                        userBookings.add(b);
                    } else if (which == 1 && b.getStatus().equals("Đã trả xe")) {
                        userBookings.add(b);
                    }
                }
            }

            if (userBookings.isEmpty()) {
                Toast.makeText(this, "Không có đơn hàng nào trong mục này", Toast.LENGTH_SHORT).show();
            } else {
                StringBuilder msg = new StringBuilder();
                for (Booking b : userBookings) {
                    msg.append("Mã đơn: ").append(b.getBookingId())
                       .append("\nTrạng thái: ").append(b.getStatus())
                       .append("\nTổng tiền: ").append(String.format("%,dđ", b.getTotalPrice()))
                       .append("\n-----------\n");
                }
                new AlertDialog.Builder(this)
                    .setTitle(options[which])
                    .setMessage(msg.toString())
                    .setPositiveButton("Đóng", null)
                    .show();
            }
        });
        builder.show();
    }

    private void showLogoutDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_logout);
        
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }

        ImageView btnClose = dialog.findViewById(R.id.btnClose);
        Button btnLogout = dialog.findViewById(R.id.btnLogout);

        btnClose.setOnClickListener(v -> dialog.dismiss());

        btnLogout.setOnClickListener(v -> {
            dialog.dismiss();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        dialog.show();
    }
}
