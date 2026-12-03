package com.ridho.datastoragepkl;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String PREF_FILE = "com.ridho.datastoragepkl.prefs";
    private static final String KEY_NAMA = "nama";
    private static final String KEY_CATATAN = "catatan";
    private static final String KEY_COUNT = "count";

    private SharedPreferences mPreferences;
    private EditText etNama;
    private EditText etCatatan;
    private TextView tvCounter;
    private TextView tvHasil;
    private int mCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etCatatan = findViewById(R.id.etCatatan);
        tvCounter = findViewById(R.id.tvCounter);
        tvHasil = findViewById(R.id.tvHasil);
        Button btnTambah = findViewById(R.id.btnTambah);
        Button btnSimpan = findViewById(R.id.btnSimpan);
        Button btnHapus = findViewById(R.id.btnHapus);

        mPreferences = getSharedPreferences(PREF_FILE, MODE_PRIVATE);

        // Pulihkan data dari SharedPreferences saat aplikasi dibuka
        loadData();

        btnTambah.setOnClickListener(v -> {
            mCount++;
            tvCounter.setText(String.valueOf(mCount));
        });

        btnSimpan.setOnClickListener(v -> {
            saveData();
            Toast.makeText(
                    MainActivity.this,
                    getString(R.string.toast_simpan),
                    Toast.LENGTH_SHORT
            ).show();
        });

        btnHapus.setOnClickListener(v -> clearData());
    }

    /**
     * Memulihkan data terakhir dari SharedPreferences menggunakan getString dan getInt.
     */
    private void loadData() {
        String nama = mPreferences.getString(KEY_NAMA, "");
        String catatan = mPreferences.getString(KEY_CATATAN, "");
        mCount = mPreferences.getInt(KEY_COUNT, 0);

        etNama.setText(nama);
        etCatatan.setText(catatan);
        tvCounter.setText(String.valueOf(mCount));
        updateHasilView(nama, catatan, mCount);
    }

    /**
     * Menyimpan state input ke SharedPreferences menggunakan Editor dan apply().
     */
    private void saveData() {
        String nama = etNama.getText().toString().trim();
        String catatan = etCatatan.getText().toString().trim();

        SharedPreferences.Editor editor = mPreferences.edit();
        editor.putString(KEY_NAMA, nama);
        editor.putString(KEY_CATATAN, catatan);
        editor.putInt(KEY_COUNT, mCount);
        editor.apply();

        updateHasilView(nama, catatan, mCount);
    }

    /**
     * Menghapus seluruh data SharedPreferences dengan clear() dan mereset tampilan.
     */
    private void clearData() {
        SharedPreferences.Editor editor = mPreferences.edit();
        editor.clear();
        editor.apply();

        mCount = 0;
        etNama.setText("");
        etCatatan.setText("");
        tvCounter.setText("0");
        tvHasil.setText(getString(R.string.hasil_kosong));

        Toast.makeText(
                MainActivity.this,
                getString(R.string.toast_hapus),
                Toast.LENGTH_SHORT
        ).show();
    }

    private void updateHasilView(String nama, String catatan, int count) {
        if (nama.isEmpty() && catatan.isEmpty() && count == 0) {
            tvHasil.setText(getString(R.string.hasil_kosong));
            return;
        }
        String hasil = "Nama: " + (nama.isEmpty() ? "-" : nama) + "\n"
                + "Catatan: " + (catatan.isEmpty() ? "-" : catatan) + "\n"
                + "Counter: " + count;
        tvHasil.setText(hasil);
    }

    /**
     * Auto-save state terakhir saat Activity masuk ke background (onPause).
     */
    @Override
    protected void onPause() {
        super.onPause();
        saveData();
    }
}
