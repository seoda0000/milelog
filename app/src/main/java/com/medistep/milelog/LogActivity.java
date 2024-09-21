package com.medistep.milelog;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.DatePicker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.data.dao.LogDAO;
import com.medistep.milelog.databinding.ActivityLogBinding;
import com.medistep.milelog.model.Log;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class LogActivity extends AppCompatActivity {
    private static final String TAG = "LogActivity";

    private ActivityLogBinding binding;
    private RecyclerView recyclerView;
    private LogAdapter logAdapter;
    private List<Log> logList;
    private LogDAO logDAO;
    private List<Log> filteredlogList;

    private Date startDate, endDate;

    private SimpleDateFormat logDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
    private SimpleDateFormat displayDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLogBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        // DAO와 리스트 초기화
        logDAO = new LogDAO(this);
        logList = logDAO.getAllLogs();


        // RecyclerView 설정
        recyclerView = findViewById(R.id.logRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        logAdapter = new LogAdapter(logList);
        recyclerView.setAdapter(logAdapter);

        initView();

    }

    private void initView() {

        if (logList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            binding.imgNoLog.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            binding.imgNoLog.setVisibility(View.GONE);
        }

        // 시작 날짜 선택
        binding.startDateText.setOnClickListener(v -> showDatePickerDialog((date, view) -> {
            startDate = date;
            binding.startDateText.setText(displayDateFormat.format(date)); // 화면에 표시할 형식은 "yyyy-MM-dd"
            filterLogsByDate();
        }));

        // 종료 날짜 선택
        binding.endDateText.setOnClickListener(v -> showDatePickerDialog((date, view) -> {
            endDate = date;
            binding.endDateText.setText(displayDateFormat.format(date)); // 화면에 표시할 형식은 "yyyy-MM-dd"
            filterLogsByDate();
        }));

        //FAB
        binding.excelFAB.setOnClickListener(v -> {
            // TODO 엑셀 저장 로직
        });

        if (logList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            binding.imgNoLog.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            binding.imgNoLog.setVisibility(View.GONE);
        }
    }

    private void showDatePickerDialog(DatePickerListener listener) {
        Calendar calendar = Calendar.getInstance();
        new DatePickerDialog(LogActivity.this, (view, year, month, dayOfMonth) -> {
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(year, month, dayOfMonth);
            listener.onDateSelected(selectedDate.getTime(), view);
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
    }

    interface DatePickerListener {
        void onDateSelected(Date date, DatePicker view);
    }

    // 선택한 날짜 범위로 로그 필터링
    private void filterLogsByDate() {
        if (startDate == null || endDate == null) return;

        List<Log> filteredLogs = new ArrayList<>();
        for (Log log : logList) {
            try {
                // 로그의 날짜를 "yyyy-MM-dd'T'HH:mm:ss" 형식으로 파싱
                Date logDate = logDateFormat.parse(log.getDate());
                if (logDate != null && logDate.compareTo(startDate) >= 0 && logDate.compareTo(endDate) <= 0) {
                    filteredLogs.add(log);
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        logAdapter.updateLogs(filteredLogs);
    }


}