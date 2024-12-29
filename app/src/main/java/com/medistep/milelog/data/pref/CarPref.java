package com.medistep.milelog.data.pref;

import android.content.Context;
import android.content.SharedPreferences;

import com.medistep.milelog.model.Car;

public class CarPref {
    private static final String PREFS_NAME = "DriverPrefs";
    private static final String KEY_TYPE = "car_type";
    private static final String KEY_NUMBER = "car_number";
    private static final String KEY_LEGAL_ENTITY = "car_legal_entity";
    private static final String KEY_TOTAL_MILEAGE = "car_total_mileage";
    private static final String KEY_INITIAL_MILEAGE = "car_initial_mileage";

    private final SharedPreferences sharedPreferences;

    public CarPref(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public Car loadCar() {
        String type = sharedPreferences.getString(KEY_TYPE, null);
        String number = sharedPreferences.getString(KEY_NUMBER, null);
        String legalEntity = sharedPreferences.getString(KEY_LEGAL_ENTITY, null);
        Float totalMileage = sharedPreferences.getFloat(KEY_TOTAL_MILEAGE, 0);
        Float initialMileage = sharedPreferences.getFloat(KEY_INITIAL_MILEAGE, -1);

        return new Car(type, number, legalEntity, totalMileage, initialMileage);
    }

    public void saveCar(Car car) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_TYPE, car.getType());
        editor.putString(KEY_NUMBER, car.getNumber());
        editor.putString(KEY_LEGAL_ENTITY, car.getLegalEntity());
        editor.putFloat(KEY_TOTAL_MILEAGE, car.getTotalMileage());
        float initialMileage = sharedPreferences.getFloat(KEY_INITIAL_MILEAGE, -1);
        if (initialMileage == -1) {
            editor.putFloat(KEY_INITIAL_MILEAGE, car.getInitialMileage());
        }

        editor.apply();
    }

    public void clearCarData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}
