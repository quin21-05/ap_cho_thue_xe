package com.example.uddd_oto;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.uddd_oto.models.Car;
import com.example.uddd_oto.models.SampleData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UserActivity extends AppCompatActivity {

    private LinearLayout locationContainer, brandContainer, carListContainer;
    private LinearLayout btnSortPrice, btnFilterStatus;
    private TextView tvSortLabel, tvFilterLabel, tvResultsCount;
    private ImageView ivFilterIcon;
    
    private String selectedLocation = "Tất cả";
    private String selectedBrand = "Tất cả";
    private boolean isSortHighToLow = true;
    private int filterStatusMode = 0; // 0: Tất cả, 1: Xe Trống, 2: Xe Đã Thuê

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        initViews();
        setupActions();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Luôn làm mới dữ liệu để cập nhật các thay đổi từ Admin hoặc Profile
        setupLocationFilter();
        setupBrandFilter();
        applyFiltersAndSort();
    }

    private void initViews() {
        locationContainer = findViewById(R.id.locationContainer);
        brandContainer = findViewById(R.id.brandContainer);
        carListContainer = findViewById(R.id.carListContainer);
        btnSortPrice = findViewById(R.id.btnSortPrice);
        btnFilterStatus = findViewById(R.id.btnFilterAvailable);
        tvSortLabel = findViewById(R.id.tvSortLabel);
        tvFilterLabel = findViewById(R.id.tvFilterLabel);
        tvResultsCount = findViewById(R.id.tvResultsCount);
        ivFilterIcon = findViewById(R.id.ivFilterIcon);

        findViewById(R.id.ivMenu).setOnClickListener(v -> {
            Intent intent = new Intent(UserActivity.this, ProfileActivity.class);
            intent.putExtra("user_email", getIntent().getStringExtra("user_email"));
            startActivity(intent);
        });

        findViewById(R.id.ivLogo).setOnClickListener(v -> {
            resetFilters();
            applyFiltersAndSort();
        });
        
        findViewById(R.id.btnReset).setOnClickListener(v -> {
            resetFilters();
            applyFiltersAndSort();
        });
    }

    private void setupLocationFilter() {
        locationContainer.removeAllViews();
        Set<String> locations = new HashSet<>();
        locations.add("Tất cả");
        for (Car car : SampleData.getCars()) {
            if (!car.getStatus().equals("Ngừng hoạt động")) {
                locations.add(car.getLocation());
            }
        }
        
        List<String> sortedLocations = new ArrayList<>(locations);
        Collections.sort(sortedLocations, (s1, s2) -> {
            if (s1.equals("Tất cả")) return -1;
            if (s2.equals("Tất cả")) return 1;
            return s1.compareTo(s2);
        });

        for (String location : sortedLocations) {
            addFilterItem(locationContainer, location, true);
        }
    }

    private void setupBrandFilter() {
        brandContainer.removeAllViews();
        Set<String> brands = new HashSet<>();
        brands.add("Tất cả");
        for (Car car : SampleData.getCars()) {
            if (!car.getStatus().equals("Ngừng hoạt động")) {
                brands.add(car.getBrand());
            }
        }
        
        List<String> sortedBrands = new ArrayList<>(brands);
        Collections.sort(sortedBrands, (s1, s2) -> {
            if (s1.equals("Tất cả")) return -1;
            if (s2.equals("Tất cả")) return 1;
            return s1.compareTo(s2);
        });

        for (String brand : sortedBrands) {
            addFilterItem(brandContainer, brand, false);
        }
    }

    private void addFilterItem(LinearLayout container, String item, boolean isLocation) {
        TextView itemView = new TextView(this);
        itemView.setText(item);
        itemView.setPadding(40, 20, 40, 20);
        itemView.setTextSize(14);
        itemView.setGravity(17);
        
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-2, -2);
        params.setMargins(0, 0, 24, 0);
        itemView.setLayoutParams(params);
        
        boolean isSelected = isLocation ? item.equals(selectedLocation) : item.equals(selectedBrand);
        if (isSelected) {
            itemView.setBackgroundResource(R.drawable.rating_background);
            itemView.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.colorPrimary)));
            itemView.setTextColor(Color.WHITE);
        } else {
            itemView.setBackgroundResource(R.drawable.rating_background);
            itemView.setBackgroundTintList(android.content.res.ColorStateList.valueOf(Color.parseColor("#F5F7FA")));
            itemView.setTextColor(getResources().getColor(R.color.textSecondary));
        }

        itemView.setOnClickListener(v -> {
            if (isLocation) selectedLocation = item;
            else selectedBrand = item;
            setupLocationFilter();
            setupBrandFilter();
            applyFiltersAndSort();
        });

        container.addView(itemView);
    }

    private void setupActions() {
        btnSortPrice.setOnClickListener(v -> {
            isSortHighToLow = !isSortHighToLow;
            tvSortLabel.setText(isSortHighToLow ? "Giá: Cao - Thấp" : "Giá: Thấp - Cao");
            applyFiltersAndSort();
        });

        btnFilterStatus.setOnClickListener(v -> {
            filterStatusMode = (filterStatusMode + 1) % 3;
            updateFilterButtonUI();
            applyFiltersAndSort();
        });
    }

    private void updateFilterButtonUI() {
        if (filterStatusMode == 0) {
            btnFilterStatus.setBackgroundTintList(null);
            tvFilterLabel.setText("Tất cả xe");
            tvFilterLabel.setTextColor(getResources().getColor(R.color.textPrimary));
            ivFilterIcon.setColorFilter(getResources().getColor(R.color.textTertiary));
        } else if (filterStatusMode == 1) {
            btnFilterStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.success)));
            tvFilterLabel.setText("Xe Trống");
            tvFilterLabel.setTextColor(Color.WHITE);
            ivFilterIcon.setColorFilter(Color.WHITE);
        } else {
            btnFilterStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.error)));
            tvFilterLabel.setText("Xe Đã Thuê");
            tvFilterLabel.setTextColor(Color.WHITE);
            ivFilterIcon.setColorFilter(Color.WHITE);
        }
    }

    private void resetFilters() {
        selectedLocation = "Tất cả";
        selectedBrand = "Tất cả";
        isSortHighToLow = true;
        filterStatusMode = 0;
        tvSortLabel.setText("Giá: Cao - Thấp");
        updateFilterButtonUI();
        setupLocationFilter();
        setupBrandFilter();
    }

    private void applyFiltersAndSort() {
        List<Car> filteredList = new ArrayList<>();
        for (Car car : SampleData.getCars()) {
            if (car.getStatus().equals("Ngừng hoạt động")) continue;

            boolean matchesLoc = selectedLocation.equals("Tất cả") || car.getLocation().equalsIgnoreCase(selectedLocation);
            boolean matchesBrand = selectedBrand.equals("Tất cả") || car.getBrand().equalsIgnoreCase(selectedBrand);
            boolean matchesStatus = true;
            if (filterStatusMode == 1) matchesStatus = car.getStatus().equals("Sẵn sàng");
            else if (filterStatusMode == 2) matchesStatus = car.getStatus().equals("Đã thuê");

            if (matchesLoc && matchesBrand && matchesStatus) filteredList.add(car);
        }

        Collections.sort(filteredList, (c1, c2) -> isSortHighToLow ? 
            Long.compare(c2.getPricePerDay(), c1.getPricePerDay()) : 
            Long.compare(c1.getPricePerDay(), c2.getPricePerDay()));

        updateUI(filteredList);
    }

    private void updateUI(List<Car> cars) {
        carListContainer.removeAllViews();
        tvResultsCount.setText("Kết quả: " + cars.size() + " xe");
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Car car : cars) {
            View carView = inflater.inflate(R.layout.item_car, carListContainer, false);
            ImageView ivCar = carView.findViewById(R.id.ivCar);
            ((TextView)carView.findViewById(R.id.tvCarName)).setText(car.getBrand() + " " + car.getModel());
            ((TextView)carView.findViewById(R.id.tvLocation)).setText(car.getLocation());
            ((TextView)carView.findViewById(R.id.tvPrice)).setText(String.format("%,dđ", car.getPricePerDay()));
            TextView tvStatus = carView.findViewById(R.id.tvStatus);
            tvStatus.setText(car.getStatus());

            // FIX: Load image correctly from drawable name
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

            if (car.getStatus().equals("Sẵn sàng")) {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.success)));
            } else {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.disabledColor)));
            }

            carView.setOnClickListener(v -> {
                Intent intent = new Intent(UserActivity.this, CarDetailActivity.class);
                intent.putExtra("car_id", car.getCarId());
                startActivity(intent);
            });
            carListContainer.addView(carView);
        }
    }
}
