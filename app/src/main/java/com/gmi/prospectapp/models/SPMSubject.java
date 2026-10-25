package com.gmi.prospectapp.models;

import java.io.Serializable;

/**
 * SPMSubject Data Model
 * Represents a single SPM academic subject and its corresponding grade.
 * Encapsulates Malaysian SPM grading logic to evaluate distinctions, credits, and passes.
 */
public class SPMSubject implements Serializable {

    private String subjectName;
    private String grade;

    public SPMSubject(String subjectName, String grade) {
        this.subjectName = subjectName;
        this.grade = grade != null ? grade.trim().toUpperCase() : "";
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade != null ? grade.trim().toUpperCase() : "";
    }

    /**
     * Converts letter grade into numeric scale (Lower is better in SPM system):
     * A+ = 0, A = 1, A- = 2, B+ = 3, B = 4, C+ = 5, C = 6, D = 7, E = 8, G = 9
     * Returns -1 if invalid or not selected.
     */
    public int getGradeRank() {
        if (grade == null || grade.isEmpty() || grade.contains("SELECT")) {
            return -1;
        }
        switch (grade) {
            case "A+": return 0;
            case "A":  return 1;
            case "A-": return 2;
            case "B+": return 3;
            case "B":  return 4;
            case "C+": return 5;
            case "C":  return 6;
            case "D":  return 7;
            case "E":  return 8;
            case "G":  return 9;
            default:   return -1;
        }
    }

    /**
     * Checks if the grade is valid (not empty and part of standard SPM scale).
     */
    public boolean isValid() {
        return getGradeRank() != -1;
    }

    /**
     * Distinction (Cemerlang): A+, A, A-
     */
    public boolean isDistinction() {
        int rank = getGradeRank();
        return rank >= 0 && rank <= 2;
    }

    /**
     * Credit (Kepujian): Grade C or better (A+, A, A-, B+, B, C+, C)
     */
    public boolean isCredit() {
        int rank = getGradeRank();
        return rank >= 0 && rank <= 6;
    }

    /**
     * High Credit: Grade B or better (A+, A, A-, B+, B)
     */
    public boolean isHighCredit() {
        int rank = getGradeRank();
        return rank >= 0 && rank <= 4;
    }

    /**
     * Minimum Pass (Lulus): Grade E or better
     */
    public boolean isPass() {
        int rank = getGradeRank();
        return rank >= 0 && rank <= 8;
    }

    /**
     * Check if this subject is at least a specified grade threshold.
     * @param targetGrade String grade like "B+" or "C"
     */
    public boolean isAtLeast(String targetGrade) {
        SPMSubject target = new SPMSubject("", targetGrade);
        int targetRank = target.getGradeRank();
        int currentRank = this.getGradeRank();
        if (currentRank == -1 || targetRank == -1) return false;
        return currentRank <= targetRank; // Lower rank index means better grade
    }
}
