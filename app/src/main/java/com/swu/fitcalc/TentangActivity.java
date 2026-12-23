package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class TentangActivity extends Activity {

    Button btnKembali;
    TextView tvTentang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang);

        btnKembali = findViewById(R.id.btnKembali);
        tvTentang = findViewById(R.id.tvTentang);

        btnKembali.setOnClickListener(v -> {
            finish();
        });
    }
}
