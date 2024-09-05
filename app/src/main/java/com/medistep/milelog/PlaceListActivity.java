package com.medistep.milelog;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.data.dao.PlaceDAO;
import com.medistep.milelog.databinding.ActivityMainBinding;
import com.medistep.milelog.databinding.ActivityPlaceListBinding;
import com.medistep.milelog.models.Place;

import java.util.List;


public class PlaceListActivity extends AppCompatActivity {

    private ActivityPlaceListBinding binding;
    private RecyclerView recyclerView;
    private PlaceAdapter placeAdapter;
    private PlaceDAO placeDAO;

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
        List<Place> placeList = placeDAO.getAllPlaces();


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
            placeAdapter = new PlaceAdapter(placeList);
            recyclerView.setAdapter(placeAdapter);
        }
    }
}