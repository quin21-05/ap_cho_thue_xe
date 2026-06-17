package com.example.uddd_oto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.Car;
import com.example.uddd_oto.models.SampleData;

import java.util.List;

public class CarDetailActivity extends AppCompatActivity {

    private ImageView ivCar;
    private TextView tvCarName, tvLocation, tvPrice;
    private String carId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_detail);

        carId = getIntent().getStringExtra("car_id");
        
        ivCar = findViewById(R.id.ivCar);
        tvCarName = findViewById(R.id.tvCarName);
        tvLocation = findViewById(R.id.tvLocation);
        tvPrice = findViewById(R.id.tvPrice);

        loadCarData();

        findViewById(R.id.toolbar).setOnClickListener(v -> finish());

        Button btnRent = findViewById(R.id.btnRent);
        btnRent.setOnClickListener(v -> {
            Intent intent = new Intent(CarDetailActivity.this, PaymentActivity.class);
            intent.putExtra("car_id", carId);
            intent.putExtra("user_email", getIntent().getStringExtra("user_email"));
            startActivity(intent);
        });
    }

    private void loadCarData() {
        if (carId == null) return;

        List<Car> cars = SampleData.getCars();
        for (Car car : cars) {
            if (car.getCarId().equals(carId)) {
                tvCarName.setText(car.getBrand() + " " + car.getModel());
                tvLocation.setText(car.getLocation());
                tvPrice.setText(String.format("%,dđ", car.getPricePerDay()));

                // LOAD IMAGE FROM DRAWABLE (Same logic as UserActivity)
                String imgPath = car.getCarImage();
                if (imgPath != null && imgPath.startsWith("res://")) {
                    String resName = imgPath.replace("res://", "");
                    int resId = getResources().getIdentifier(resName, "drawable", getPackageName());
                    if (resId != 0) {
                        ivCar.setImageResource(resId);
                    } else {
                        ivCar.setImageResource(R.drawable.ic_app_logo);
                    }
                } else {
                    ivCar.setImageResource(R.drawable.ic_app_logo);
                }
                break;
            }
        }
    }
}
