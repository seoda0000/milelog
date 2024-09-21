package com.medistep.milelog.data.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "app_database.db";
    private static final int DATABASE_VERSION = 1;

    // 테이블 생성 쿼리
    private static final String CREATE_PLACE_TABLE = "CREATE TABLE place (" +
            "place_pk INTEGER PRIMARY KEY AUTOINCREMENT," +
            "name TEXT NOT NULL," +
            "address TEXT NOT NULL," +
            "is_starred INTEGER NOT NULL CHECK(is_starred IN (0, 1))," +
            "category TEXT," +
            "memo TEXT," +
            "last_visit_date TEXT" +
            ");";


    private static final String CREATE_LOG_TABLE = "CREATE TABLE log (" +
            "log_pk INTEGER PRIMARY KEY AUTOINCREMENT," +
            "mile_start INTEGER NOT NULL," +
            "mile_end INTEGER NOT NULL," +
            "place_start INTEGER NOT NULL," +
            "place_end INTEGER NOT NULL," +
            "date TEXT NOT NULL," +
            "category TEXT,"+
            "memo TEXT,"+
            "FOREIGN KEY (place_start) REFERENCES place(place_pk)," +
            "FOREIGN KEY (place_end) REFERENCES place(place_pk)" +
            ");";


    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("PRAGMA foreign_keys = ON;");  // 외래 키 지원 활성화
        db.execSQL(CREATE_PLACE_TABLE);
        db.execSQL(CREATE_LOG_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS log");
        db.execSQL("DROP TABLE IF EXISTS place");
        onCreate(db);
    }
}
