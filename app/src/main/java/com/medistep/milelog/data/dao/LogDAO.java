package com.medistep.milelog.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.medistep.milelog.data.db.DatabaseHelper;
import com.medistep.milelog.models.Log;

import java.util.ArrayList;
import java.util.List;

public class LogDAO {

    private SQLiteDatabase db;

    public LogDAO(Context context) {
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        this.db = dbHelper.getWritableDatabase();
    }

    // 로그 추가
    public long insertLog(Log log) {
        ContentValues values = new ContentValues();
        values.put("mile_start", log.getMileStart());
        values.put("mile_end", log.getMileEnd());
        values.put("place_start", log.getPlaceStart());
        values.put("place_end", log.getPlaceEnd());
        values.put("date", log.getDate());

        return db.insert("log", null, values);
    }

    // 모든 로그 가져오기
    public List<Log> getAllLogs() {
        List<Log> logs = new ArrayList<>();
        Cursor cursor = db.query("log", null, null, null, null, null, "date DESC");

        if (cursor.moveToFirst()) {
            do {
                int logPk = cursor.getInt(cursor.getColumnIndexOrThrow("log_pk"));
                int mileStart = cursor.getInt(cursor.getColumnIndexOrThrow("mile_start"));
                int mileEnd = cursor.getInt(cursor.getColumnIndexOrThrow("mile_end"));
                int placeStart = cursor.getInt(cursor.getColumnIndexOrThrow("place_start"));
                int placeEnd = cursor.getInt(cursor.getColumnIndexOrThrow("place_end"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));

                logs.add(new Log(logPk, mileStart, mileEnd, placeStart, placeEnd, date));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return logs;
    }

    // 특정 로그 가져오기
    public Log getLog(int logPk) {
        Cursor cursor = db.query("log", null, "log_pk = ?", new String[]{String.valueOf(logPk)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int mileStart = cursor.getInt(cursor.getColumnIndexOrThrow("mile_start"));
            int mileEnd = cursor.getInt(cursor.getColumnIndexOrThrow("mile_end"));
            int placeStart = cursor.getInt(cursor.getColumnIndexOrThrow("place_start"));
            int placeEnd = cursor.getInt(cursor.getColumnIndexOrThrow("place_end"));
            String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));

            cursor.close();
            return new Log(logPk, mileStart, mileEnd, placeStart, placeEnd, date);
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    // 로그 업데이트
    public int updateLog(Log log) {
        ContentValues values = new ContentValues();
        values.put("mile_start", log.getMileStart());
        values.put("mile_end", log.getMileEnd());
        values.put("place_start", log.getPlaceStart());
        values.put("place_end", log.getPlaceEnd());
        values.put("date", log.getDate());

        return db.update("log", values, "log_pk = ?", new String[]{String.valueOf(log.getLogPk())});
    }

    // 로그 삭제
    public int deleteLog(int logPk) {
        return db.delete("log", "log_pk = ?", new String[]{String.valueOf(logPk)});
    }
}
