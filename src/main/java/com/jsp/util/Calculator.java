package com.jsp.util;

public class Calculator {
    public static double calculateAverage(int... marks) {
        int total = 0;
        for (int mark : marks) total += mark;
        return marks.length == 0 ? 0 : (double) total / marks.length;
    }

    public static String calculateGrade(double average) {
        if (average >= 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B";
        else if (average >= 60) return "C";
        else return "F";
    }
}
