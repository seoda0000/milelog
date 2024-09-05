package com.medistep.milelog;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.medistep.milelog.data.dao.PlaceDAO;

public class PlaceAddActivity extends AppCompatActivity {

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
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_place_add);



        // View 참조
        nameEditText = findViewById(R.id.nameEditText);
        addressEditText = findViewById(R.id.addressEditText);
        categoryEditText = findViewById(R.id.categoryEditText);
        memoEditText = findViewById(R.id.memoEditText);
        isStarredCheckBox = findViewById(R.id.isStarredCheckBox);
        saveButton = findViewById(R.id.saveButton);

        // PlaceDAO 초기화
        placeDAO = new PlaceDAO(this);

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

                // 유효성 검사
                if (name.isEmpty() || address.isEmpty()) {
                    Toast.makeText(PlaceAddActivity.this, "이름과 주소를 입력해주세요.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Place 추가
                placeDAO.insertPlace(name, address, isStarred, category, memo);

                // 저장 완료 메시지
                Toast.makeText(PlaceAddActivity.this, "Place가 저장되었습니다.", Toast.LENGTH_SHORT).show();

                // 입력 완료 후 액티비티 종료
                finish();
            }
        });
    }
}