package com.medistep.milelog;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.medistep.milelog.databinding.ActivityRecordBinding;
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
    ActivityRecordBinding binding;
    private ActivityResultLauncher<Intent> placeListLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecordBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        log = new Log();

        initView();

        // ActivityResultLauncher 초기화
        placeListLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null) {
                            String type = data.getStringExtra(IntentTag.RECORD_PLACE_TYPE);
                            Place selectedPlace = (Place) data.getSerializableExtra(IntentTag.RECORD_PLACE);
                            if (selectedPlace != null) {
                                if (type.equals(PlaceType.START)) {
                                    binding.placeStartText.setText(selectedPlace.getName());
                                    binding.placeStartAddress.setText(selectedPlace.getAddress());
                                    binding.placeStartAddress.setVisibility(View.VISIBLE);
                                    log.setPlaceStart(selectedPlace.getPlacePk());
                                } else {
                                    binding.placeEndText.setText(selectedPlace.getName());
                                    binding.placeEndAddress.setText(selectedPlace.getAddress());
                                    binding.placeEndAddress.setVisibility(View.VISIBLE);
                                    binding.categoryText.setText(selectedPlace.getCategory());
                                    log.setPlaceEnd(selectedPlace.getPlacePk());
                                    log.setCategory(selectedPlace.getCategory());
                                }

                            }
                        }
                    }
                }
        );






    }

    private void initView() {

        // 오늘 날짜 가져오기
        LocalDateTime now = LocalDateTime.now();

        // 날짜 포맷 설정 (0000년 0월 0일)
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy년 M월 d일");

        // 시각 포맷 설정 (오전/오후 00시 00분)
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("a hh시 mm분", Locale.getDefault());

        // 날짜와 시각을 ISO 8601 형식으로 저장 (yyyy-MM-dd'T'HH:mm:ss)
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

        binding.placeStartBtn.setOnClickListener(v-> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.START);
            placeListLauncher.launch(intent);
        });

        binding.placeEndBtn.setOnClickListener(v-> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.END);
            placeListLauncher.launch(intent);
        });

        binding.placeStartText.setOnClickListener(v-> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.START);
            placeListLauncher.launch(intent);
        });

        binding.placeEndText.setOnClickListener(v-> {
            Intent intent = new Intent(RecordActivity.this, PlaceListActivity.class);
            intent.putExtra(IntentTag.PLACE_LIST, PlaceType.END);
            placeListLauncher.launch(intent);
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Place selectedPlace = (Place) data.getSerializableExtra("selectedPlace");
            if (selectedPlace != null) {
                // 선택한 Place 객체를 처리
                // 예: 텍스트뷰에 Place 이름을 표시하거나 다른 동작 수행
                android.util.Log.d(TAG, "onActivityResult: "+selectedPlace.getName());
            }
        }
    }

}