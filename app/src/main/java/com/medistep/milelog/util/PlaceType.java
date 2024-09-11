package com.medistep.milelog.util;

public class PlaceType {
    public static final String START = "placeStart";
    public static final String END = "placeEnd";

    // private 생성자로 객체 생성을 방지
    private PlaceType() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
