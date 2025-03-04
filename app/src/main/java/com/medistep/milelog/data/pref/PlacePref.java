package com.medistep.milelog.data.pref;

import android.content.Context;
import android.content.SharedPreferences;

import com.medistep.milelog.model.Place;

public class PlacePref {
    private static final String PREFS_NAME = "PlacePrefs";
    private static final String KEY_PK = "place_pk";
    private static final String KEY_NAME = "place_name";
    private static final String KEY_ADDRESS = "place_address";
    private static final String KEY_STARRED = "place_starred";
    private static final String KEY_CATEGORY = "place_category";
    private static final String KEY_MEMO = "place_memo";
    private static final String KEY_LAST_VISIT = "place_last_visit";

    private final SharedPreferences sharedPreferences;

    public PlacePref(Context context) {
        this.sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public Place loadPlace() {
        int placePk = sharedPreferences.getInt(KEY_PK, -1);
        String name = sharedPreferences.getString(KEY_NAME, null);
        String address = sharedPreferences.getString(KEY_ADDRESS, null);
        boolean isStarred = sharedPreferences.getBoolean(KEY_STARRED, false);
        String category = sharedPreferences.getString(KEY_CATEGORY, null);
        String memo = sharedPreferences.getString(KEY_MEMO, null);
        String lastVisitDate = sharedPreferences.getString(KEY_LAST_VISIT, null);

        return new Place(placePk, name, address, isStarred, category, memo, lastVisitDate);
    }

    public void savePlace(Place place) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(KEY_PK, place.getPlacePk());
        editor.putString(KEY_NAME, place.getName());
        editor.putString(KEY_ADDRESS, place.getAddress());
        editor.putBoolean(KEY_STARRED, place.isStarred());
        editor.putString(KEY_CATEGORY, place.getCategory());
        editor.putString(KEY_MEMO, place.getMemo());
        editor.putString(KEY_LAST_VISIT, place.getLastVisitDate());
        editor.apply();
    }

    public void clearPlaceData() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}
