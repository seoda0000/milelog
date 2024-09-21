package com.medistep.milelog.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.medistep.milelog.data.db.DatabaseHelper;
import com.medistep.milelog.model.MileLog;
import com.medistep.milelog.model.Place;

import java.util.ArrayList;
import java.util.List;

public class MileLogDAO {

    private SQLiteDatabase db;
    private PlaceDAO placeDAO;  // PlaceDAO 추가

    // 생성자: 데이터베이스와 PlaceDAO를 초기화합니다.
    public MileLogDAO(Context context) {
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        this.db = dbHelper.getWritableDatabase();
        this.placeDAO = new PlaceDAO(context);  // PlaceDAO 초기화
    }

    // 로그 삽입
    public long insertLog(MileLog mileLog) {
        ContentValues values = new ContentValues();
        values.put("mile_start", mileLog.getMileStart());
        values.put("mile_end", mileLog.getMileEnd());
        values.put("place_start", mileLog.getPlaceStart().getPlacePk());  // Place의 PK 사용
        values.put("place_end", mileLog.getPlaceEnd().getPlacePk());      // Place의 PK 사용
        values.put("date", mileLog.getDate());
        values.put("category", mileLog.getCategory());
        values.put("memo", mileLog.getMemo());

        return db.insert("log", null, values);  // 로그 삽입
    }

    // 모든 로그 가져오기
    public List<MileLog> getAllLogs() {
        List<MileLog> mileLogs = new ArrayList<>();
        Cursor cursor = db.query("log", null, null, null, null, null, "date DESC");

        if (cursor.moveToFirst()) {
            do {
                Integer logPk = cursor.getInt(cursor.getColumnIndexOrThrow("log_pk"));
                Integer mileStart = cursor.getInt(cursor.getColumnIndexOrThrow("mile_start"));
                Integer mileEnd = cursor.getInt(cursor.getColumnIndexOrThrow("mile_end"));
                Integer placeStartPk = cursor.getInt(cursor.getColumnIndexOrThrow("place_start"));
                Integer placeEndPk = cursor.getInt(cursor.getColumnIndexOrThrow("place_end"));
                String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String memo = cursor.getString(cursor.getColumnIndexOrThrow("memo"));

                // placeStart와 placeEnd는 PlaceDAO를 통해 가져옵니다.
                Place placeStart = placeDAO.getPlace(placeStartPk);
                Place placeEnd = placeDAO.getPlace(placeEndPk);

                mileLogs.add(new MileLog(logPk, mileStart, mileEnd, placeStart, placeEnd, date, category, memo));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return mileLogs;
    }

    // 특정 로그 가져오기
    public MileLog getLog(Integer logPk) {
        Cursor cursor = db.query("log", null, "log_pk = ?", new String[]{String.valueOf(logPk)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Integer mileStart = cursor.getInt(cursor.getColumnIndexOrThrow("mile_start"));
            Integer mileEnd = cursor.getInt(cursor.getColumnIndexOrThrow("mile_end"));
            Integer placeStartPk = cursor.getInt(cursor.getColumnIndexOrThrow("place_start"));
            Integer placeEndPk = cursor.getInt(cursor.getColumnIndexOrThrow("place_end"));
            String date = cursor.getString(cursor.getColumnIndexOrThrow("date"));
            String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
            String memo = cursor.getString(cursor.getColumnIndexOrThrow("memo"));

            // PlaceDAO를 사용하여 Place 객체를 가져옵니다.
            Place placeStart = placeDAO.getPlace(placeStartPk);
            Place placeEnd = placeDAO.getPlace(placeEndPk);

            cursor.close();
            return new MileLog(logPk, mileStart, mileEnd, placeStart, placeEnd, date, category, memo);
        }

        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    // 로그 업데이트
    public int updateLog(MileLog mileLog) {
        ContentValues values = new ContentValues();
        values.put("mile_start", mileLog.getMileStart());
        values.put("mile_end", mileLog.getMileEnd());
        values.put("place_start", mileLog.getPlaceStart().getPlacePk());  // Place의 PK 사용
        values.put("place_end", mileLog.getPlaceEnd().getPlacePk());      // Place의 PK 사용
        values.put("date", mileLog.getDate());
        values.put("category", mileLog.getCategory());
        values.put("memo", mileLog.getMemo());

        return db.update("log", values, "log_pk = ?", new String[]{String.valueOf(mileLog.getLogPk())});
    }

    // 로그 삭제
    public int deleteLog(Integer logPk) {
        return db.delete("log", "log_pk = ?", new String[]{String.valueOf(logPk)});
    }
}
