package com.swu.fitcalc;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

public class MenuSehatActivity extends Activity {

    TextView tvKategoriMenu, tvRekomendasi;
    Button btnKembali, btnDetailResep;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_sehat);

        tvKategoriMenu = findViewById(R.id.tvKategoriMenu);
        tvRekomendasi = findViewById(R.id.tvRekomendasi);
        btnKembali = findViewById(R.id.btnKembali);
        btnDetailResep = findViewById(R.id.btnDetailResep);

        String kategori = getIntent().getStringExtra("kategori");

        if (kategori == null || kategori.isEmpty()) {
            kategori = "Umum";
        }

        tvKategoriMenu.setText("Kategori BMI: " + kategori);

        String rekomendasi;

        switch (kategori) {

            case "Berat Badan Kurang":
                rekomendasi =
                        "SARAPAN\n" +
                                "• Oatmeal, pisang, telur rebus dan susu\n\n" +
                                "MAKAN SIANG\n" +
                                "• Nasi, ayam panggang dan sayuran\n\n" +
                                "MAKAN MALAM\n" +
                                "• Sup sayuran, tahu dan buah segar\n\n" +
                                "Tips: Konsumsi makanan bergizi " +
                                "dengan porsi cukup dan teratur.";
                break;

            case "Normal":
                rekomendasi =
                        "SARAPAN\n" +
                                "• Oatmeal, pisang, telur rebus dan susu\n\n" +
                                "MAKAN SIANG\n" +
                                "• Nasi, ayam panggang dan sayuran\n\n" +
                                "MAKAN MALAM\n" +
                                "• Sup sayuran, tahu dan buah segar\n\n" +
                                "Tips: Pertahankan pola makan seimbang " +
                                "dan olahraga teratur.";
                break;

            case "Berat Badan Berlebih":
                rekomendasi =
                        "SARAPAN\n" +
                                "• Oatmeal dan telur rebus\n\n" +
                                "MAKAN SIANG\n" +
                                "• Nasi secukupnya, ayam panggang dan sayuran\n\n" +
                                "MAKAN MALAM\n" +
                                "• Sup sayuran, tahu dan buah segar\n\n" +
                                "Tips: Perhatikan porsi makan dan " +
                                "batasi minuman manis.";
                break;

            case "Obesitas Tingkat I":
            case "Obesitas Tingkat II":
                rekomendasi =
                        "SARAPAN\n" +
                                "• Oatmeal dan telur rebus\n\n" +
                                "MAKAN SIANG\n" +
                                "• Nasi secukupnya, ayam panggang dan sayuran\n\n" +
                                "MAKAN MALAM\n" +
                                "• Sup sayuran dan tahu\n\n" +
                                "Tips: Pilih makanan bergizi seimbang " +
                                "dan konsultasikan kebutuhan nutrisi " +
                                "dengan tenaga kesehatan.";
                break;

            default:
                rekomendasi =
                        "SARAPAN\n" +
                                "• Oatmeal, pisang dan telur rebus\n\n" +
                                "MAKAN SIANG\n" +
                                "• Nasi, ayam panggang dan sayuran\n\n" +
                                "MAKAN MALAM\n" +
                                "• Sup sayuran, tahu dan buah segar\n\n" +
                                "Tips: Terapkan pola makan bergizi " +
                                "dan seimbang setiap hari.";
                break;
        }

        tvRekomendasi.setText(rekomendasi);

        btnKembali.setOnClickListener(v -> finish());

        btnDetailResep.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MenuSehatActivity.this,
                    DetailMenuActivity.class);

            startActivity(intent);
        });
    }
}
