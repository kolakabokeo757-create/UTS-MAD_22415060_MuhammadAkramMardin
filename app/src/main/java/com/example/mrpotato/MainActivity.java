package com.example.mrpotato;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MrPotato";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imgHat = findViewById(R.id.imgHat);
        CheckBox cbHat = findViewById(R.id.cbHat);

        cbHat.setOnCheckedChangeListener((buttonView, isChecked) -> {
            imgHat.setVisibility(isChecked ? View.VISIBLE : View.GONE);
            String pesan = getString(isChecked ? R.string.toast_tampil : R.string.toast_sembunyi,
                    getString(R.string.label_topi));
            Toast.makeText(this, pesan, Toast.LENGTH_SHORT).show();
            Log.d(TAG, "cbHat: " + pesan);
        });
    }
}
