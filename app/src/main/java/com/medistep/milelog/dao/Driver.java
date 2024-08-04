package com.medistep.milelog.dao;


import android.content.Context;
import android.content.SharedPreferences;

public class Driver {
    private static Driver instance;

    private String name;
    private String email;
    private String company;

    private static final String PREFS_NAME = "DriverPrefs";
    private static final String KEY_NAME = "driver_name";
    private static final String KEY_EMAIL = "driver_email";
    private static final String KEY_COMPANY = "driver_company";

    private Driver(Context context) {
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

    public void loadFromSharedPreferences(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.name = sharedPreferences.getString(KEY_NAME, null);
        this.email = sharedPreferences.getString(KEY_EMAIL, null);
        this.company = sharedPreferences.getString(KEY_COMPANY, null);
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getCompany() {
        return company;
    }

}
