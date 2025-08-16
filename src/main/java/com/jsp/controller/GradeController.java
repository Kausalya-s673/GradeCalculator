package com.jsp.controller;

import com.jsp.Service.GradeService;
import com.jsp.model.MarksDTO;

public class GradeController {
    private GradeService service = new GradeService();

    public String[] processGrades(int math, int science, int english) {
        MarksDTO dto = new MarksDTO(math, science, english);
        String grade = service.getGrade(dto);
        String message = (grade.equals("F") && (math < 35 || science < 35 || english < 35))
            ? "Failed in one or more subjects."
            : "Passed all subjects.";
        return new String[] { grade, message };
    }
}
