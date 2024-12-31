package com.medistep.milelog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.data.pref.DriverPref;
import com.medistep.milelog.data.pref.MileLogPref;
import com.medistep.milelog.databinding.ActivityMainBinding;
import com.medistep.milelog.model.Car;
import com.medistep.milelog.model.Driver;
import com.medistep.milelog.model.MileLog;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MainActivity extends AppCompatActivity implements TotalMileageFragment.OnMileageUpdatedListener {

    private ActivityMainBinding binding;
    private Driver driver;
    private Car car;
    private MileLog mileLog;
    private final DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy년 M월 d일");


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        updatePref();
        initView();
    }

    private void initView() {
        binding.mainTextDate.setText(LocalDateTime.now().format(outputFormatter));

        binding.distanceUpdateBtn.setOnClickListener(v -> {
            TotalMileageFragment bottomSheet = new TotalMileageFragment();
            bottomSheet.show(getSupportFragmentManager(), "MyBottomSheetDialogFragment");
        });

        binding.mainButtonDriver.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DriverActivity.class);
            startActivity(intent);
        });

        binding.mainButtonCar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CarActivity.class);
            startActivity(intent);
        });

        binding.mainButtonLocation.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PlaceListActivity.class);
            startActivity(intent);
        });

        binding.mainLog.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LogActivity.class);
            startActivity(intent);
        });
    }

    private void checkPref() {

        if (driver.getName() != null) { // 기존 사용자
            binding.mainTextHello.setText("좋은 하루 보내세요, " + driver.getName() + "님 \uD83D\uDC4B");

            if (car.getNumber() != null) { // 기존 차량
                binding.mainBanner.setOnClickListener(v -> {
                    Intent intent = new Intent(MainActivity.this, RecordActivity.class);
                    startActivity(intent);
                });

                if (mileLog.getDate() == null) { // 운행 전

                    binding.mainBannerImg.setVisibility(View.VISIBLE);
                    binding.mainBannerTitle.setText("운행 기록하기");
                    binding.mainBannerDesc.setText(car.getType());
                    binding.mainBannerBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));

                } else { // 운행 중

                    binding.mainBannerImg.setVisibility(View.GONE);
                    binding.mainBannerLottie.setVisibility(View.VISIBLE);
                    binding.mainBannerTitle.setText("운행 기록 중...");
                    binding.mainBannerDesc.setText(
                            "출발지 : " + mileLog.getPlaceStart().getName() + "\n"
                                    + "도착지 : " + mileLog.getPlaceEnd().getName());
                    binding.mainBannerBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_orange));
                }
            } else {
                binding.mainBannerTitle.setText("차량 등록하기");
                binding.mainBannerDesc.setText("차량의 정보가 필요해요.");
                binding.mainBanner.setOnClickListener(v -> {
                    Intent intent = new Intent(MainActivity.this, CarActivity.class);
                    startActivity(intent);
                });
            }
        } else {
            binding.mainBannerTitle.setText("운전자 등록하기");
            binding.mainBannerDesc.setText("처음 오셨나요?");

            binding.mainBanner.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, DriverActivity.class);
                startActivity(intent);
            });
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        updatePref();
    }

    @Override
    public void onMileageUpdated(Integer newMileage) {
        updatePref();
    }

    private void updatePref() {
        DriverPref driverPref = new DriverPref(this);
        CarPref carPref = new CarPref(this);
        MileLogPref mileLogPref = new MileLogPref(this);

        driver = driverPref.loadDriver();
        car = carPref.loadCar();
        mileLog = mileLogPref.loadLog();

        binding.mainDistanceText.setText(car.getTotalMileage() + "km");

        checkPref();
    }
}