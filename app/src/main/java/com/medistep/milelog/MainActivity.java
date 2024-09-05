package com.medistep.milelog;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.data.pref.DriverPref;
import com.medistep.milelog.databinding.ActivityMainBinding;
import com.medistep.milelog.models.Car;
import com.medistep.milelog.models.Driver;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private Driver driver;
    private Car car;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        DriverPref driverPref = new DriverPref(this);
        CarPref carPref = new CarPref(this);

        driver = driverPref.loadDriver();
        car = carPref.loadCar();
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
            Intent intent = new Intent(MainActivity.this, PlaceListActivity.class);
            startActivity(intent);
        });

        binding.mainLog.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, LogActivity.class);
            startActivity(intent);
        });
    }

    private void checkDriverPreference() {

        if (driver.getName() != null) { // 기존 사용자
            binding.mainTextHello.setText("좋은 하루 보내세요, "+ driver.getName()+"님 \uD83D\uDC4B");

            if (car.getNumber() != null) { // 기존 차량
                binding.mainDistanceText.setText(String.valueOf(car.getTotalMileage())+"km");
                binding.mainBannerTitle.setText("운행 기록하기");
                binding.mainBannerDesc.setText(car.getType());
                binding.mainBannerBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));
                binding.mainBanner.setOnClickListener(v->{
                    Intent intent = new Intent(MainActivity.this, RecordActivity.class);
                    startActivity(intent);
                });
            } else {
                binding.mainBannerTitle.setText("차량 등록하기");
                binding.mainBannerDesc.setText("차량의 정보가 필요해요.");
                binding.mainBanner.setOnClickListener(v->{
                    Intent intent = new Intent(MainActivity.this, CarActivity.class);
                    startActivity(intent);
                });
            }


        } else {
            binding.mainBannerTitle.setText("운전자 등록하기");
            binding.mainBannerDesc.setText("처음 오셨나요?");

            binding.mainBanner.setOnClickListener(v->{
                Intent intent = new Intent(MainActivity.this, DriverActivity.class);
                startActivity(intent);
            });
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