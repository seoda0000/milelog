package com.medistep.milelog;

import android.content.Context;
import android.os.Bundle;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.medistep.milelog.data.pref.CarPref;
import com.medistep.milelog.model.Car;

public class DistanceBottomSheetFragment extends BottomSheetDialogFragment  {

    private OnMileageUpdatedListener listener;  // Listener 인터페이스

    public DistanceBottomSheetFragment() {
    }// Listener 인터페이스 정의
    public interface OnMileageUpdatedListener {
        void onMileageUpdated(int newMileage);
    }
    public static DistanceBottomSheetFragment newInstance(String param1, String param2) {
        DistanceBottomSheetFragment fragment = new DistanceBottomSheetFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        try {
            // Activity가 이 인터페이스를 구현했는지 확인하고 연결
            listener = (OnMileageUpdatedListener) context;
        } catch (ClassCastException e) {
            throw new ClassCastException(context.toString() + " must implement OnMileageUpdatedListener");
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_distance_bottom_sheet, container, false);

        // CarPref 인스턴스를 생성하고 Car 객체 로드
        CarPref carPref = new CarPref(getContext());
        Car car = carPref.loadCar();

        // totalMileage 가져오기
        int totalMileage = car.getTotalMileage();

        // TextView를 찾아 totalMileage 값을 설정
        EditText totalMileageEditText = view.findViewById(R.id.editTextNumber); // 해당 TextView ID로 변경 필요
        totalMileageEditText.setText(String.valueOf(totalMileage));

        // 버튼 클릭 이벤트 설정
        view.findViewById(R.id.button).setOnClickListener(v -> {
            // EditText에서 새로운 totalMileage 값 가져오기
            String newMileageStr = totalMileageEditText.getText().toString();

            if (!newMileageStr.isEmpty()) {
                int newTotalMileage = Integer.parseInt(newMileageStr);

                // Car의 totalMileage 업데이트
                car.setTotalMileage(newTotalMileage);
                carPref.saveCar(car);  // Car 데이터를 SharedPreferences에 저장

                // 업데이트 성공 메시지
                Toast.makeText(getContext(), "주행거리가 갱신되었습니다.", Toast.LENGTH_SHORT).show();
                // Listener를 통해 Activity로 업데이트된 mileage 전달
                if (listener != null) {
                    listener.onMileageUpdated(newTotalMileage);
                }

                dismiss();
            } else {
                // EditText가 비어있을 때 오류 메시지
                Toast.makeText(getContext(), "주행거리를 입력해주세요.", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
    @Override
    public void onDetach() {
        super.onDetach();
        listener = null;  // Fragment가 Detach될 때 listener 해제
    }

}