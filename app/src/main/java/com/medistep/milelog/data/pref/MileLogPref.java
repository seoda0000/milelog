package com.medistep.milelog.data.pref;

import android.content.Context;
import android.content.SharedPreferences;

import com.medistep.milelog.model.MileLog;

public class MileLogPref {
    private static final String PREFS_NAME = "LogPrefs";
    private static final String KEY_MILE_START = "mile_start";
    private static final String KEY_MILE_END = "mile_end";
    private static final String KEY_PLACE_START = "place_start";
    private static final String KEY_PLACE_END = "place_end";
    private static final String KEY_DATE = "date";
    private static final String KEY_CATEGORY = "category";

    private SharedPreferences sharedPreferences;

    public MileLogPref(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    // Log 객체를 SharedPreferences에 저장하는 메서드
    public void saveLog(MileLog mileLog) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(KEY_MILE_START, mileLog.getMileStart());
        editor.putInt(KEY_MILE_END, mileLog.getMileEnd());
        editor.putInt(KEY_PLACE_START, mileLog.getPlaceStart());
        editor.putInt(KEY_PLACE_END, mileLog.getPlaceEnd());
        editor.putString(KEY_DATE, mileLog.getDate());
        editor.putString(KEY_CATEGORY, mileLog.getCategory());
        editor.apply();  // 변경사항을 저장
    }

    // SharedPreferences에서 Log 객체를 불러오는 메서드
    public MileLog loadLog() {
        int mileStart = sharedPreferences.getInt(KEY_MILE_START, 0);
        int mileEnd = sharedPreferences.getInt(KEY_MILE_END, 0);
        int placeStart = sharedPreferences.getInt(KEY_PLACE_START, 0);
        int placeEnd = sharedPreferences.getInt(KEY_PLACE_END, 0);
        String date = sharedPreferences.getString(KEY_DATE, null);
        String category = sharedPreferences.getString(KEY_CATEGORY, null);


        return new MileLog(-1, mileStart, mileEnd, placeStart, placeEnd, date, category);
    }

    // SharedPreferences에서 Log 데이터를 삭제하는 메서드
    public void clearLogData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();  // 모든 데이터 삭제
        editor.apply();
    }
}
