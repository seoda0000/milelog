package com.medistep.milelog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.medistep.milelog.data.dao.PlaceDAO;
import com.medistep.milelog.databinding.ActivityMainBinding;
import com.medistep.milelog.databinding.ActivityPlaceAddBinding;

import java.time.LocalDate;

public class PlaceAddActivity extends AppCompatActivity {

    ActivityPlaceAddBinding binding;
    private EditText nameEditText;
    private EditText addressEditText;
    private EditText categoryEditText;
    private EditText memoEditText;
    private CheckBox isStarredCheckBox;
    private Button saveButton;

    private PlaceDAO placeDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPlaceAddBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        // View 참조
        nameEditText = findViewById(R.id.nameText);
        addressEditText = findViewById(R.id.addressText);
        categoryEditText = findViewById(R.id.categoryText);
        memoEditText = findViewById(R.id.memoText);
        isStarredCheckBox = findViewById(R.id.isStarredCheckBox);
        saveButton = findViewById(R.id.saveButton);

        // PlaceDAO 초기화
        placeDAO = new PlaceDAO(this);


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

        nameEditText.addTextChangedListener(textWatcher);
        addressEditText.addTextChangedListener(textWatcher);
        categoryEditText.addTextChangedListener(textWatcher);



        // 저장 버튼 클릭 리스너
        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 입력 데이터 가져오기
                String name = nameEditText.getText().toString();
                String address = addressEditText.getText().toString();
                String category = categoryEditText.getText().toString();
                String memo = memoEditText.getText().toString();
                boolean isStarred = isStarredCheckBox.isChecked();

                // Place 추가
                placeDAO.insertPlace(name, address, isStarred, category, memo);

                // 저장 완료 메시지
                Toast.makeText(PlaceAddActivity.this, "방문처가 저장되었습니다.", Toast.LENGTH_SHORT).show();

                // 입력 완료 후 액티비티 종료
                finish();
            }
        });
    }

    private void checkInputFields() {
        String name = nameEditText.getText().toString().trim();
        String category = categoryEditText.getText().toString().trim();
        String address = addressEditText.getText().toString().trim();

        if (!name.isEmpty() && !category.isEmpty() && !address.isEmpty()) {
            // Change button color to red
            saveButton.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.deepgreen));
            saveButton.setText("저장하기");
            saveButton.setEnabled(true);
        } else {
            saveButton.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.grey));
            saveButton.setEnabled(false);
        }
    }
}