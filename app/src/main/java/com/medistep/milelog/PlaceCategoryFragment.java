package com.medistep.milelog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.model.Car;

public class PlaceCategoryFragment extends BottomSheetDialogFragment  {

    private OnCategorySelectedListener listener;

    public interface OnCategorySelectedListener {
        void onCategorySelected(String category);
    }

    public PlaceCategoryFragment(OnCategorySelectedListener listener) {
        this.listener = listener;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_place_category, container, false);

        // 리스트 항목 클릭 리스너 설정
        view.findViewById(R.id.tvCompany).setOnClickListener(v -> selectCategory("회사"));
        view.findViewById(R.id.tvClient).setOnClickListener(v -> selectCategory("거래처"));
        view.findViewById(R.id.tvOther).setOnClickListener(v -> selectCategory("기타"));

        return view;
    }

    private void selectCategory(String category) {
        if (listener != null) {
            listener.onCategorySelected(category);
        }
        dismiss();
    }

}