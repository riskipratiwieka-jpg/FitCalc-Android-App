package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

public class MainActivity extends Activity {

    Button btnBMI, btnMenu, btnTentang, btnRiwayat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBMI = findViewById(R.id.btnBMI);
        btnMenu = findViewById(R.id.btnMenu);
        btnTentang = findViewById(R.id.btnTentang);
        btnRiwayat = findViewById(R.id.btnRiwayat);

        // Menu Kalkulator BMI
        btnBMI.setOnClickListener(v -> {
            startActivity(new Intent(
                    MainActivity.this,
                    BmiActivity.class));
        });

        // Menu makanan sehat
        btnMenu.setOnClickListener(v -> {
            startActivity(new Intent(
                    MainActivity.this,
                    MenuSehatActivity.class));
        });

        // Menu tentang aplikasi
        btnTentang.setOnClickListener(v -> {
            startActivity(new Intent(
                    MainActivity.this,
                    TentangActivity.class));
        });

        // Menu riwayat BMI
        btnRiwayat.setOnClickListener(v -> {
            startActivity(new Intent(
                    MainActivity.this,
                    HistoryActivity.class));
        });

        Button btnAI = findViewById(R.id.btnAI);

        btnAI.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AIChatActivity.class);

            startActivity(intent);
        });
    }
}
