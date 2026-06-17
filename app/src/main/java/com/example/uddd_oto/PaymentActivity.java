package com.example.uddd_oto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.Booking;
import com.example.uddd_oto.models.Car;
import com.example.uddd_oto.models.SampleData;
import com.example.uddd_oto.models.User;

import java.util.List;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {

    private String carId, userEmail;
    private Car selectedCar;
    private TextView tvBasePrice, tvTotalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        carId = getIntent().getStringExtra("car_id");
        userEmail = getIntent().getStringExtra("user_email");

        tvBasePrice = findViewById(R.id.tvBasePrice);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);

        loadData();

        findViewById(R.id.toolbar).setOnClickListener(v -> finish());

        Button btnPay = findViewById(R.id.btnPay);
        btnPay.setOnClickListener(v -> {
            processBooking();
        });
    }

    private void loadData() {
        if (carId == null) return;

        List<Car> cars = SampleData.getCars();
        for (Car car : cars) {
            if (car.getCarId().equals(carId)) {
                selectedCar = car;
                long price = car.getPricePerDay() * 2; // Giả sử thuê 2 ngày
                tvBasePrice.setText(String.format(Locale.getDefault(), "%,dđ", price));
                tvTotalPrice.setText(String.format(Locale.getDefault(), "%,dđ", price + 50000));
                break;
            }
        }
    }

    private void processBooking() {
        if (selectedCar == null || userEmail == null) return;

        List<User> users = SampleData.getUsers();
        User currentUser = null;
        for (User u : users) {
            if (u.getEmail().equals(userEmail)) {
                currentUser = u;
                break;
            }
        }

        if (currentUser == null) return;

        // Tạo đơn đặt xe mới với trạng thái "Chờ xử lý"
        String bookingId = "booking" + String.format(Locale.getDefault(), "%03d", SampleData.getBookings().size() + 1);
        Booking newBooking = new Booking(
                bookingId,
                currentUser.getUserId(),
                selectedCar.getCarId(),
                "2026-06-20",
                "2026-06-22",
                selectedCar.getPricePerDay() * 2 + 50000,
                "Chờ xử lý"
        );

        SampleData.getBookings().add(newBooking);

        Toast.makeText(this, "Đã gửi đơn đặt xe! Vui lòng chờ Admin xử lý.", Toast.LENGTH_LONG).show();
        
        // Quay về trang chủ
        Intent intent = new Intent(this, UserActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        intent.putExtra("user_email", userEmail);
        startActivity(intent);
        finish();
    }
}
