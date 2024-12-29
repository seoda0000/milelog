package com.medistep.milelog.data.pref;

import android.content.Context;
import android.content.SharedPreferences;

import com.medistep.milelog.data.dao.PlaceDAO;
import com.medistep.milelog.model.MileLog;
import com.medistep.milelog.model.Place;

public class MileLogPref {
    private static final String PREFS_NAME = "LogPrefs";
    private static final String KEY_MILE_START = "mile_start";
    private static final String KEY_MILE_END = "mile_end";
    private static final String KEY_PLACE_START = "place_start";
    private static final String KEY_PLACE_END = "place_end";
    private static final String KEY_DATE = "date";
    private static final String KEY_CATEGORY = "category";
    private static final String KEY_MEMO = "memo";

    private SharedPreferences sharedPreferences;
    private PlaceDAO placeDAO;

    public MileLogPref(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        placeDAO = new PlaceDAO(context);
    }

    // Log 객체를 SharedPreferences에 저장하는 메서드
    public void saveLog(MileLog mileLog) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putFloat(KEY_MILE_START, mileLog.getMileStart());
        editor.putFloat(KEY_MILE_END, mileLog.getMileEnd() != null ? mileLog.getMileEnd() : 0.0f);
        editor.putInt(KEY_PLACE_START, mileLog.getPlaceStart().getPlacePk());
        editor.putInt(KEY_PLACE_END, mileLog.getPlaceEnd().getPlacePk());
        editor.putString(KEY_DATE, mileLog.getDate());
        editor.putString(KEY_CATEGORY, mileLog.getCategory());
        editor.putString(KEY_MEMO, mileLog.getMemo());
        editor.apply();  // 변경사항을 저장
    }

    // SharedPreferences에서 Log 객체를 불러오는 메서드
    public MileLog loadLog() {
        Float mileStart = sharedPreferences.getFloat(KEY_MILE_START, 0);
        Float mileEnd = sharedPreferences.getFloat(KEY_MILE_END, 0);
        int placeStartPk = sharedPreferences.getInt(KEY_PLACE_START, 0);
        int placeEndPk = sharedPreferences.getInt(KEY_PLACE_END, 0);
        String date = sharedPreferences.getString(KEY_DATE, null);
        String category = sharedPreferences.getString(KEY_CATEGORY, null);
        String memo = sharedPreferences.getString(KEY_MEMO, null);

        Place placeStart = placeDAO.getPlace(placeStartPk);
        Place placeEnd = placeDAO.getPlace(placeEndPk);


        return new MileLog(-1, mileStart, mileEnd, placeStart, placeEnd, date, category, memo);
    }

    // SharedPreferences에서 Log 데이터를 삭제하는 메서드
    public void clearLogData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();  // 모든 데이터 삭제
        editor.apply();
    }
}
