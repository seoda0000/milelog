package com.medistep.milelog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;

import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.data.pref.DriverPref;
import com.medistep.milelog.databinding.ActivityCarBinding;
import com.medistep.milelog.model.Car;
import com.medistep.milelog.model.Driver;

import java.util.Objects;

public class CarActivity extends AppCompatActivity {

    private ActivityCarBinding binding;
    private Driver driver;
    private CarPref carPref;
    private Car car;

    private EditText typeText;
    private EditText numberText;
    private EditText mileageText;
    private String legalEntity;
    private ConstraintLayout legalPersonalBtn;
    private ConstraintLayout legalCorporateBtn;
    private Button button;
    private ImageView personalIcon;
    private ImageView corporateIcon;
    private ImageView backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCarBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        DriverPref driverPref = new DriverPref(this);
        carPref = new CarPref(this);
        driver = driverPref.loadDriver();
        car = carPref.loadCar();

        initView();

    }

    private void initView() {

        typeText = binding.typeText;
        numberText = binding.numberText;
        mileageText = binding.mileageText;
        button = binding.button;
        legalPersonalBtn = binding.legalPersonalBtn;
        legalCorporateBtn = binding.legalCorporateBtn;
        personalIcon = binding.personalIcon;
        corporateIcon = binding.corporateIcon;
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

        typeText.addTextChangedListener(textWatcher);
        numberText.addTextChangedListener(textWatcher);
        mileageText.addTextChangedListener(textWatcher);

        legalPersonalBtn.setOnClickListener(v -> {
            legalCorporateBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_background));
            legalPersonalBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));
            corporateIcon.setImageResource(R.drawable.icon_corporate);
            personalIcon.setImageResource(R.drawable.icon_personal_white);
            binding.personalText.setTextColor(ContextCompat.getColor(this, R.color.white));
            binding.corporateText.setTextColor(ContextCompat.getColor(this, R.color.grey));
            legalEntity = "개인";
        });

        legalCorporateBtn.setOnClickListener(v -> {
            binding.personalText.setTextColor(ContextCompat.getColor(this, R.color.grey));
            legalPersonalBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_background));
            legalCorporateBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));
            corporateIcon.setImageResource(R.drawable.icon_corporate_white);
            personalIcon.setImageResource(R.drawable.icon_personal);
            binding.corporateText.setTextColor(ContextCompat.getColor(this, R.color.white));
            legalEntity = "법인";
        });

        button.setOnClickListener(v -> {
            car.setType(typeText.getText().toString());
            car.setNumber(numberText.getText().toString());
            car.setLegalEntity(legalEntity);
            car.setTotalMileage(Integer.valueOf(mileageText.getText().toString()));
            car.setInitialMileage(Integer.valueOf(mileageText.getText().toString()));
            carPref.saveCar(car);


            if (driver.getName() != null) {
                // 모든 스택을 다 지우고 Main으로
                Intent intent = new Intent(CarActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
            } else {
                // 현재 Activity만 지우고 다음 페이지로
                Intent intent = new Intent(CarActivity.this, DriverActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish(); // Finish DriverActivity to remove it from the stack
            }
        });

        if (car.getNumber() != null) { // 기존 사용자
            binding.helloText1.setVisibility(View.GONE);
            binding.helloText2.setVisibility(View.GONE);
            typeText.setText(car.getType());
            numberText.setText(car.getNumber());
            mileageText.setText(String.valueOf(car.getTotalMileage()));

            legalEntity = car.getLegalEntity();

            if (Objects.equals(legalEntity, "개인")) {
                legalPersonalBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));
                legalCorporateBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_background));
                binding.personalText.setTextColor(ContextCompat.getColor(this, R.color.white));

                personalIcon.setImageResource(R.drawable.icon_personal_white);
            } else {
                legalCorporateBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));
                legalPersonalBtn.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_background));
                binding.corporateText.setTextColor(ContextCompat.getColor(this, R.color.white));
                corporateIcon.setImageResource(R.drawable.icon_corporate_white);
            }

            button.setBackgroundColor(ContextCompat.getColor(this, R.color.deepgreen));
            button.setText("수정하기");
            button.setEnabled(true);

        } else { // 신규 사용자

        }
    }

    private void checkInputFields() {
        String type = typeText.getText().toString().trim();
        String number = numberText.getText().toString().trim();
        String mileage = mileageText.getText().toString().trim();

        if (!type.isEmpty() && !number.isEmpty() && !mileage.isEmpty() && legalEntity != null) {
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