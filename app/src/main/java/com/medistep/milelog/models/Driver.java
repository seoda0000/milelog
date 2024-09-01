package com.medistep.milelog.models;


import java.time.LocalDate;

public class Driver {
    private String name;
    private String email;
    private String company;
    private LocalDate joinDate;

    public Driver(String name, String email, String company, LocalDate joinDate) {
        this.name = name;
        this.email = email;
        this.company = company;
        this.joinDate = joinDate;
    }

    // 게터 및 세터 메서드
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", company='" + company + '\'' +
                ", joinDate=" + joinDate +
                '}';
    }
}
