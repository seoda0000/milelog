package com.medistep.milelog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.medistep.milelog.model.Place;
import com.medistep.milelog.util.NumberValue;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder> {

    private List<Place> placeList;
    private OnPlaceClickListener onPlaceClickListener;

    // 인터페이스 정의
    public interface OnPlaceClickListener {
        void onPlaceClick(int position);
    }

    // 생성자에 클릭 리스너 추가
    public PlaceAdapter(List<Place> placeList, OnPlaceClickListener onPlaceClickListener) {
        this.placeList = placeList;
        this.onPlaceClickListener = onPlaceClickListener;
    }

    @NonNull
    @Override
    public PlaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_place, parent, false);
        return new PlaceViewHolder(view, onPlaceClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaceViewHolder holder, int position) {
        Place place = placeList.get(position);
        holder.nameText.setText(place.getName());
        holder.addressText.setText(place.getAddress());
        holder.categoryTag.setText(place.getCategory());

        // 최근 방문
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate inputDate = LocalDate.parse(place.getLastVisitDate(), formatter);

        long daysBetween = ChronoUnit.DAYS.between(inputDate, currentDate);

        if (Math.abs(daysBetween) > NumberValue.RECENT_DAYS) {
            holder.recentVisitTag.setVisibility(View.GONE);
        }

        // 즐겨찾기
        if (!place.isStarred()) {
            holder.starButton.setVisibility(View.GONE);
        }


    }

    @Override
    public int getItemCount() {
        return placeList.size();
    }

    public static class PlaceViewHolder extends RecyclerView.ViewHolder {
        TextView nameText;
        TextView addressText;
        Button categoryTag;
        Button recentVisitTag;
        ImageButton starButton;

        public PlaceViewHolder(@NonNull View itemView, final OnPlaceClickListener onPlaceClickListener) {
            super(itemView);
            nameText = itemView.findViewById(R.id.nameTextView);
            addressText = itemView.findViewById(R.id.addressTextView);
            categoryTag = itemView.findViewById(R.id.categoryTag);
            recentVisitTag = itemView.findViewById(R.id.recentVisitTag);
            starButton = itemView.findViewById(R.id.starButton);

            // 아이템 클릭 리스너 설정
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (onPlaceClickListener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            onPlaceClickListener.onPlaceClick(position);
                        }
                    }
                }
            });
        }
    }
}
