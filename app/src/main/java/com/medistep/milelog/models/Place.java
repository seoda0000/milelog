package com.medistep.milelog.models;

public class Place {
    private int placePk;
    private String name;
    private String address;
    private boolean isStarred;

    // 생성자
    public Place(int placePk, String name, String address, boolean isStarred) {
        this.placePk = placePk;
        this.name = name;
        this.address = address;
        this.isStarred = isStarred;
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

    @Override
    public String toString() {
        return "Place{" +
                "placePk=" + placePk +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", isStarred=" + isStarred +
                '}';
    }
}
