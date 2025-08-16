package com.jsp.model;

public class MarksDTO {
    private int math;
    private int science;
    private int english;

    public MarksDTO(int math, int science, int english) {
        this.math = math;
        this.science = science;
        this.english = english;
    }

    public int getMath() { return math; }
    public int getScience() { return science; }
    public int getEnglish() { return english; }
}
