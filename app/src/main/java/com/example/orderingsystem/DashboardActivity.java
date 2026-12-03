package com.example.orderingsystem;

import android.os.Bundle;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    RadioGroup perfumeGroup;
    RadioButton vanillaLace, loveSpell, velvetPetals, bombshell;
    Button viewOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        perfumeGroup = findViewById(R.id.perfumeGroup);

        vanillaLace = findViewById(R.id.vanillaLace);
        loveSpell = findViewById(R.id.loveSpell);
        velvetPetals = findViewById(R.id.velvetPetals);
        bombshell = findViewById(R.id.bombshell);

        viewOrder = findViewById(R.id.viewOrder);

        setPerfumeImage(vanillaLace, R.drawable.vanilla);
        setPerfumeImage(loveSpell, R.drawable.love_spell);
        setPerfumeImage(velvetPetals, R.drawable.velvet_petals);
        setPerfumeImage(bombshell, R.drawable.bombshell);

        viewOrder.setOnClickListener(v -> {

            int selected = perfumeGroup.getCheckedRadioButtonId();

            String name, price;
            int image;

            if (selected == R.id.vanillaLace) {

                name = "Vanilla Lace";
                price = "₱950";
                image = R.drawable.vanilla;

            } else if (selected == R.id.loveSpell) {

                name = "Love Spell";
                price = "₱1,300";
                image = R.drawable.love_spell;

            } else if (selected == R.id.velvetPetals) {

                name = "Velvet Petals";
                price = "₱1,000";
                image = R.drawable.velvet_petals;

            } else if (selected == R.id.bombshell) {

                name = "Bombshell";
                price = "₱1,500";
                image = R.drawable.bombshell;

            } else {

                Toast.makeText(this,
                        "Please choose a perfume!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                    DashboardActivity.this,
                    OrderSummaryActivity.class
            );

            intent.putExtra("name", name);
            intent.putExtra("price", price);
            intent.putExtra("image", image);

            startActivity(intent);
        });
    }

    private void setPerfumeImage(
            RadioButton radio,
            int imageResource) {

        Drawable image = getDrawable(imageResource);

        if (image != null) {

            int size = (int) (65 * getResources()
                    .getDisplayMetrics().density);

            image.setBounds(0, 0, size, size);

            radio.setCompoundDrawables(
                    image, null, null, null
            );

            radio.setCompoundDrawablePadding(20);
        }
    }
}
