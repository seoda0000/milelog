package com.medistep.milelog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.data.dao.MileLogDAO;
import com.medistep.milelog.model.MileLog;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class LogAdapter extends RecyclerView.Adapter<LogAdapter.LogViewHolder> {

    private List<MileLog> mileLogList;
    private final MileLogDAO mileLogDAO;
    private final DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private final DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yy/M/d HH:mm");

    // 생성자: DAO 초기화 및 데이터 로드
    public LogAdapter(Context context, List<MileLog> mileLogList) {
        this.mileLogDAO = new MileLogDAO(context);
        this.mileLogList = mileLogList;
    }

    @NonNull
    @Override
    public LogViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_log, parent, false);
        return new LogViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LogViewHolder holder, int position) {
        MileLog mileLog = mileLogList.get(position);
        holder.bind(mileLog);
    }

    @Override
    public int getItemCount() {
        return mileLogList.size();
    }

    public void updateLogs(List<MileLog> newMileLogList) {
        this.mileLogList = newMileLogList;
        notifyDataSetChanged();
    }

    // 로그 삭제 및 UI 업데이트
    public void deleteLog(int position, View itemView) {
        MileLog logToDelete = mileLogList.get(position);
        int deletedRows = mileLogDAO.deleteLog(logToDelete.getLogPk());

        if (deletedRows > 0) {
            mileLogList.remove(position);
            notifyItemRemoved(position);
            Toast.makeText(itemView.getContext(), "삭제되었습니다.", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(itemView.getContext(), "삭제 실패.", Toast.LENGTH_SHORT).show();
        }
    }

    public class LogViewHolder extends RecyclerView.ViewHolder {

        private final TextView mileStartTextView;
        private final TextView mileEndTextView;
        private final TextView placeStartTextView;
        private final TextView placeEndTextView;
        private final TextView dateTextView;
        private final TextView totalKmTextView;

        public LogViewHolder(@NonNull View itemView) {
            super(itemView);
            mileStartTextView = itemView.findViewById(R.id.mileStartTextView);
            mileEndTextView = itemView.findViewById(R.id.mileEndTextView);
            placeStartTextView = itemView.findViewById(R.id.placeStartTextView);
            placeEndTextView = itemView.findViewById(R.id.placeEndTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            totalKmTextView = itemView.findViewById(R.id.totalKmTextView);

            // 항목을 길게 눌렀을 때 AlertDialog 표시
            itemView.setOnLongClickListener(view -> {
                showAlertDialog(getAdapterPosition(), itemView);
                return true; // 길게 누른 후 추가 동작 방지
            });
        }

        private void showAlertDialog(int position, View itemView) {
            new androidx.appcompat.app.AlertDialog.Builder(itemView.getContext())
                    .setTitle("삭제 확인")
                    .setMessage("이 항목을 삭제하시겠습니까?")
                    .setPositiveButton("OK", (dialog, which) -> deleteLog(position, itemView))
                    .setNegativeButton("취소", null) // 취소 버튼은 아무 동작도 하지 않음
                    .show();
        }

        public void bind(MileLog mileLog) {
            mileStartTextView.setText(mileLog.getMileStart() + "km");
            mileEndTextView.setText(mileLog.getMileEnd() + "km");
            placeStartTextView.setText(mileLog.getPlaceStart().getName());
            placeEndTextView.setText(mileLog.getPlaceEnd().getName());

            LocalDateTime dateTime = LocalDateTime.parse(mileLog.getDate(), inputFormatter);
            String formattedDateTime = dateTime.format(outputFormatter);
            dateTextView.setText(formattedDateTime);

            totalKmTextView.setText((mileLog.getMileEnd() - mileLog.getMileStart()) + "km");
        }


    }
}
