package com.medistep.milelog.data.pref;

import android.content.Context;
import android.content.SharedPreferences;

import com.medistep.milelog.models.Driver;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class DriverPref {

    private static final String PREFS_NAME = "DriverPrefs";
    private static final String KEY_NAME = "driver_name";
    private static final String KEY_EMAIL = "driver_email";
    private static final String KEY_COMPANY = "driver_company";
    private static final String KEY_JOIN_DATE = "driver_join_date";

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    private SharedPreferences sharedPreferences;

    public DriverPref(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public Driver loadDriver() {
        String name = sharedPreferences.getString(KEY_NAME, null);
        String email = sharedPreferences.getString(KEY_EMAIL, null);
        String company = sharedPreferences.getString(KEY_COMPANY, null);
        String joinDateString = sharedPreferences.getString(KEY_JOIN_DATE, null);

        LocalDate joinDate = null;
        if (joinDateString != null) {
            joinDate = LocalDate.parse(joinDateString, DATE_FORMATTER);
        }

        return new Driver(name, email, company, joinDate);
    }

    public void saveDriver(Driver driver) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_NAME, driver.getName());
        editor.putString(KEY_EMAIL, driver.getEmail());
        editor.putString(KEY_COMPANY, driver.getCompany());
        if (driver.getJoinDate() != null) {
            editor.putString(KEY_JOIN_DATE, driver.getJoinDate().format(DATE_FORMATTER));
        } else {
            editor.remove(KEY_JOIN_DATE);
        }
        editor.apply();
    }

    public void clearDriverData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}

