package com.medistep.milelog.util;

public class IntentTag {
    public static final String PLACE_LIST = "PLACE_LIST";
    public static final String RECORD_PLACE = "RECORD_PLACE";
    public static final String RECORD_PLACE_TYPE = "RECORD_PLACE_TYPE";

    // private 생성자로 객체 생성을 방지
    private IntentTag() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
