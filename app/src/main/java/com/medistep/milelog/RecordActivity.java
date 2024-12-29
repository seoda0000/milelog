package com.medistep.milelog;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import android.widget.ImageButton;
import android.widget.TimePicker;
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
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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
    private ImageButton backButton;
    private LocalDate date;
    private LocalTime time;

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
        backButton = binding.backButton;

        backButton.setOnClickListener(v -> finish());

        if (mileLog.getDate() == null) {
            // 오늘 날짜 가져오기
            setCurrentDateTime(LocalDateTime.now());
            binding.distanceStartText.setText(car.getTotalMileage() + "km");
            mileLog.setMileStart(car.getTotalMileage());
            mileLog.setMileEnd(car.getTotalMileage());

        } else {

            completed();
            setCurrentDateTime(LocalDateTime.parse(mileLog.getDate(), dateTimeFormatter));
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


        binding.dateText.setOnClickListener(v -> {

            String[] parts = mileLog.getDate().split("T");
            String datePart = parts[0]; // 날짜 부분: "2024-12-29"

            // "-"로 분리하여 년, 월, 일을 추출
            String[] dateComponents = datePart.split("-");
            int year = Integer.parseInt(dateComponents[0]); // 년
            int month = Integer.parseInt(dateComponents[1]); // 월
            int day = Integer.parseInt(dateComponents[2]); // 일

            Log.d(TAG, "initView: " + mileLog.getDate());
            // DatePickerDialog 생성 및 띄우기
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RecordActivity.this,
                    (DatePicker view, int selectedYear, int selectedMonth, int selectedDay) -> {
                        // 선택한 날짜를 TextView에 표시
                        setCurrentDateTime(LocalDateTime.of(LocalDate.of(selectedYear, selectedMonth + 1, selectedDay), time));
                    },
                    year, month - 1, day
            );
            datePickerDialog.show();
        });

        // TextView 클릭 리스너 설정
        binding.timeText.setOnClickListener(v -> {
            // TimePickerDialog 생성 및 표시
            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    RecordActivity.this,
                    (TimePicker view, int selectedHour, int selectedMinute) -> {
                        // 선택한 시간으로 TextView 업데이트
                        setCurrentDateTime(LocalDateTime.of(date, LocalTime.of(selectedHour, selectedMinute)));
                    },
                    time.getHour(), time.getMinute(), true
            );
            timePickerDialog.show();
        });


        binding.editDistanceStart.setOnClickListener(v -> {
            StartMileageFragment bottomSheet = StartMileageFragment.newInstance(mileLog.getMileStart(), true);
            bottomSheet.show(getSupportFragmentManager(), bottomSheet.getTag());
        });

        binding.editDistanceEnd.setOnClickListener(v -> {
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

    private void setCurrentDateTime(LocalDateTime localDateTime) {
        date = localDateTime.toLocalDate();
        time = localDateTime.toLocalTime();
        String formattedDate = date.format(dateFormatter);
        String formattedTime = time.format(timeFormatter);
        String formattedDateTime = LocalDateTime.of(date, time).format(dateTimeFormatter);

        // 텍스트뷰에 날짜와 시간 설정
        binding.dateText.setText(formattedDate);
        binding.timeText.setText(formattedTime);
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

        if (mileLog.getPlaceStart() != null && mileLog.getPlaceEnd() != null && mileLog.getMileStart() != null && mileLog.getMileEnd() != null) {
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
            binding.distanceStartText.setText(newMileage + "km");
            mileLog.setMileStart(newMileage);
        } else {
            binding.distanceEndText.setText(newMileage + "km");
            mileLog.setMileEnd(newMileage);
        }

        if (mileLog.getPlaceStart() != null && mileLog.getPlaceEnd() != null && mileLog.getMileStart() != null && mileLog.getMileEnd() != null) {
            completed();
        }

    }
}