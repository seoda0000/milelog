package com.medistep.milelog.util;

public class HangulUtils {

    // 한글 유니코드 범위 상수
    private static final char BASE_CODE = 0xAC00; // '가'의 유니코드
    private static final char CHO_SUNG_CODE = 588; // 초성의 차이값
    private static final char[] CHO_SUNG = {'ㄱ', 'ㄲ', 'ㄴ', 'ㄷ', 'ㄸ', 'ㄹ', 'ㅁ', 'ㅂ', 'ㅃ', 'ㅅ', 'ㅆ', 'ㅇ', 'ㅈ', 'ㅉ', 'ㅊ', 'ㅋ', 'ㅌ', 'ㅍ', 'ㅎ'};

    // 입력 문자열의 초성 추출 함수
    public static String getChosung(String text) {
        StringBuilder chosung = new StringBuilder();
        for (char c : text.toCharArray()) {
            // 한글 초성 추출
            if (c >= BASE_CODE && c <= BASE_CODE + 11172) {
                int index = (c - BASE_CODE) / CHO_SUNG_CODE;
                chosung.append(CHO_SUNG[index]);
            } else {
                // 한글이 아니면 그대로 추가 (알파벳 포함)
                chosung.append(c);
            }
        }
        return chosung.toString();
    }
}

