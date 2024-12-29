package com.medistep.milelog;


import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.data.dao.PlaceDAO;
import com.medistep.milelog.databinding.ActivityPlaceListBinding;
import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.HangulUtils;
import com.medistep.milelog.util.IntentTag;
import com.medistep.milelog.util.PlaceType;

import java.util.ArrayList;
import java.util.List;


public class PlaceListActivity extends AppCompatActivity {

    private static final String TAG = "PlaceListActivity";
    private ActivityPlaceListBinding binding;
    private RecyclerView recyclerView;
    private PlaceAdapter placeAdapter;
    private PlaceDAO placeDAO;
    private List<Place> placeList;
    private List<Place> filteredPlaceList;
    private EditText searchEditText;
    private ImageButton backButton;

    private String from;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPlaceListBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        Intent intent = getIntent();
        if (intent != null) {
            from = intent.getStringExtra(IntentTag.PLACE_LIST);
        }


        // DAO와 리스트 초기화
        placeDAO = new PlaceDAO(this);
        placeList = new ArrayList<>();
        filteredPlaceList = new ArrayList<>();

        // RecyclerView 설정
        recyclerView = findViewById(R.id.placeRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


        initView();


        // 초기 데이터 불러오기
        loadPlaces();
    }

    private void initView() {
        backButton = binding.backButton;

        backButton.setOnClickListener(v -> finish());

        if (from == null) {

        } else if (from.equals(PlaceType.START)) {
            binding.titleText.setText("출발지 입력");
        } else if (from.equals(PlaceType.END)) {
            binding.titleText.setText("도착지 입력");
        }

        //FAB
        binding.placeFAB.setOnClickListener(v -> {
            Intent intent = new Intent(PlaceListActivity.this, PlaceAddActivity.class);
            startActivity(intent);
        });

        // 검색 EditText 설정
        searchEditText = findViewById(R.id.searchEditText);
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Do nothing
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterPlacesByChosung(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Do nothing
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadPlaces();  // 데이터 새로고침
    }

    // 데이터를 다시 불러오는 메서드
    private void loadPlaces() {
        placeList = placeDAO.getAllPlaces();  // Place 데이터를 DB에서 다시 가져옴

        // Place 리스트가 비었을 때 이미지 표시, 그렇지 않으면 RecyclerView 표시
        if (placeList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            binding.imgNoLocation.setVisibility(View.VISIBLE);
        } else {
            recyclerView.setVisibility(View.VISIBLE);
            binding.imgNoLocation.setVisibility(View.GONE);

            filteredPlaceList.clear();
            filteredPlaceList.addAll(placeList);  // 필터링 리스트도 업데이트
            // 어댑터 설정
            if (placeAdapter == null) {
                // 어댑터 설정
                placeAdapter = new PlaceAdapter(filteredPlaceList, position -> {
                    Place selectedPlace = filteredPlaceList.get(position);

                    if (from == null) {
                        // PlaceDetailPage로 이동
                        Intent intent = new Intent(PlaceListActivity.this, PlaceAddActivity.class);
                        intent.putExtra(IntentTag.PLACE_ADD, selectedPlace);  // Place 객체 전달
                        startActivity(intent);
                    } else if (from.equals(PlaceType.START)) {
                        // 선택한 Place 객체를 RecordActivity로 전달하고 Activity 종료
                        Intent intent = new Intent(PlaceListActivity.this, RecordActivity.class);
                        intent.putExtra(IntentTag.RECORD_PLACE, selectedPlace);  // Place 객체 전달
                        intent.putExtra(IntentTag.RECORD_PLACE_TYPE, PlaceType.START);
                        intent.setFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                        startActivity(intent);
                        finish();

                    } else if (from.equals(PlaceType.END)) {
                        // 선택한 Place 객체를 RecordEndActivity로 전달하고 Activity 종료
                        Intent intent = new Intent(PlaceListActivity.this, RecordEndActivity.class);
                        intent.putExtra(IntentTag.RECORD_PLACE, selectedPlace);  // Place 객체 전달
                        startActivity(intent);
                    }
                });
                recyclerView.setAdapter(placeAdapter);
            } else {
                placeAdapter.notifyDataSetChanged();  // 어댑터에 데이터 변경 알림
            }
        }


    }

    // 초성으로 필터링
    private void filterPlacesByChosung(String query) {

        filteredPlaceList.clear();
        if (query.isEmpty()) {
            // 검색어가 없으면 전체 리스트 표시
            filteredPlaceList.addAll(placeList);
        } else {
            String queryChosung = HangulUtils.getChosung(query); // 검색어의 초성 추출
            for (Place place : placeList) {
                String placeChosung = HangulUtils.getChosung(place.getName()); // Place 이름의 초성 추출
                if (placeChosung.contains(queryChosung)) {
                    filteredPlaceList.add(place);
                }
            }
        }
        placeAdapter.notifyDataSetChanged(); // 리스트 갱신
    }
}