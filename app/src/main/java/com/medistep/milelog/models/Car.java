package com.medistep.milelog.models;

public class Car {
    private String type;
    private String number;
    private String legalEntity;
    private long totalMileage;

    public Car(String type, String number, String legalEntity, long totalMileage) {
        this.type = type;
        this.number = number;
        this.legalEntity = legalEntity;
        this.totalMileage = totalMileage;
    }

    // 게터 및 세터 메서드
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getLegalEntity() {
        return legalEntity;
    }

    public void setLegalEntity(String legalEntity) {
        this.legalEntity = legalEntity;
    }

    public long getTotalMileage() {
        return totalMileage;
    }

    public void setTotalMileage(long totalMileage) {
        this.totalMileage = totalMileage;
    }

    @Override
    public String toString() {
        return "Car{" +
                "type='" + type + '\'' +
                ", number='" + number + '\'' +
                ", legalEntity='" + legalEntity + '\'' +
                ", totalMileage=" + totalMileage +
                '}';
    }
}
