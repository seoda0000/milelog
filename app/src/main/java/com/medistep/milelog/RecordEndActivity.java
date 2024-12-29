package com.medistep.milelog;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.databinding.ActivityRecordBinding;
import com.medistep.milelog.databinding.ActivityRecordEndBinding;
import com.medistep.milelog.model.Car;
import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.IntentTag;
import com.medistep.milelog.util.PlaceType;

public class RecordEndActivity extends AppCompatActivity {

    private static final String TAG = "RecordEndActivity";

    ActivityRecordEndBinding binding;
    Place selectedPlace;
    ConstraintLayout beforeButton;
    ConstraintLayout afterButton;
    boolean isEnd;
    Car car;
    private ImageButton backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRecordEndBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        isEnd = false;
        CarPref carPref = new CarPref(this);
        car = carPref.loadCar();

        Intent intent = getIntent();
        if (intent != null) {
            selectedPlace = (Place) intent.getSerializableExtra(IntentTag.RECORD_PLACE);
        }

        initView();
    }

    private void initView() {
        backButton = binding.backButton;

        backButton.setOnClickListener(v -> finish());

        // 장소 설정
        binding.nameTextView.setText(selectedPlace.getName());
        binding.addressTextView.setText(selectedPlace.getAddress());
        binding.categoryTag.setText(selectedPlace.getCategory());

        // 주행거리
        binding.editTextNumber.setText(String.valueOf(car.getTotalMileage()));

        // 버튼 설정

        beforeButton = binding.beforeButton;
        afterButton = binding.afterButton;

        beforeButton.setOnClickListener(v -> {
            isEnd = false;
            binding.endDistance.setVisibility(View.GONE);
            binding.beforeButtonText.setTextColor(ContextCompat.getColor(this, R.color.white));
            binding.afterButtonText.setTextColor(ContextCompat.getColor(this, R.color.black));
            beforeButton.setBackgroundResource(R.color.orange);
            beforeButton.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_orange));
            afterButton.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_background));
            binding.button.setBackgroundColor(ContextCompat.getColor(this, R.color.orange));

        });

        afterButton.setOnClickListener(v -> {
            isEnd = true;
            binding.endDistance.setVisibility(View.VISIBLE);
            binding.beforeButtonText.setTextColor(ContextCompat.getColor(this, R.color.black));
            binding.afterButtonText.setTextColor(ContextCompat.getColor(this, R.color.white));
            beforeButton.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_background));
            afterButton.setBackground(ContextCompat.getDrawable(this, R.drawable.round_rectangle_deepgreen));
            binding.button.setBackgroundColor(ContextCompat.getColor(this, R.color.deepgreen));
        });

        binding.button.setOnClickListener(v->{ // RecordActivity로 이동
            Intent intent = new Intent(RecordEndActivity.this, RecordActivity.class);
            intent.putExtra(IntentTag.RECORD_PLACE, selectedPlace);
            intent.putExtra(IntentTag.RECORD_PLACE_TYPE, PlaceType.END);
            intent.putExtra(IntentTag.RECORD_DISTANCE, binding.editTextNumber.getText().toString());
            intent.putExtra(IntentTag.RECORD_IS_END, isEnd);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });
    }
}