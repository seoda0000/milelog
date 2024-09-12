package com.medistep.milelog;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.databinding.ActivityRecordBinding;
import com.medistep.milelog.model.Car;
import com.medistep.milelog.model.Log;
import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.IntentTag;
import com.medistep.milelog.util.PlaceType;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class RecordActivity extends AppCompatActivity {
    private static final String TAG = "RecordActivity";
    Log log;
    Car car;
    ActivityRecordBinding binding;
    Place placeStart;
    Place placeEnd;
    boolean isEnd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecordBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        log = new Log();
        CarPref carPref = new CarPref(this);
        car = carPref.loadCar();

        initView();


    }

    private void initView() {

        // 오늘 날짜 가져오기
        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy년 M월 d일");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("a hh시 mm분", Locale.getDefault());
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

        // 오늘 날짜를 원하는 형식으로 포맷팅
        String formattedDate = now.format(dateFormatter);
        String formattedTime = now.format(timeFormatter);
        String formattedDateTime = now.format(dateTimeFormatter);

        // 텍스트뷰에 날짜와 시간 설정
        binding.dateText.setText(formattedDate);
        binding.timeText.setText(formattedTime);

        // 로그 객체에 ISO 8601 형식으로 날짜-시간 설정
        log.setDate(formattedDateTime);

        binding.distanceStartText.setText(String.valueOf(car.getTotalMileage()) + "km");

        binding.placeStartBtn.setOnClickListener(v -> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.START);
            startActivity(intent);
        });

        binding.placeEndBtn.setOnClickListener(v -> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.END);
            startActivity(intent);
        });

        binding.placeStartText.setOnClickListener(v -> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.START);
            startActivity(intent);
        });

        binding.placeEndText.setOnClickListener(v -> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.END);
            startActivity(intent);
        });
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);  // 새로운 Intent 설정
        android.util.Log.d(TAG, "onResume: " + intent);
        String type = intent.getStringExtra(IntentTag.RECORD_PLACE_TYPE);
        android.util.Log.d(TAG, "type: " + type);
        if (intent != null && type != null) {
            if (type.equals(PlaceType.START)) {
                placeStart = (Place) intent.getSerializableExtra(IntentTag.RECORD_PLACE);

                binding.placeStartText.setText(placeStart.getName());
                binding.placeStartAddress.setText(placeStart.getAddress());
                binding.placeStartAddress.setVisibility(View.VISIBLE);
                log.setPlaceStart(placeStart.getPlacePk());

            } else if (type.equals(PlaceType.END)) {
                placeEnd = (Place) intent.getSerializableExtra(IntentTag.RECORD_PLACE);
                isEnd = intent.getBooleanExtra(IntentTag.RECORD_IS_END, false);
                String distanceEnd = intent.getStringExtra(IntentTag.RECORD_DISTANCE);
                binding.distanceEndText.setText(distanceEnd + "km");

                binding.placeEndText.setText(placeEnd.getName());
                binding.placeEndAddress.setText(placeEnd.getAddress());
                binding.placeEndAddress.setVisibility(View.VISIBLE);
                binding.categoryText.setText(placeEnd.getCategory());
                log.setPlaceEnd(placeEnd.getPlacePk());
                log.setCategory(placeEnd.getCategory());
            }
        }
    
        if (placeStart == null) {
            binding.button.setText("출발지를 입력해주세요");
        } else if (placeEnd == null) {
            binding.button.setText("도착지를 입력해주세요");
        } else if (!isEnd) {
            binding.button.setText("운행 시작하기");
            binding.button.setEnabled(true);
            binding.button.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.orange));
        } else {
            binding.helloText1.setText("고생하셨습니다!");
            binding.helloText2.setText("이제 운행을 기록해봐요🥳");
            binding.placeStartTag.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
            binding.placeEndTag.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
            binding.button.setText("기록 완료");
            binding.button.setEnabled(true);
            binding.button.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
        }
    }

}