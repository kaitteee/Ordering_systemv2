package com.example.orderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {
    ImageView perfumeImage;
    TextView selectedPerfume, perfumePrice, customerName;
    Button shareOrder, backToMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        perfumeImage = findViewById(R.id.perfumeImage);
        selectedPerfume = findViewById(R.id.selectedPerfume);
        perfumePrice = findViewById(R.id.perfumePrice);
        customerName = findViewById(R.id.customerName);

        shareOrder = findViewById(R.id.shareOrder);
        backToMenu = findViewById(R.id.backToMenu);

        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        String price = intent.getStringExtra("price");
        int image = intent.getIntExtra(
                "image", R.drawable.vanilla);

        selectedPerfume.setText(name);
        perfumePrice.setText("Price: " + price);
        perfumeImage.setImageResource(image);
        customerName.setText("Customer: Student");

        shareOrder.setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT,
                    "NU Ordering System\n" +
                            "Perfume: " + name + "\n" +
                            "Price: " + price + "\n" +
                            "Customer: student");
            startActivity(Intent.createChooser(
                    share, "Share Order"));
        });
        backToMenu.setOnClickListener(v -> {
            Intent menu = new Intent(
                    OrderSummaryActivity.this,
                    DashboardActivity.class);
            menu.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(menu);
            finish();
        });
    }
}