package com.jsp.Service;

import com.jsp.model.MarksDTO;
import com.jsp.util.Calculator;

public class GradeService {
    public String getGrade(MarksDTO dto) {
        if (dto.getMath() < 35 || dto.getScience() < 35 || dto.getEnglish() < 35) {
            return "F";
        }

        double avg = Calculator.calculateAverage(dto.getMath(), dto.getScience(), dto.getEnglish());
        return Calculator.calculateGrade(avg);
    }
}
