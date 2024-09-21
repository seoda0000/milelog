package com.medistep.milelog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.medistep.milelog.data.dao.MileLogDAO;
import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.data.pref.MileLogPref;
import com.medistep.milelog.databinding.ActivityRecordBinding;
import com.medistep.milelog.model.Car;
import com.medistep.milelog.model.MileLog;
import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.IntentTag;
import com.medistep.milelog.util.PlaceType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class RecordActivity extends AppCompatActivity implements StartMileageFragment.OnMileageUpdatedListener {
    private static final String TAG = "RecordActivity";
    private MileLogDAO mileLogDAO;
    private MileLog mileLog;
    private Car car;
    private ActivityRecordBinding binding;
    private Place placeStart;
    private Place placeEnd;
    boolean isEnd;
    private MileLogPref mileLogPref;
    private CarPref carPref;

    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy년 M월 d일");
    private DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("a hh시 mm분", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecordBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        mileLogPref = new MileLogPref(this);
        mileLogDAO = new MileLogDAO(this);
        mileLog = mileLogPref.loadLog();
        carPref = new CarPref(this);
        car = carPref.loadCar();

        initView();


    }

    private void initView() {


        if (mileLog.getDate() == null) {
            // 오늘 날짜 가져오기
            setCurrentTime(LocalDateTime.now());
            binding.distanceStartText.setText(String.valueOf(car.getTotalMileage()) + "km");
            mileLog.setMileStart(car.getTotalMileage());
            mileLog.setMileEnd(car.getTotalMileage());

        } else {

            completed();

            setCurrentTime(LocalDateTime.parse(mileLog.getDate(), dateTimeFormatter));
            binding.distanceStartText.setText(mileLog.getMileStart() + "km");

            placeStart = mileLog.getPlaceStart();
            binding.placeStartText.setText(placeStart.getName());
            binding.placeStartAddress.setText(placeStart.getAddress());
            binding.placeStartAddress.setVisibility(View.VISIBLE);

            if (mileLog.getPlaceEnd() != null) {
                placeEnd = mileLog.getPlaceEnd();
                isEnd = true;
                String distanceEnd = "0";
                binding.distanceEndText.setText(distanceEnd + "km");
                binding.placeEndText.setText(placeEnd.getName());
                binding.placeEndAddress.setText(placeEnd.getAddress());
                binding.placeEndAddress.setVisibility(View.VISIBLE);
                binding.categoryText.setText(placeEnd.getCategory());

                mileLog.setMileEnd(Integer.valueOf(distanceEnd));
            }


        }

        binding.editDistanceStart.setOnClickListener(v->{
            StartMileageFragment bottomSheet = StartMileageFragment.newInstance(mileLog.getMileStart(), true);
            bottomSheet.show(getSupportFragmentManager(), bottomSheet.getTag());
        });

        binding.editDistanceEnd.setOnClickListener(v->{
            StartMileageFragment bottomSheet = StartMileageFragment.newInstance(mileLog.getMileEnd(), false);
            bottomSheet.show(getSupportFragmentManager(), bottomSheet.getTag());
        });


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

    private void setCurrentTime(LocalDateTime localDateTime) {


        // 오늘 날짜를 원하는 형식으로 포맷팅
        String formattedDate = localDateTime.format(dateFormatter);
        String formattedTime = localDateTime.format(timeFormatter);
        String formattedDateTime = localDateTime.format(dateTimeFormatter);

        // 텍스트뷰에 날짜와 시간 설정
        binding.dateText.setText(formattedDate);
        binding.timeText.setText(formattedTime);

        // 로그 객체에 ISO 8601 형식으로 날짜-시간 설정
        mileLog.setDate(formattedDateTime);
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
                mileLog.setPlaceStart(placeStart);

            } else if (type.equals(PlaceType.END)) {
                placeEnd = (Place) intent.getSerializableExtra(IntentTag.RECORD_PLACE);
                isEnd = intent.getBooleanExtra(IntentTag.RECORD_IS_END, false);
                String distanceEnd = intent.getStringExtra(IntentTag.RECORD_DISTANCE);

                binding.distanceEndText.setText(distanceEnd + "km");
                binding.placeEndText.setText(placeEnd.getName());
                binding.placeEndAddress.setText(placeEnd.getAddress());
                binding.placeEndAddress.setVisibility(View.VISIBLE);
                binding.categoryText.setText(placeEnd.getCategory());

                mileLog.setMileEnd(Integer.valueOf(distanceEnd));
                mileLog.setPlaceEnd(placeEnd);
                mileLog.setCategory(placeEnd.getCategory());
            }
        }

        if (placeStart == null) { // 출발지 미입력
            binding.button.setText("출발지를 입력해주세요");
        } else if (placeEnd == null) { // 도착지 미입력
            binding.button.setText("도착지를 입력해주세요");
        } else if (!isEnd) { // 종료 전
            binding.button.setText("운행 시작하기");
            binding.button.setEnabled(true);
            binding.placeStartTag.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.orange));
            binding.placeEndTag.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.orange));
            binding.button.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.orange));
            mileLog.setMileEnd(null);
            binding.distanceEndText.setText("나중에 입력");


            binding.button.setOnClickListener(v -> {
                mileLogPref.saveLog(mileLog);
                Toast.makeText(RecordActivity.this, "운행이 시작되었습니다.", Toast.LENGTH_SHORT).show();
                finish();
            });

        }

        if (mileLog.getPlaceStart() != null && mileLog.getPlaceEnd() != null && mileLog.getMileStart() != null && mileLog.getMileEnd()!=null) {
            completed();
        } else {

        }


    }

    private void completed() {
        binding.helloText1.setText("고생하셨습니다!");
        binding.helloText2.setText("이제 운행을 기록해봐요🥳");
        binding.placeStartTag.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
        binding.placeEndTag.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
        binding.button.setText("기록 완료");
        binding.button.setEnabled(true);
        binding.button.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));

        binding.button.setOnClickListener(v -> {

            if (car.getTotalMileage() < mileLog.getMileEnd()) {
                car.setTotalMileage(mileLog.getMileEnd());
                carPref.saveCar(car);
            }

            mileLogDAO.insertLog(mileLog);
            mileLogPref.clearLogData();
            Toast.makeText(RecordActivity.this, "운행이 기록되었습니다.", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    @Override
    public void onMileageUpdated(int newMileage, boolean isStart) {
        if (isStart) {
            binding.distanceStartText.setText(newMileage+"km");
            mileLog.setMileStart(newMileage);
        } else {
            binding.distanceEndText.setText(newMileage+"km");
            mileLog.setMileEnd(newMileage);
        }

        if (mileLog.getPlaceStart() != null && mileLog.getPlaceEnd() != null && mileLog.getMileStart() != null && mileLog.getMileEnd()!=null) {
            completed();
        }

    }
}