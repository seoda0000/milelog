package com.medistep.milelog.models;

public class Log {
    private int logPk;
    private int mileStart;
    private int mileEnd;
    private int placeStart;
    private int placeEnd;
    private String date;

    // 생성자
    public Log(int logPk, int mileStart, int mileEnd, int placeStart, int placeEnd, String date) {
        this.logPk = logPk;
        this.mileStart = mileStart;
        this.mileEnd = mileEnd;
        this.placeStart = placeStart;
        this.placeEnd = placeEnd;
        this.date = date;
    }

    // 게터 및 세터 메서드
    public int getLogPk() {
        return logPk;
    }

    public void setLogPk(int logPk) {
        this.logPk = logPk;
    }

    public int getMileStart() {
        return mileStart;
    }

    public void setMileStart(int mileStart) {
        this.mileStart = mileStart;
    }

    public int getMileEnd() {
        return mileEnd;
    }

    public void setMileEnd(int mileEnd) {
        this.mileEnd = mileEnd;
    }

    public int getPlaceStart() {
        return placeStart;
    }

    public void setPlaceStart(int placeStart) {
        this.placeStart = placeStart;
    }

    public int getPlaceEnd() {
        return placeEnd;
    }

    public void setPlaceEnd(int placeEnd) {
        this.placeEnd = placeEnd;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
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
                '}';
    }
}
