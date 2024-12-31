package com.medistep.milelog.model;

public class Car {
    private String type;
    private String number;
    private String legalEntity;
    private Integer totalMileage;
    private Integer initialMileage;

    public Car(String type, String number, String legalEntity, Integer totalMileage, Integer initialMileage) {
        this.type = type;
        this.number = number;
        this.legalEntity = legalEntity;
        this.totalMileage = totalMileage;
        this.initialMileage = initialMileage;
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

    public Integer getTotalMileage() {
        return totalMileage;
    }

    public void setTotalMileage(Integer totalMileage) {
        this.totalMileage = totalMileage;
    }

    public Integer getInitialMileage() {
        return initialMileage;
    }

    public void setInitialMileage(Integer initialMileage) {
        this.initialMileage = initialMileage;
    }

    @Override
    public String toString() {
        return "Car{" +
                "type='" + type + '\'' +
                ", number='" + number + '\'' +
                ", legalEntity='" + legalEntity + '\'' +
                ", totalMileage=" + totalMileage +
                ", initialMileage=" + initialMileage +
                '}';
    }
}
