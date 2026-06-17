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
import com.example.uddd_oto.models.Car;
import com.example.uddd_oto.models.SampleData;

import java.util.List;

public class ManageCarsActivity extends AppCompatActivity {

    private LinearLayout carListContainer;
    private List<Car> cars;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_cars);

        findViewById(R.id.toolbar).setOnClickListener(v -> finish());
        carListContainer = findViewById(R.id.carListContainer);
        cars = SampleData.getCars();

        loadCars();

        findViewById(R.id.fabAddCar).setOnClickListener(v -> showCarDialog(null));
    }

    private void loadCars() {
        carListContainer.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Car car : cars) {
            View view = inflater.inflate(R.layout.item_manage_car, carListContainer, false);
            
            ImageView ivCar = view.findViewById(R.id.ivCar);
            TextView tvName = view.findViewById(R.id.tvCarName);
            TextView tvProvince = view.findViewById(R.id.tvProvince);
            
            tvName.setText(car.getBrand() + " " + car.getModel());
            tvProvince.setText(car.getLocation());

            if (car.getCarImage().startsWith("res://")) {
                String resName = car.getCarImage().replace("res://", "");
                int resId = getResources().getIdentifier(resName, "drawable", getPackageName());
                Glide.with(this).load(resId).into(ivCar);
            } else {
                Glide.with(this).load(car.getCarImage()).into(ivCar);
            }

            view.findViewById(R.id.btnEdit).setOnClickListener(v -> showCarDialog(car));
            
            view.findViewById(R.id.btnDelete).setOnClickListener(v -> {
                new AlertDialog.Builder(this)
                    .setTitle("Xác nhận tắt xe")
                    .setMessage("Bạn có chắc chắn muốn ngừng kinh doanh xe " + car.getBrand() + " " + car.getModel() + "?")
                    .setPositiveButton("Xác nhận", (dialog, which) -> {
                        car.setStatus("Ngừng hoạt động");
                        loadCars();
                        Toast.makeText(this, "Đã cập nhật trạng thái xe", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
            });

            carListContainer.addView(view);
        }
    }

    private void showCarDialog(Car car) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_edit_car, null);
        builder.setView(dialogView);

        EditText etBrand = dialogView.findViewById(R.id.etBrand);
        EditText etModel = dialogView.findViewById(R.id.etModel);
        EditText etPrice = dialogView.findViewById(R.id.etPrice);
        EditText etLocation = dialogView.findViewById(R.id.etLocation);

        if (car != null) {
            builder.setTitle("Sửa thông tin xe");
            etBrand.setText(car.getBrand());
            etModel.setText(car.getModel());
            etPrice.setText(String.valueOf(car.getPricePerDay()));
            etLocation.setText(car.getLocation());
        } else {
            builder.setTitle("Thêm xe mới");
        }

        builder.setPositiveButton("Lưu", (dialog, which) -> {
            String brand = etBrand.getText().toString();
            String model = etModel.getText().toString();
            String location = etLocation.getText().toString();
            long price = Long.parseLong(etPrice.getText().toString());

            if (car != null) {
                car.setBrand(brand);
                car.setModel(model);
                car.setLocation(location);
                car.setPricePerDay(price);
            } else {
                String newId = "car" + String.format("%03d", cars.size() + 1);
                cars.add(new Car(newId, brand, model, 2024, 5, price, "Sẵn sàng", "res://img_toyota_vios", location));
            }
            loadCars();
            Toast.makeText(this, "Đã lưu thông tin", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Hủy", null);
        builder.show();
    }
}
