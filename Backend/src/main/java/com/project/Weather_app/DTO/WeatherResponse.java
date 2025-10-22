package com.cfs.Weather_app.DTO;

import java.util.ArrayList;
import java.util.List;

public class WeatherResponse {

    private String name;
    private String region;
    private String country;
    private String condition;
    private List<DateAndTemp> list = new ArrayList<>();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public List<DateAndTemp> getList() {
        return list;
    }

    public void setList(List<DateAndTemp> list) {
        this.list = list;
    }
}
