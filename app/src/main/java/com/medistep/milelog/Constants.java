package com.medistep.milelog;

public class Constants {
    // SharedPreferences keys
    public static final String PREFS_NAME = "MilelogPrefs";
    public static final String DRIVER_KEY = "driver";

    // Intent keys
    public static final String EXTRA_USER_ID = "extra_user_id";
    public static final String EXTRA_USER_NAME = "extra_user_name";

    // API URLs
    public static final String BASE_URL = "https://api.example.com/";
    public static final String LOGIN_URL = BASE_URL + "login";
    public static final String REGISTER_URL = BASE_URL + "register";

    // Other constants
    public static final int REQUEST_CODE_LOGIN = 1001;
    public static final int REQUEST_CODE_REGISTER = 1002;
}