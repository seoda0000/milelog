package com.medistep.milelog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.medistep.milelog.R;
import com.medistep.milelog.model.Log;
import java.util.List;

public class LogAdapter extends RecyclerView.Adapter<LogAdapter.LogViewHolder> {

    private List<Log> logList;

    public LogAdapter(List<Log> logList) {
        this.logList = logList;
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
        Log log = logList.get(position);
        holder.bind(log);
    }

    @Override
    public int getItemCount() {
        return logList.size();
    }

    public void updateLogs(List<Log> newLogList) {
        this.logList = newLogList;
        notifyDataSetChanged();
    }

    public class LogViewHolder extends RecyclerView.ViewHolder {

        private TextView mileStartTextView;
        private TextView mileEndTextView;
        private TextView placeStartTextView;
        private TextView placeEndTextView;
        private TextView dateTextView;
        private TextView categoryTextView;

        public LogViewHolder(@NonNull View itemView) {
            super(itemView);
            mileStartTextView = itemView.findViewById(R.id.mileStartTextView);
            mileEndTextView = itemView.findViewById(R.id.mileEndTextView);
            placeStartTextView = itemView.findViewById(R.id.placeStartTextView);
            placeEndTextView = itemView.findViewById(R.id.placeEndTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            categoryTextView = itemView.findViewById(R.id.categoryTextView);
        }

        public void bind(Log log) {
            mileStartTextView.setText("Mile Start: " + log.getMileStart());
            mileEndTextView.setText("Mile End: " + log.getMileEnd());
            placeStartTextView.setText("Place Start: " + log.getPlaceStart());
            placeEndTextView.setText("Place End: " + log.getPlaceEnd());
            dateTextView.setText("Date: " + log.getDate());
            categoryTextView.setText("Category: " + log.getCategory());
        }
    }
}

