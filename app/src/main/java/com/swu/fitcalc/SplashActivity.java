package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;

public class SplashActivity extends Activity {

    private final Handler handler =
            new Handler(Looper.getMainLooper());

    private final Runnable bukaMenu = () -> {

        Intent intent = new Intent(
                SplashActivity.this,
                MainActivity.class);

        startActivity(intent);
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        handler.postDelayed(bukaMenu, 2000);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacks(bukaMenu);
        super.onDestroy();
    }
}
