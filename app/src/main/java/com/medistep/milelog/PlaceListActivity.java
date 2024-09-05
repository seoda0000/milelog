package com.medistep.milelog;


import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.data.dao.PlaceDAO;
import com.medistep.milelog.databinding.ActivityPlaceListBinding;
import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.HangulUtils;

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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPlaceListBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);

        //FAB
        binding.placeFAB.setOnClickListener(v->{
            Intent intent = new Intent(PlaceListActivity.this, PlaceAddActivity.class);
            startActivity(intent);
        });

        // PlaceDAO 초기화
        placeDAO = new PlaceDAO(this);
        placeList = placeDAO.getAllPlaces();
        filteredPlaceList = new ArrayList<>(placeList); // 필터링된 리스트 초기화


        // RecyclerView 설정
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Place 리스트가 비었을 때 이미지 표시, 그렇지 않으면 RecyclerView 표시
        if (placeList.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            binding.imgNoLocation.setVisibility(View.VISIBLE);
             } else {
            recyclerView.setVisibility(View.VISIBLE);
            binding.imgNoLocation.setVisibility(View.GONE);
            // 어댑터 설정
            placeAdapter = new PlaceAdapter(filteredPlaceList);
            recyclerView.setAdapter(placeAdapter);
        }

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