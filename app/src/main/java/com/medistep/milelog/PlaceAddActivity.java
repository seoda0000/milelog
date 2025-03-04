package com.medistep.milelog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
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
import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.IntentTag;

import java.time.LocalDate;

public class PlaceAddActivity extends AppCompatActivity {

    private ActivityPlaceAddBinding binding;
    private EditText nameEditText;
    private EditText addressEditText;
    private EditText categoryEditText;
    private EditText memoEditText;
    private CheckBox isStarredCheckBox;
    private Button saveButton;
    private PlaceDAO placeDAO;
    private Place selectedPlace;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPlaceAddBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Intent intent = getIntent();
        if (intent != null) {
            selectedPlace = (Place) intent.getSerializableExtra(IntentTag.PLACE_ADD);
        }

        // PlaceDAO 초기화
        placeDAO = new PlaceDAO(this);
        initView();
    }

    private void initView() {
        // View 참조
        nameEditText = binding.nameText;
        addressEditText = binding.addressText;
        categoryEditText = binding.categoryText;
        memoEditText = binding.memoText;
        isStarredCheckBox = binding.isStarredCheckBox;
        saveButton = binding.saveButton;
        backButton = binding.backButton;

        backButton.setOnClickListener(v -> finish());

        categoryEditText.setOnClickListener(v -> {
            PlaceCategoryFragment bottomSheet = new PlaceCategoryFragment(selectedCategory -> {
                categoryEditText.setText(selectedCategory);
            });
            bottomSheet.show(getSupportFragmentManager(), "CategoryBottomSheet");
        });

        // 수정: 정보 채우기
        if (selectedPlace != null) {
            nameEditText.setText(selectedPlace.getName());
            addressEditText.setText(selectedPlace.getAddress());
            categoryEditText.setText(selectedPlace.getCategory());
            memoEditText.setText(selectedPlace.getMemo());
            if (selectedPlace.isStarred()) {
                isStarredCheckBox.isChecked();
            }
            saveButton.setText("변경사항이 없습니다.");
        }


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
        memoEditText.addTextChangedListener(textWatcher);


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

                if (selectedPlace == null) { // 신규 장소 추가
                    placeDAO.insertPlace(name, address, isStarred, category, memo);
                    Toast.makeText(PlaceAddActivity.this, "방문처가 저장되었습니다.", Toast.LENGTH_SHORT).show();
                } else {
                    placeDAO.updatePlace(selectedPlace.getPlacePk(), name, address, isStarred, category, memo, selectedPlace.getLastVisitDate());
                    Toast.makeText(PlaceAddActivity.this, "방문처가 수정되었습니다.", Toast.LENGTH_SHORT).show();
                }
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
            if (selectedPlace != null) {
                saveButton.setText("수정하기");

            } else {
                saveButton.setText("저장하기");

            }
            saveButton.setEnabled(true);
        } else {
            saveButton.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.grey));
            saveButton.setEnabled(false);
        }
    }
}