package com.example.mrpotato;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

/**
 * Activity tunggal aplikasi MrPotato.
 * <p>
 * Menampilkan identitas pembuat (foto profil, nama, NIM) dan karakter Mr. Potato
 * yang tersusun dari 11 gambar PNG bertumpuk di dalam {@code FrameLayout}.
 * Setiap bagian tubuh selain badan dapat ditampilkan atau disembunyikan melalui
 * CheckBox; setiap perubahan memberi umpan balik berupa Toast dan {@code Log.d}.
 * Seluruh callback siklus hidup Activity juga dicatat ke Logcat.
 *
 * @author Muhammad Akram Mardin (22415060)
 */
public class MainActivity extends AppCompatActivity {

    /** Tag Logcat untuk seluruh log aplikasi. */
    private static final String TAG = "MrPotato";

    /** Toast terakhir, disimpan agar Toast baru langsung menggantikan yang lama. */
    private Toast toastTerakhir;

    /**
     * Bernilai true saat status CheckBox diubah secara massal: dipulihkan sistem
     * (misalnya setelah rotasi) atau lewat tombol Tampilkan/Sembunyikan Semua,
     * sehingga perubahan per CheckBox tidak memunculkan Toast satu per satu.
     */
    private boolean tanpaToast = false;

    /** Seluruh CheckBox bagian tubuh, dipakai oleh tombol aksi massal. */
    private final List<CheckBox> daftarCheckBox = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate dipanggil");

        aturPaddingSistem(findViewById(R.id.main));

        // Pengambilan view dan pemasangan listener: setiap pasangan CheckBox-ImageView
        // dihubungkan lewat satu helper agar logika tidak ditulis ulang 10 kali.
        bindToggle(findViewById(R.id.cbArms), findViewById(R.id.imgArms), R.string.label_tangan);
        bindToggle(findViewById(R.id.cbEars), findViewById(R.id.imgEars), R.string.label_telinga);
        bindToggle(findViewById(R.id.cbEyes), findViewById(R.id.imgEyes), R.string.label_mata);
        bindToggle(findViewById(R.id.cbEyebrows), findViewById(R.id.imgEyebrows), R.string.label_alis);
        bindToggle(findViewById(R.id.cbGlasses), findViewById(R.id.imgGlasses), R.string.label_kacamata);
        bindToggle(findViewById(R.id.cbHat), findViewById(R.id.imgHat), R.string.label_topi);
        bindToggle(findViewById(R.id.cbMouth), findViewById(R.id.imgMouth), R.string.label_mulut);
        bindToggle(findViewById(R.id.cbMustache), findViewById(R.id.imgMustache), R.string.label_kumis);
        bindToggle(findViewById(R.id.cbNose), findViewById(R.id.imgNose), R.string.label_hidung);
        bindToggle(findViewById(R.id.cbShoes), findViewById(R.id.imgShoes), R.string.label_sepatu);

        // Bonus: tombol aksi massal
        Button btnTampilSemua = findViewById(R.id.btnTampilSemua);
        Button btnSembunyiSemua = findViewById(R.id.btnSembunyiSemua);
        btnTampilSemua.setOnClickListener(v -> aturSemua(true));
        btnSembunyiSemua.setOnClickListener(v -> aturSemua(false));
    }

    /**
     * Mencentang atau menghapus centang seluruh CheckBox sekaligus. Listener tiap
     * CheckBox tetap berjalan sehingga gambar dan Log.d selalu sinkron dengan
     * status CheckBox; Toast diringkas menjadi satu pesan.
     *
     * @param tampil true untuk menampilkan semua bagian, false untuk menyembunyikan
     */
    private void aturSemua(boolean tampil) {
        tanpaToast = true;
        for (CheckBox checkBox : daftarCheckBox) {
            checkBox.setChecked(tampil);
        }
        tanpaToast = false;

        String pesan = getString(tampil ? R.string.toast_tampil_semua : R.string.toast_sembunyi_semua);
        Log.d(TAG, "Tombol aksi massal: " + pesan);
        tampilkanToast(pesan);
    }

    /**
     * Menghubungkan satu CheckBox dengan ImageView bagian tubuh yang dikendalikannya.
     * Tercentang = {@link View#VISIBLE}, tidak tercentang = {@link View#GONE}.
     *
     * @param checkBox  CheckBox pengendali
     * @param imageView gambar bagian tubuh yang ditampilkan/disembunyikan
     * @param labelRes  resource nama bagian tubuh untuk teks Toast dan Log
     */
    private void bindToggle(CheckBox checkBox, ImageView imageView, @StringRes int labelRes) {
        daftarCheckBox.add(checkBox);

        // Samakan visibilitas awal dengan status CheckBox (semua tercentang saat dibuka)
        aturVisibilitas(imageView, checkBox.isChecked());

        // Listener perubahan status CheckBox
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            aturVisibilitas(imageView, isChecked);

            String pesan = getString(isChecked ? R.string.toast_tampil : R.string.toast_sembunyi,
                    getString(labelRes));
            Log.d(TAG, "CheckBox " + getResources().getResourceEntryName(buttonView.getId())
                    + " -> " + isChecked + " : " + pesan);

            if (!tanpaToast) {
                tampilkanToast(pesan);
            }
        });
    }

    /** Mengatur visibilitas gambar memakai setVisibility (GONE saat disembunyikan). */
    private void aturVisibilitas(ImageView imageView, boolean tampil) {
        imageView.setVisibility(tampil ? View.VISIBLE : View.GONE);
    }

    /** Menampilkan Toast singkat dan membatalkan Toast sebelumnya agar tidak menumpuk. */
    private void tampilkanToast(String pesan) {
        if (toastTerakhir != null) {
            toastTerakhir.cancel();
        }
        toastTerakhir = Toast.makeText(this, pesan, Toast.LENGTH_SHORT);
        toastTerakhir.show();
    }

    /**
     * Menambahkan inset status bar / navigation bar ke padding root
     * agar konten tidak tertutup bilah sistem (edge-to-edge).
     */
    private void aturPaddingSistem(View root) {
        final int kiri = root.getPaddingLeft();
        final int atas = root.getPaddingTop();
        final int kanan = root.getPaddingRight();
        final int bawah = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bilah = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(kiri + bilah.left, atas + bilah.top,
                    kanan + bilah.right, bawah + bilah.bottom);
            return insets;
        });
    }

    // ---------------------------------------------------------------------
    // Log siklus hidup Activity
    // ---------------------------------------------------------------------

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        // Status CheckBox dipulihkan otomatis oleh sistem; listener tetap
        // memperbarui gambar, tetapi Toast tidak ditampilkan.
        tanpaToast = true;
        super.onRestoreInstanceState(savedInstanceState);
        tanpaToast = false;
        Log.d(TAG, "onRestoreInstanceState dipanggil");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart dipanggil");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume dipanggil");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause dipanggil");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop dipanggil");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart dipanggil");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy dipanggil");
    }
}
