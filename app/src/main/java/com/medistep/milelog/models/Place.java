package com.medistep.milelog.models;

public class Place {
    private Integer placePk;
    private String name;
    private String address;
    private boolean isStarred;
    private String category;  // 추가된 필드
    private String memo;      // 추가된 필드

    // 생성자
    public Place(Integer placePk, String name, String address, boolean isStarred, String category, String memo) {
        this.placePk = placePk;
        this.name = name;
        this.address = address;
        this.isStarred = isStarred;
        this.category = category;
        this.memo = memo;
    }

    // 게터 및 세터 메서드
    public Integer getPlacePk() {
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

    @Override
    public String toString() {
        return "Place{" +
                "placePk=" + placePk +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", isStarred=" + isStarred +
                ", category='" + category + '\'' +
                ", memo='" + memo + '\'' +
                '}';
    }
}
