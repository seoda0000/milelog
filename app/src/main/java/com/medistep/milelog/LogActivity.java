package com.medistep.milelog;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.data.dao.MileLogDAO;
import com.medistep.milelog.data.pref.DriverPref;
import com.medistep.milelog.databinding.ActivityLogBinding;
import com.medistep.milelog.model.MileLog;
import com.medistep.milelog.model.Driver;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
    private List<MileLog> mileLogList;
    private MileLogDAO mileLogDAO;
    private List<MileLog> filteredlogList;
    private Date startDate, endDate;
    private DriverPref driverPref;
    private Driver driver;

    // 로그의 날짜 형식
    private SimpleDateFormat logDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
    // 화면에 표시할 날짜 형식
    private SimpleDateFormat displayDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLogBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        driverPref = new DriverPref(this);
        driver = driverPref.loadDriver();

        // DAO 초기화 및 로그 데이터 로드
        mileLogDAO = new MileLogDAO(this);
        mileLogList = mileLogDAO.getAllLogs();
        filteredlogList = new ArrayList<>(mileLogList);

        // RecyclerView 설정
        recyclerView = binding.logRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        logAdapter = new LogAdapter(filteredlogList);
        recyclerView.setAdapter(logAdapter);

        // 뷰 초기화 및 상태 관리
        initView();
    }

    private void initView() {
        // 로그 데이터가 있는지 확인하고 UI 상태 업데이트
        updateUIState();

        // 시작 날짜 선택
        binding.startDateText.setOnClickListener(v -> showDatePickerDialog((date, view) -> {
            startDate = date;
            binding.startDateText.setText(displayDateFormat.format(date)); // 날짜 포맷팅
            filterLogsByDate();
        }));

        // 종료 날짜 선택
        binding.endDateText.setOnClickListener(v -> showDatePickerDialog((date, view) -> {
            endDate = date;
            binding.endDateText.setText(displayDateFormat.format(date)); // 날짜 포맷팅
            filterLogsByDate();
        }));

        // Excel 내보내기 버튼
        binding.excelFAB.setOnClickListener(v -> {
            try {
                // 엑셀 파일 생성 및 전송
                File excelFile = createExcelFile(filteredlogList);
                if (excelFile != null) {
                    shareExcelFile(excelFile);
                }
            } catch (IOException e) {
                Log.e(TAG, "Error creating Excel file", e);
            }
        });
    }

    // filteredLogList를 엑셀 파일로 저장하는 메서드
    private File createExcelFile(List<MileLog> filteredLogList) throws IOException {
        // 엑셀 워크북 생성
        Workbook workbook = new XSSFWorkbook();
        // 시트 생성
        Sheet sheet = workbook.createSheet("Logs");

        // 첫 번째 행 (헤더 생성)
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("년도");
        headerRow.createCell(1).setCellValue("월");
        headerRow.createCell(2).setCellValue("일");
        headerRow.createCell(3).setCellValue("부서");
        headerRow.createCell(4).setCellValue("성명");
        headerRow.createCell(5).setCellValue("구분");
        headerRow.createCell(6).setCellValue("분류(출)");
        headerRow.createCell(7).setCellValue("출발지명");
        headerRow.createCell(8).setCellValue("주소");
        headerRow.createCell(9).setCellValue("분류(도)");
        headerRow.createCell(10).setCellValue("도착지명");
        headerRow.createCell(11).setCellValue("주소");
        headerRow.createCell(12).setCellValue("주행km");
        headerRow.createCell(13).setCellValue("비고");
        headerRow.createCell(14).setCellValue("from");
        headerRow.createCell(15).setCellValue("through");
        headerRow.createCell(16).setCellValue("to");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        LocalDateTime dateTime;
        // 로그 데이터 작성
        int rowNum = 1;
        for (MileLog log : filteredLogList) {
            Row row = sheet.createRow(rowNum++);


            // 문자열을 LocalDateTime으로 파싱
            dateTime = LocalDateTime.parse(log.getDate(), formatter);

            // 연도, 월, 일 추출
            int year = dateTime.getYear();
            int month = dateTime.getMonthValue();
            int day = dateTime.getDayOfMonth();

            row.createCell(0).setCellValue(year);
            row.createCell(0).setCellValue(month);
            row.createCell(0).setCellValue(day);
            row.createCell(0).setCellValue("대표");
            row.createCell(0).setCellValue(driver.getName());
            row.createCell(0).setCellValue("업무용(왕복)");
            row.createCell(3).setCellValue(log.getPlaceStart().getCategory());
            row.createCell(3).setCellValue(log.getPlaceStart().getName());
            row.createCell(3).setCellValue(log.getPlaceStart().getAddress());
            row.createCell(3).setCellValue(log.getPlaceEnd().getCategory());
            row.createCell(3).setCellValue(log.getPlaceEnd().getName());
            row.createCell(3).setCellValue(log.getPlaceEnd().getAddress());
            row.createCell(1).setCellValue(log.getMileStart()-log.getMileEnd());
            row.createCell(1).setCellValue("");
            row.createCell(4).setCellValue(log.getMileStart());
            row.createCell(5).setCellValue("");
            row.createCell(6).setCellValue(log.getMileEnd());
        }

        // 임시 디렉토리에서 파일 생성
        File cacheDir = getCacheDir();
        File excelFile = new File(cacheDir, "logs_" + System.currentTimeMillis() + ".xlsx");

        try (FileOutputStream fileOut = new FileOutputStream(excelFile)) {
            workbook.write(fileOut);
        } finally {
            workbook.close();
        }

        return excelFile;
    }

    // 생성된 엑셀 파일을 공유하는 메서드
    private void shareExcelFile(File excelFile) {
        // 파일을 Uri로 변환 (FileProvider를 사용)
        Uri fileUri = FileProvider.getUriForFile(this, getPackageName() + ".provider", excelFile);

        // 공유 인텐트 생성
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        shareIntent.putExtra(Intent.EXTRA_STREAM, fileUri);
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Filtered Logs");
        shareIntent.putExtra(Intent.EXTRA_TEXT, "Here is the log report.");

        // 카카오톡, 메일 등의 앱을 선택할 수 있는 인텐트
        shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION); // 파일에 대한 읽기 권한 부여
        startActivity(Intent.createChooser(shareIntent, "Share Excel file via"));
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

    // 선택된 날짜 범위에 따른 로그 필터링
    private void filterLogsByDate() {
        if (startDate == null || endDate == null) return;

        filteredlogList.clear();
        for (MileLog mileLog : mileLogList) {
            try {
                Date logDate = logDateFormat.parse(mileLog.getDate());
                if (logDate != null && logDate.compareTo(startDate) >= 0 && logDate.compareTo(endDate) <= 0) {
                    filteredlogList.add(mileLog);
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        logAdapter.updateLogs(filteredlogList);
        updateUIState(); // 필터링 후 UI 상태 업데이트
    }

    // 로그가 없는 경우 UI 상태를 업데이트
    private void updateUIState() {
        if (filteredlogList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            binding.imgNoLog.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            binding.imgNoLog.setVisibility(View.GONE);
        }
    }
}
