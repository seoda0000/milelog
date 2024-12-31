package com.medistep.milelog;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class StartMileageFragment extends BottomSheetDialogFragment  {

    private OnMileageUpdatedListener listener;
    private static final String ARG_MILEAGE = "totalMileage";
    private static final String ARG_IS_START = "isStart";
    private Integer mileage;
    private boolean isStart;

    public StartMileageFragment() {
    }// Listener 인터페이스 정의
    public interface OnMileageUpdatedListener {
        void onMileageUpdated(Integer newMileage, boolean isStart);
    }
    public static StartMileageFragment newInstance(Integer mileage, boolean isStart) {
        StartMileageFragment fragment = new StartMileageFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_MILEAGE, mileage); // 전달할 데이터 추가
        args.putBoolean(ARG_IS_START, isStart); // 전달할 데이터 추가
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
            mileage = getArguments().getInt(ARG_MILEAGE);
            isStart = getArguments().getBoolean(ARG_IS_START);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_start_mileage, container, false);

        if (!isStart) {
            TextView title = view.findViewById(R.id.distance_sheet_title);
            title.setText("도착 시점 주행거리");
        }

        EditText totalMileageEditText = view.findViewById(R.id.editTextNumber);
        totalMileageEditText.setText(String.valueOf(mileage));

        // 버튼 클릭 이벤트 설정
        view.findViewById(R.id.button).setOnClickListener(v -> {
            // EditText에서 새로운 totalMileage 값 가져오기
            String newMileageStr = totalMileageEditText.getText().toString();

            if (!newMileageStr.isEmpty()) {
                Integer newMileage = Integer.parseInt(newMileageStr);
                if (listener != null) {
                    listener.onMileageUpdated(newMileage, isStart);
                }
                dismiss();
            } else {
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