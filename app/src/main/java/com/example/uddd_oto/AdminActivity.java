package com.example.uddd_oto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.SampleData;
import com.example.uddd_oto.models.Statistics;

import java.util.Locale;

public class AdminActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        TextView tvUserCount = findViewById(R.id.tvUserCount);
        TextView tvCarCount = findViewById(R.id.tvCarCount);
        TextView tvRevenue = findViewById(R.id.tvRevenue);
        
        Statistics stats = SampleData.getStatistics();

        tvUserCount.setText(String.valueOf(stats.getTotalUsers()));
        tvCarCount.setText(String.valueOf(stats.getTotalCars()));
        tvRevenue.setText(String.format(Locale.getDefault(), "%,dđ", stats.getTotalRevenue()));

        ImageView ivAdminLogo = findViewById(R.id.ivAdminLogo);
        ivAdminLogo.setOnClickListener(v -> recreate());

        findViewById(R.id.ivAdminProfile).setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, ProfileActivity.class);
            intent.putExtra("user_email", getIntent().getStringExtra("user_email"));
            startActivity(intent);
        });

        // Management Functions
        findViewById(R.id.btnManageCars).setOnClickListener(v -> {
            startActivity(new Intent(AdminActivity.this, ManageCarsActivity.class));
        });

        findViewById(R.id.btnManageUsers).setOnClickListener(v -> {
            startActivity(new Intent(AdminActivity.this, ManageUsersActivity.class));
        });

        findViewById(R.id.btnManagePayments).setOnClickListener(v -> {
            startActivity(new Intent(AdminActivity.this, ManagePaymentsActivity.class));
        });

        findViewById(R.id.btnManageBookings).setOnClickListener(v -> {
            startActivity(new Intent(AdminActivity.this, ManageBookingsActivity.class));
        });

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
