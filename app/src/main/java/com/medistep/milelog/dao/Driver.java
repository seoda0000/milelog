package com.medistep.milelog.dao;

import android.content.Context;
import android.content.SharedPreferences;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Driver {
    private static Driver instance;

    private String name;
    private String email;
    private String company;
    private LocalDate joinDate;

    private static final String PREFS_NAME = "DriverPrefs";
    private static final String KEY_NAME = "driver_name";
    private static final String KEY_EMAIL = "driver_email";
    private static final String KEY_COMPANY = "driver_company";
    private static final String KEY_JOIN_DATE = "driver_join_date";

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    private Context context;

    private Driver(Context context) {
        this.context = context.getApplicationContext();
        loadFromSharedPreferences(context);
    }

    public static Driver getInstance(Context context) {
        if (instance == null) {
            synchronized (Driver.class) {
                if (instance == null) {
                    instance = new Driver(context);
                }
            }
        }
        return instance;
    }

    private void loadFromSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.name = sharedPreferences.getString(KEY_NAME, null);
        this.email = sharedPreferences.getString(KEY_EMAIL, null);
        this.company = sharedPreferences.getString(KEY_COMPANY, null);
        String joinDateString = sharedPreferences.getString(KEY_JOIN_DATE, null);
        if (joinDateString != null) {
            this.joinDate = LocalDate.parse(joinDateString, DATE_FORMATTER);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        saveToSharedPreferences(KEY_NAME, name);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        saveToSharedPreferences(KEY_EMAIL, email);
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
        saveToSharedPreferences(KEY_COMPANY, company);
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
        String joinDateString = joinDate.format(DATE_FORMATTER);
        saveToSharedPreferences(KEY_JOIN_DATE, joinDateString);
    }

    private void saveToSharedPreferences(String key, String value) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);
        editor.apply();
    }
}
