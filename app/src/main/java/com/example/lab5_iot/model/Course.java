package com.example.lab5_iot.model;

import java.util.UUID;

public class Course {
    public String id;
    public String name;
    public Category category;
    public enum FreqType { HOURS, DAYS }
    public FreqType freqType;
    public int freqValue;
    public long nextStartMillis;
    public String suggestion;

    public Course() {}

    public static Course create(String name, Category category, FreqType t, int v, long next, String suggestion) {
        Course c = new Course();
        c.id = UUID.randomUUID().toString();
        c.name = name;
        c.category = category;
        c.freqType = t;
        c.freqValue = v;
        c.nextStartMillis = next;
        c.suggestion = suggestion;
        return c;
    }
}
