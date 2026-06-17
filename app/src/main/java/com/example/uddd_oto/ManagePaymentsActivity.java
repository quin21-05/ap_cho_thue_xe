package com.example.uddd_oto;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.uddd_oto.models.Payment;
import com.example.uddd_oto.models.SampleData;

import java.util.List;
import java.util.Locale;

public class ManagePaymentsActivity extends AppCompatActivity {

    private LinearLayout paymentListContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_payments);

        findViewById(R.id.toolbar).setOnClickListener(v -> finish());
        paymentListContainer = findViewById(R.id.paymentListContainer);

        loadPayments();
    }

    private void loadPayments() {
        paymentListContainer.removeAllViews();
        List<Payment> payments = SampleData.getPayments();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (Payment payment : payments) {
            View view = inflater.inflate(R.layout.item_manage_payment, paymentListContainer, false);
            
            TextView tvId = view.findViewById(R.id.tvPaymentId);
            TextView tvDate = view.findViewById(R.id.tvPaymentDate);
            TextView tvAmount = view.findViewById(R.id.tvAmount);
            TextView tvMethod = view.findViewById(R.id.tvMethod);
            TextView tvStatus = view.findViewById(R.id.tvStatus);

            tvId.setText("Mã: " + payment.getPaymentId());
            tvDate.setText(payment.getPaymentDate());
            tvAmount.setText(String.format(Locale.getDefault(), "%,dđ", payment.getAmount()));
            tvMethod.setText("Phương thức: " + payment.getPaymentMethod());
            tvStatus.setText(payment.getStatus().toUpperCase());

            if (payment.getStatus().equalsIgnoreCase("success")) {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.success)));
            } else {
                tvStatus.setBackgroundTintList(android.content.res.ColorStateList.valueOf(getResources().getColor(R.color.error)));
            }

            paymentListContainer.addView(view);
        }
    }
}
