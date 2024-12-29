package com.medistep.milelog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.data.pref.DriverPref;
import com.medistep.milelog.databinding.ActivityDriverBinding;
import com.medistep.milelog.model.Car;
import com.medistep.milelog.model.Driver;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DriverActivity extends AppCompatActivity {

    private ActivityDriverBinding binding;
    private DriverPref driverPref;
    private Driver driver;
    private Car car;

    private EditText nameText;
    private EditText companyText;
    private EditText emailText;
    private Button button;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDriverBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        driverPref = new DriverPref(this);
        driver = driverPref.loadDriver();
        CarPref carPref = new CarPref(this);
        car = carPref.loadCar();
        initView();
    }

    private void initView() {

        nameText = binding.nameText;
        companyText = binding.companyText;
        emailText = binding.emailText;
        button = binding.button;
        backButton = binding.backButton;

        backButton.setOnClickListener(v -> finish());

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                checkInputFields();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        nameText.addTextChangedListener(textWatcher);
        companyText.addTextChangedListener(textWatcher);
        emailText.addTextChangedListener(textWatcher);

        button.setOnClickListener(v-> {
            driver.setName(nameText.getText().toString());
            driver.setCompany(companyText.getText().toString());
            driver.setEmail(emailText.getText().toString());
            if (driver.getJoinDate() == null) {
                driver.setJoinDate(LocalDate.now());
            }
            driverPref.saveDriver(driver);

            if (car.getNumber() != null) {
                // 모든 스택을 다 지우고 Main으로
                Intent intent = new Intent(DriverActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            } else {
                // 현재 Activity만 지우고 다음 페이지로
                Intent intent = new Intent(DriverActivity.this, CarActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // Finish DriverActivity to remove it from the stack
            }
        });

        if (driver.getName() != null) { // 기존 사용자
            long days = ChronoUnit.DAYS.between(driver.getJoinDate(), LocalDate.now())+1;
            binding.helloText1.setText("마일로그와 함께한 지 " + days + "일째");
            binding.helloText2.setText("오늘도 반가워요, " + driver.getName() + "님 ☺");
            nameText.setText(driver.getName());
            companyText.setText(driver.getCompany());
            emailText.setText(driver.getEmail());
            button.setBackgroundColor(ContextCompat.getColor(this, R.color.deepgreen));
            button.setText("수정하기");
            button.setEnabled(true);
            
        } else { // 신규 사용자

        }
    }

    private void checkInputFields() {
        String name = nameText.getText().toString().trim();
        String company = companyText.getText().toString().trim();
        String email = emailText.getText().toString().trim();

        if (!name.isEmpty() && !company.isEmpty() && !email.isEmpty()) {
            // Change button color to red
            button.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
            button.setText("저장하기");
            button.setEnabled(true);
        } else {
            button.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.grey));
            button.setEnabled(false);
        }
    }

}