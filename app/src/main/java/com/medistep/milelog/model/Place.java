package com.medistep.milelog.model;

import android.os.Parcel;

import androidx.annotation.NonNull;

import java.io.Serializable;


public class Place implements Serializable {
    private int placePk;
    private String name;
    private String address;
    private boolean isStarred;
    private String category;
    private String memo;
    private String lastVisitDate; // 최근 방문 날짜 필드 추가

    // 생성자
    public Place(int placePk, String name, String address, boolean isStarred, String category, String memo, String lastVisitDate) {
        this.placePk = placePk;
        this.name = name;
        this.address = address;
        this.isStarred = isStarred;
        this.category = category;
        this.memo = memo;
        this.lastVisitDate = lastVisitDate;  // 필드 추가
    }


    // 게터 및 세터 메서드
    public int getPlacePk() {
        return placePk;
    }

    public void setPlacePk(int placePk) {
        this.placePk = placePk;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isStarred() {
        return isStarred;
    }

    public void setStarred(boolean starred) {
        isStarred = starred;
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

    public String getLastVisitDate() {
        return lastVisitDate;
    }

    public void setLastVisitDate(String lastVisitDate) {
        this.lastVisitDate = lastVisitDate;
    }

    @Override
    public String toString() {
        return "Place{" +
                "placePk=" + placePk +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", isStarred=" + isStarred +
                ", category='" + category + '\'' +
                ", memo='" + memo + '\'' +
                ", lastVisitDate='" + lastVisitDate + '\'' +
                '}';
    }
}
