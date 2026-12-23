package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;

public class DetailMenuActivity extends Activity {

    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_menu);

        btnKembali = findViewById(R.id.btnKembali);

        btnKembali.setOnClickListener(v -> finish());
    }
}
