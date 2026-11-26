package com.example.jobtracker.dto;

public class JobApplicationResponse {

    private int id;
    private String company;
    private String position;
    private Integer userId;

    public JobApplicationResponse(int id, String company, String position, Integer userId) {
        this.id = id;
        this.company = company;
        this.position = position;
        this.userId = userId;
    }

    public JobApplicationResponse() {

    }

    public int getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public Integer getUserId() {
        return userId;
    }
}
