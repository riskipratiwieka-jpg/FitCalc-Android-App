package com.swu.fitcalc;

import com.swu.fitcalc.BuildConfig;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AIChatActivity extends Activity {

    EditText etPertanyaan;
    Button btnKirim;
    TextView tvChat;

    ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_chat);

        etPertanyaan = findViewById(R.id.etPertanyaan);
        btnKirim = findViewById(R.id.btnKirim);
        tvChat = findViewById(R.id.tvChat);

        btnKirim.setOnClickListener(v -> {

            String pertanyaan =
                    etPertanyaan.getText().toString().trim();

            if (pertanyaan.isEmpty()) {
                etPertanyaan.setError("Pertanyaan harus diisi");
                return;
            }

            tvChat.append("\n\nKamu: " + pertanyaan);
            etPertanyaan.setText("");

            btnKirim.setEnabled(false);
            btnKirim.setText("Memproses...");

            executor.execute(() -> {
                String jawaban = tanyaAI(pertanyaan);

                runOnUiThread(() -> {
                    tvChat.append("\n\nAI: " + jawaban);

                    btnKirim.setEnabled(true);
                    btnKirim.setText("Kirim Pertanyaan");
                });
            });
        });
    }

    private String tanyaAI(String pertanyaan) {

        HttpURLConnection connection = null;

        try {
            URL url = new URL(
                    "https://openrouter.ai/api/v1/chat/completions"
            );

            connection = (HttpURLConnection)
                    url.openConnection();

            connection.setRequestMethod("POST");
            connection.setConnectTimeout(30000);
            connection.setReadTimeout(60000);
            connection.setDoOutput(true);

            connection.setRequestProperty(
                    "Authorization",
                    "Bearer " + BuildConfig.OPENROUTER_API_KEY
            );
            connection.setRequestProperty(
                    "Content-Type",
                    "application/json"
            );

            JSONObject body = new JSONObject();

            body.put("model", "openrouter/free");

            JSONArray messages = new JSONArray();

            JSONObject system = new JSONObject();
            system.put("role", "system");
            system.put("content",
                    "Kamu adalah FitCalc AI, asisten kesehatan. " +
                            "Berikan rekomendasi makanan sehat, menu harian, " +
                            "dan tips menjaga berat badan menggunakan bahasa " +
                            "Indonesia yang sederhana. Jangan memberikan " +
                            "diagnosis medis atau menjanjikan hasil penurunan berat badan."
            );

            messages.put(system);

            JSONObject user = new JSONObject();
            user.put("role", "user");
            user.put("content", pertanyaan);

            messages.put(user);

            body.put("messages", messages);

            byte[] data = body.toString()
                    .getBytes(StandardCharsets.UTF_8);

            try (OutputStream os =
                         connection.getOutputStream()) {
                os.write(data);
            }

            int responseCode =
                    connection.getResponseCode();

            InputStream input;

            if (responseCode >= 200 &&
                    responseCode < 300) {
                input = connection.getInputStream();
            } else {
                input = connection.getErrorStream();

                if (input == null) {
                    return "Terjadi kesalahan. Kode: "
                            + responseCode;
                }
            }

            StringBuilder result = new StringBuilder();

            try (BufferedReader reader =
                         new BufferedReader(
                                 new InputStreamReader(
                                         input, StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    result.append(line);
                }
            }

            JSONObject response =
                    new JSONObject(result.toString());

            if (responseCode < 200 ||
                    responseCode >= 300) {
                return "API Error " + responseCode +
                        ": " + result;
            }

            JSONArray choices =
                    response.getJSONArray("choices");

            JSONObject message = choices
                    .getJSONObject(0)
                    .getJSONObject("message");

            return message.getString("content");

        } catch (Exception e) {

            return "Gagal menghubungkan AI: "
                    + e.getMessage();

        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }
}
