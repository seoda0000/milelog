package com.medistep.milelog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.model.MileLog;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

public class LogAdapter extends RecyclerView.Adapter<LogAdapter.LogViewHolder> {

    private List<MileLog> mileLogList;

    private final DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
    private final DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yy/M/d HH:mm");


    public LogAdapter(List<MileLog> mileLogList) {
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

    public class LogViewHolder extends RecyclerView.ViewHolder {

        private TextView mileStartTextView;
        private TextView mileEndTextView;
        private TextView placeStartTextView;
        private TextView placeEndTextView;
        private TextView dateTextView;
        private TextView totalKmTextView;

        public LogViewHolder(@NonNull View itemView) {
            super(itemView);
            mileStartTextView = itemView.findViewById(R.id.mileStartTextView);
            mileEndTextView = itemView.findViewById(R.id.mileEndTextView);
            placeStartTextView = itemView.findViewById(R.id.placeStartTextView);
            placeEndTextView = itemView.findViewById(R.id.placeEndTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            totalKmTextView = itemView.findViewById(R.id.totalKmTextView);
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

