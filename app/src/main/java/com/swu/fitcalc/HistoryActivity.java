package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.ViewGroup;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.Locale;

public class HistoryActivity extends Activity {

    LinearLayout layoutRiwayat;
    Button btnHapus, btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        layoutRiwayat = findViewById(R.id.layoutRiwayat);
        btnHapus = findViewById(R.id.btnHapus);
        btnKembali = findViewById(R.id.btnKembali);

        tampilkanRiwayat();

        btnKembali.setOnClickListener(v -> finish());

        btnHapus.setOnClickListener(v -> {

            SharedPreferences preferences =
                    getSharedPreferences(
                            "RiwayatBMI", MODE_PRIVATE);

            preferences.edit()
                    .remove("data")
                    .apply();

            tampilkanRiwayat();

            Toast.makeText(this,
                    "Riwayat berhasil dihapus",
                    Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (layoutRiwayat != null) {
            tampilkanRiwayat();
        }
    }

    private void tampilkanRiwayat() {

        layoutRiwayat.removeAllViews();

        SharedPreferences preferences =
                getSharedPreferences(
                        "RiwayatBMI", MODE_PRIVATE);

        String data = preferences.getString("data", "[]");

        try {

            JSONArray array = new JSONArray(data);

            if (array.length() == 0) {

                TextView kosong = new TextView(this);

                kosong.setText(
                        "Belum ada riwayat BMI.\n\n" +
                                "Silakan lakukan perhitungan BMI terlebih dahulu.");

                kosong.setTextSize(16);
                kosong.setTextColor(Color.GRAY);
                kosong.setGravity(Gravity.CENTER);
                kosong.setPadding(20, 50, 20, 50);

                layoutRiwayat.addView(kosong);

                return;
            }

            // Data terbaru ditampilkan paling atas
            for (int i = array.length() - 1; i >= 0; i--) {

                JSONObject objek = array.getJSONObject(i);

                String tanggal = objek.getString("tanggal");
                String kategori = objek.getString("kategori");

                double bmi = objek.getDouble("bmi");
                double berat = objek.getDouble("berat");
                double tinggi = objek.getDouble("tinggi");

                LinearLayout kartu = new LinearLayout(this);

                kartu.setOrientation(LinearLayout.VERTICAL);
                kartu.setPadding(20, 18, 20, 18);
                kartu.setBackgroundResource(R.drawable.bg_card);

                LinearLayout.LayoutParams params =
                        new LinearLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT);

                params.setMargins(0, 0, 0, 16);

                kartu.setLayoutParams(params);

                TextView tvTanggal = new TextView(this);
                tvTanggal.setText("Tanggal: " + tanggal);
                tvTanggal.setTextSize(14);
                tvTanggal.setTextColor(Color.GRAY);

                TextView tvBMI = new TextView(this);
                tvBMI.setText(String.format(
                        Locale.getDefault(),
                        "BMI: %.2f", bmi));

                tvBMI.setTextSize(25);
                tvBMI.setTypeface(null, Typeface.BOLD);
                tvBMI.setTextColor(Color.rgb(38, 155, 112));

                TextView tvKategori = new TextView(this);
                tvKategori.setText("Kategori: " + kategori);
                tvKategori.setTextSize(16);
                tvKategori.setTextColor(Color.DKGRAY);

                TextView tvData = new TextView(this);
                tvData.setText(String.format(
                        Locale.getDefault(),
                        "Berat: %.1f kg | Tinggi: %.1f cm",
                        berat, tinggi));

                tvData.setTextSize(14);
                tvData.setTextColor(Color.DKGRAY);

                kartu.addView(tvTanggal);
                kartu.addView(tvBMI);
                kartu.addView(tvKategori);
                kartu.addView(tvData);

                layoutRiwayat.addView(kartu);
            }

        } catch (Exception e) {

            Toast.makeText(this,
                    "Gagal membaca data riwayat",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
