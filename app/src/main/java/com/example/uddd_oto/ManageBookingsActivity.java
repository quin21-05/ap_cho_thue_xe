package com.example.uddd_oto;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.Booking;
import com.example.uddd_oto.models.SampleData;

import java.util.List;
import java.util.Locale;

public class ManageBookingsActivity extends AppCompatActivity {

    private LinearLayout bookingListContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_bookings);

        findViewById(R.id.toolbar).setOnClickListener(v -> finish());
        bookingListContainer = findViewById(R.id.bookingListContainer);

        loadBookings();
    }

    private void loadBookings() {
        bookingListContainer.removeAllViews();
        List<Booking> bookings = SampleData.getBookings();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Booking booking : bookings) {
            View view = inflater.inflate(R.layout.item_manage_booking, bookingListContainer, false);
            
            TextView tvId = view.findViewById(R.id.tvBookingId);
            TextView tvUser = view.findViewById(R.id.tvUserInfo);
            TextView tvCar = view.findViewById(R.id.tvCarInfo);
            TextView tvDate = view.findViewById(R.id.tvDateInfo);
            TextView tvPrice = view.findViewById(R.id.tvTotalPrice);
            TextView tvStatus = view.findViewById(R.id.tvStatus);

            tvId.setText("Mã đơn: " + booking.getBookingId());
            tvUser.setText("Người đặt: " + booking.getUserId());
            tvCar.setText("Mã xe: " + booking.getCarId());
            tvDate.setText("Thời gian: " + booking.getStartDate() + " đến " + booking.getEndDate());
            tvPrice.setText(String.format(Locale.getDefault(), "%,dđ", booking.getTotalPrice()));
            tvStatus.setText(booking.getStatus().toUpperCase());

            if (booking.getStatus().equalsIgnoreCase("confirmed") || booking.getStatus().equalsIgnoreCase("Đã xác nhận")) {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.success)));
            } else if (booking.getStatus().equalsIgnoreCase("pending") || booking.getStatus().equalsIgnoreCase("Chờ xử lý")) {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.warning)));
            } else {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.error)));
            }

            view.findViewById(R.id.btnApprove).setOnClickListener(v -> {
                booking.setStatus("Đã xác nhận");
                loadBookings();
                Toast.makeText(this, "Đã duyệt đơn", Toast.LENGTH_SHORT).show();
            });

            view.findViewById(R.id.btnCancel).setOnClickListener(v -> {
                booking.setStatus("Đã hủy");
                loadBookings();
                Toast.makeText(this, "Đã hủy đơn", Toast.LENGTH_SHORT).show();
            });

            bookingListContainer.addView(view);
        }
    }
}
