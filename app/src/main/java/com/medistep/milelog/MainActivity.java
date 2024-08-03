package com.medistep.milelog;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.medistep.milelog.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefs";
    private static final String DRIVER_KEY = "driver";
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        checkDriverPreference();
        initView();
    }

    private void initView() {
        binding.distanceUpdateBtn.setOnClickListener(v -> {
            DistanceBottomSheetFragment bottomSheet = new DistanceBottomSheetFragment();
            bottomSheet.show(getSupportFragmentManager(), "MyBottomSheetDialogFragment");
        });

        binding.mainButtonDriver.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, DriverActivity.class);
            startActivity(intent);
        });

        binding.mainButtonCar.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, CarActivity.class);
            startActivity(intent);
        });

        binding.mainButtonLocation.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, LocationActivity.class);
            startActivity(intent);
        });
    }

    private void checkDriverPreference() {
        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String driver = sharedPreferences.getString(DRIVER_KEY, null);

        if (driver == null) {
            showAlert();
        }
    }

    private void showAlert() {
        new AlertDialog.Builder(this)
                .setTitle("Alert")
                .setMessage("Driver key is not set.")
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                })
                .show();
    }

}