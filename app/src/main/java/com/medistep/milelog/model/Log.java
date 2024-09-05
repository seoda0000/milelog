package com.medistep.milelog.model;

public class Log {
    private Integer logPk;
    private Integer mileStart;
    private Integer mileEnd;
    private Integer placeStart;
    private Integer placeEnd;
    private String date;
    private String memo;  // memo 필드 추가

    // 생성자
    public Log(Integer logPk, Integer mileStart, Integer mileEnd, Integer placeStart, Integer placeEnd, String date, String memo) {
        this.logPk = logPk;
        this.mileStart = mileStart;
        this.mileEnd = mileEnd;
        this.placeStart = placeStart;
        this.placeEnd = placeEnd;
        this.date = date;
        this.memo = memo;  // memo 필드 초기화
    }

    // 게터 및 세터 메서드
    public Integer getLogPk() {
        return logPk;
    }

    public void setLogPk(Integer logPk) {
        this.logPk = logPk;
    }

    public Integer getMileStart() {
        return mileStart;
    }

    public void setMileStart(Integer mileStart) {
        this.mileStart = mileStart;
    }

    public Integer getMileEnd() {
        return mileEnd;
    }

    public void setMileEnd(Integer mileEnd) {
        this.mileEnd = mileEnd;
    }

    public Integer getPlaceStart() {
        return placeStart;
    }

    public void setPlaceStart(Integer placeStart) {
        this.placeStart = placeStart;
    }

    public Integer getPlaceEnd() {
        return placeEnd;
    }

    public void setPlaceEnd(Integer placeEnd) {
        this.placeEnd = placeEnd;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    @Override
    public String toString() {
        return "Log{" +
                "logPk=" + logPk +
                ", mileStart=" + mileStart +
                ", mileEnd=" + mileEnd +
                ", placeStart=" + placeStart +
                ", placeEnd=" + placeEnd +
                ", date='" + date + '\'' +
                ", memo='" + memo + '\'' +  // memo 출력 추가
                '}';
    }
}
