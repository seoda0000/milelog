package com.medistep.milelog.data.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "app_database.db";
    private static final int DATABASE_VERSION = 2; // 버전 업데이트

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
            "mile_start REAL NOT NULL," +  // REAL로 변경
            "mile_end REAL NOT NULL," +    // REAL로 변경
            "place_start INTEGER NOT NULL," +
            "place_end INTEGER NOT NULL," +
            "date TEXT NOT NULL," +
            "category TEXT," +
            "memo TEXT," +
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
        if (oldVersion < 2) {
            // 새 테이블 생성 및 데이터 마이그레이션
            db.execSQL("CREATE TABLE log_new (" +
                    "log_pk INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "mile_start REAL NOT NULL," +
                    "mile_end REAL NOT NULL," +
                    "place_start INTEGER NOT NULL," +
                    "place_end INTEGER NOT NULL," +
                    "date TEXT NOT NULL," +
                    "category TEXT," +
                    "memo TEXT," +
                    "FOREIGN KEY (place_start) REFERENCES place(place_pk)," +
                    "FOREIGN KEY (place_end) REFERENCES place(place_pk)" +
                    ");");

            // 기존 데이터 복사
            db.execSQL("INSERT INTO log_new (log_pk, mile_start, mile_end, place_start, place_end, date, category, memo) " +
                    "SELECT log_pk, mile_start, mile_end, place_start, place_end, date, category, memo FROM log;");

            // 기존 테이블 삭제 및 이름 변경
            db.execSQL("DROP TABLE log;");
            db.execSQL("ALTER TABLE log_new RENAME TO log;");
        }
    }
}
