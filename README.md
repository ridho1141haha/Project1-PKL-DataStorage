# Catatan Storage PKL — Implementasi SharedPreferences Android (Java)

Aplikasi Android sederhana berbasis **Java** untuk mempraktikkan penyimpanan data lokal persisten menggunakan `SharedPreferences` (`MODE_PRIVATE`, `SharedPreferences.Editor`, `putString()`, `putInt()`, `apply()`, pemulihan data pada `onCreate()`, auto-save pada `onPause()`, serta penghapusan data dengan `clear()`).

---

## Identitas Siswa
- **Nama:** Ridho Alhasan
- **Kelas:** XII PPLG A
- **No. Absen:** 30
- **Sekolah:** SMKN 2 Surakarta
- **Mata Pelajaran:** Pemrograman Perangkat Bergerak XII (Guru: Isna Aldila Kusuma Putra, S.Kom)
- **Package Name:** `com.ridho.datastoragepkl`
- **Min SDK / Target SDK:** 24 / 34

---

## Fitur Utama
1. **Input Nama & Catatan Harian:** Menyimpan data teks menggunakan `editor.putString()`.
2. **Counter Aktivitas (`+1`):** Menyimpan bilangan bulat menggunakan `editor.putInt()` dan membacanya via `getInt()`.
3. **Mode Privat (`MODE_PRIVATE`):** Data disimpan ke file `com.ridho.datastoragepkl.prefs` yang hanya dapat diakses oleh aplikasi ini.
4. **Pemulihan Data (`onCreate`):** Data otomatis dipulihkan saat aplikasi dibuka kembali meski sebelumnya ditutup paksa.
5. **Auto-Save (`onPause`):** State terakhir otomatis disimpan saat Activity masuk ke background.
6. **Hapus Data (`clear`):** Menghapus seluruh pasangan key-value menggunakan `editor.clear(); editor.apply();` dan mereset tampilan.

---

## Cara Build APK
```bash
# Linux / macOS
./gradlew assembleDebug

# Windows (PowerShell / CMD)
.\gradlew.bat assembleDebug
```
Output APK akan terbentuk di:
`app/build/outputs/apk/debug/app-debug.apk`

---

## Preview Screenshot Aplikasi

| Kondisi Awal (Input) | Data Tersimpan (`apply()`) | Setelah Clear (`clear()`) |
| :---: | :---: | :---: |
| ![Awal](docs/screenshots/SS_01_Awal.png) | ![Tersimpan](docs/screenshots/SS_02_Tersimpan.png) | ![Clear](docs/screenshots/SS_03_Clear.png) |
