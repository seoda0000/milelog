package com.medistep.milelog.dao;

import android.content.Context;
import android.content.SharedPreferences;

public class Car {
    private static Car instance;

    private String type;
    private String number;
    private String legalEntity;
    private long totalMileage;

    private static final String PREFS_NAME = "DriverPrefs";
    private static final String KEY_TYPE = "car_type";
    private static final String KEY_NUMBER = "car_number";
    private static final String KEY_LEGAL_ENTITY = "car_legal_entity";
    private static final String KEY_TOTAL_MILEAGE = "car_total_mileage";

    private Context context;

    private Car(Context context) {
        this.context = context.getApplicationContext();
        loadFromSharedPreferences(context);
    }

    public static Car getInstance(Context context) {
        if (instance == null) {
            synchronized (Car.class) {
                if (instance == null) {
                    instance = new Car(context);
                }
            }
        }
        return instance;
    }

    private void loadFromSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.type = sharedPreferences.getString(KEY_TYPE, null);
        this.number = sharedPreferences.getString(KEY_NUMBER, null);
        this.legalEntity = sharedPreferences.getString(KEY_LEGAL_ENTITY, null);
        this.totalMileage = sharedPreferences.getLong(KEY_TOTAL_MILEAGE, 0);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
        saveToSharedPreferences(KEY_TYPE, type);
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
        saveToSharedPreferences(KEY_NUMBER, number);
    }

    public String getLegalEntity() {
        return legalEntity;
    }

    public void setLegalEntity(String legalEntity) {
        this.legalEntity = legalEntity;
        saveToSharedPreferences(KEY_LEGAL_ENTITY, legalEntity);
    }

    public long getTotalMileage() {
        return totalMileage;
    }

    public void setTotalMileage(long totalMileage) {
        this.totalMileage = totalMileage;
        saveToSharedPreferences(KEY_TOTAL_MILEAGE, totalMileage);
    }

    private void saveToSharedPreferences(String key, String value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);
        editor.apply();
    }

    private void saveToSharedPreferences(String key, long value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putLong(key, value);
        editor.apply();
    }
}
