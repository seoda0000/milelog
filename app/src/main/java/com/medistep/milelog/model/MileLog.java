package com.medistep.milelog.model;

public class MileLog {
    private Integer logPk;
    private Integer mileStart;
    private Integer mileEnd;
    private Integer placeStart;
    private Integer placeEnd;
    private String date;
    private String category;

    // 생성자
    public MileLog() {
    }
    public MileLog(Integer logPk, Integer mileStart, Integer mileEnd, Integer placeStart, Integer placeEnd, String date, String category) {
        this.logPk = logPk;
        this.mileStart = mileStart;
        this.mileEnd = mileEnd;
        this.placeStart = placeStart;
        this.placeEnd = placeEnd;
        this.date = date;
        this.category = category;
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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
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
                ", category='" + category + '\'' +
                '}';
    }
}
