package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BmiActivity extends Activity {

    EditText etBerat, etTinggi;
    Button btnHitung, btnMenuSehat;
    TextView tvHasil, tvKategori;

    String kategoriTerakhir = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);

        etBerat = findViewById(R.id.etBerat);
        etTinggi = findViewById(R.id.etTinggi);
        btnHitung = findViewById(R.id.btnHitung);
        tvHasil = findViewById(R.id.tvHasil);
        tvKategori = findViewById(R.id.tvKategori);
        btnMenuSehat = findViewById(R.id.btnMenuSehat);

        btnHitung.setOnClickListener(v -> hitungBMI());

        btnMenuSehat.setOnClickListener(v -> {

            if (kategoriTerakhir.isEmpty()) {
                Toast.makeText(this,
                        "Hitung BMI terlebih dahulu",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(
                    BmiActivity.this,
                    MenuSehatActivity.class);

            intent.putExtra("kategori", kategoriTerakhir);

            startActivity(intent);
        });
    }

    private void hitungBMI() {

        String beratInput = etBerat.getText().toString().trim();
        String tinggiInput = etTinggi.getText().toString().trim();

        if (beratInput.isEmpty() || tinggiInput.isEmpty()) {
            Toast.makeText(this,
                    "Berat dan tinggi badan harus diisi",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        try {

            double berat = Double.parseDouble(
                    beratInput.replace(",", "."));

            double tinggi = Double.parseDouble(
                    tinggiInput.replace(",", "."));

            if (berat <= 0 || berat > 500) {
                etBerat.setError("Masukkan berat yang valid");
                return;
            }

            if (tinggi <= 0 || tinggi > 300) {
                etTinggi.setError("Masukkan tinggi yang valid");
                return;
            }

            double tinggiMeter = tinggi / 100;

            double bmi = berat /
                    (tinggiMeter * tinggiMeter);

            String kategori;
            String keterangan;

            if (bmi < 18.5) {

                kategori = "Berat Badan Kurang";
                keterangan = "Berat badan berada di bawah rentang BMI normal.";

            } else if (bmi < 23) {

                kategori = "Normal";
                keterangan = "BMI berada dalam rentang normal.";

            } else if (bmi < 25) {

                kategori = "Berat Badan Berlebih";
                keterangan = "BMI berada pada rentang berat badan berlebih.";

            } else if (bmi < 30) {

                kategori = "Obesitas Tingkat I";
                keterangan = "BMI berada pada rentang obesitas tingkat I.";

            } else {

                kategori = "Obesitas Tingkat II";
                keterangan = "BMI berada pada rentang obesitas tingkat II.";
            }

            kategoriTerakhir = kategori;

            tvHasil.setText(String.format(
                    Locale.getDefault(),
                    "BMI Anda: %.2f", bmi));

            tvKategori.setText(
                    "Kategori: " + kategori +
                            "\n\n" + keterangan +
                            "\n\nBMI merupakan alat skrining sederhana, " +
                            "bukan diagnosis kesehatan.");

            simpanRiwayat(
                    berat, tinggi, bmi, kategori);

        } catch (NumberFormatException e) {

            Toast.makeText(this,
                    "Masukkan angka yang benar",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void simpanRiwayat(
            double berat,
            double tinggi,
            double bmi,
            String kategori) {

        SharedPreferences preferences =
                getSharedPreferences(
                        "RiwayatBMI", MODE_PRIVATE);

        String dataLama =
                preferences.getString("data", "[]");

        try {

            JSONArray array = new JSONArray(dataLama);

            JSONObject objek = new JSONObject();

            String tanggal = new SimpleDateFormat(
                    "dd-MM-yyyy HH:mm",
                    Locale.getDefault()).format(new Date());

            objek.put("berat", berat);
            objek.put("tinggi", tinggi);
            objek.put("bmi", bmi);
            objek.put("kategori", kategori);
            objek.put("tanggal", tanggal);

            array.put(objek);

            // Maksimal menyimpan 50 riwayat
            while (array.length() > 50) {
                array.remove(0);
            }

            preferences.edit()
                    .putString("data", array.toString())
                    .apply();

        } catch (Exception e) {

            Toast.makeText(this,
                    "Gagal menyimpan riwayat",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
