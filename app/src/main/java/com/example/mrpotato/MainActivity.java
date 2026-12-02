package com.example.mrpotato;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MrPotato";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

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
    }

    private void bindToggle(CheckBox checkBox, ImageView imageView, @StringRes int labelRes) {
        imageView.setVisibility(checkBox.isChecked() ? View.VISIBLE : View.GONE);
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            imageView.setVisibility(isChecked ? View.VISIBLE : View.GONE);
            String pesan = getString(isChecked ? R.string.toast_tampil : R.string.toast_sembunyi,
                    getString(labelRes));
            Toast.makeText(this, pesan, Toast.LENGTH_SHORT).show();
            Log.d(TAG, pesan);
        });
    }
}
