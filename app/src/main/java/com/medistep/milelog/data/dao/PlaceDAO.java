package com.medistep.milelog.data.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.medistep.milelog.data.db.DatabaseHelper;
import com.medistep.milelog.models.Place;

import java.util.ArrayList;
import java.util.List;

public class PlaceDAO {

    private SQLiteDatabase db;

    public PlaceDAO(Context context) {
        DatabaseHelper dbHelper = new DatabaseHelper(context);
        this.db = dbHelper.getWritableDatabase();
    }

    // 모든 Place 가져오기
    public List<Place> getAllPlaces() {
        Cursor cursor = db.query("place", null, null, null, null, null, null);

        List<Place> places = new ArrayList<>();
        if (cursor.moveToFirst()) {
            do {
                int pk = cursor.getInt(cursor.getColumnIndexOrThrow("place_pk"));
                String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                String address = cursor.getString(cursor.getColumnIndexOrThrow("address"));
                int isStarred = cursor.getInt(cursor.getColumnIndexOrThrow("is_starred"));
                String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                String memo = cursor.getString(cursor.getColumnIndexOrThrow("memo"));

                places.add(new Place(pk, name, address, isStarred == 1, category, memo));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return places;
    }

    // 특정 Place 가져오기
    public Place getPlace(int placePk) {
        Cursor cursor = db.query("place", null, "place_pk = ?", new String[]{String.valueOf(placePk)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            int pk = cursor.getInt(cursor.getColumnIndexOrThrow("place_pk"));
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            String address = cursor.getString(cursor.getColumnIndexOrThrow("address"));
            int isStarred = cursor.getInt(cursor.getColumnIndexOrThrow("is_starred"));
            String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
            String memo = cursor.getString(cursor.getColumnIndexOrThrow("memo"));
            cursor.close();
            return new Place(pk, name, address, isStarred == 1, category, memo);
        }
        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    // Place 삽입
    public void insertPlace(String name, String address, boolean isStarred, String category, String memo) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("address", address);
        values.put("is_starred", isStarred ? 1 : 0);
        values.put("category", category);
        values.put("memo", memo);

        db.insert("place", null, values);
    }

    // Place 업데이트
    public int updatePlace(int placePk, String name, String address, boolean isStarred, String category, String memo) {
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("address", address);
        values.put("is_starred", isStarred ? 1 : 0);
        values.put("category", category);
        values.put("memo", memo);

        return db.update("place", values, "place_pk = ?", new String[]{String.valueOf(placePk)});
    }

    // Place 삭제
    public int deletePlace(int placePk) {
        return db.delete("place", "place_pk = ?", new String[]{String.valueOf(placePk)});
    }
}
