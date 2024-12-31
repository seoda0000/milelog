package com.medistep.milelog.model;

public class MileLog {
    private Integer logPk;
    private Integer mileStart;
    private Integer mileEnd;
    private Place placeStart;
    private Place placeEnd;
    private String date;
    private String category;
    private String memo;

    // 생성자
    public MileLog() {
    }

    public MileLog(Integer logPk, Integer mileStart, Integer mileEnd, Place placeStart, Place placeEnd, String date, String category, String memo) {
        this.logPk = logPk;
        this.mileStart = mileStart;
        this.mileEnd = mileEnd;
        this.placeStart = placeStart;
        this.placeEnd = placeEnd;
        this.date = date;
        this.category = category;
        this.memo = memo;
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

    public Place getPlaceStart() {
        return placeStart;
    }

    public void setPlaceStart(Place placeStart) {
        this.placeStart = placeStart;
    }

    public Place getPlaceEnd() {
        return placeEnd;
    }

    public void setPlaceEnd(Place placeEnd) {
        this.placeEnd = placeEnd;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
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
                ", placeStart=" + placeStart.getName() +
                ", placeEnd=" + placeEnd.getName() +
                ", date='" + date + '\'' +
                ", category='" + category + '\'' +
                ", memo='" + memo + '\'' +
                '}';
    }
}
