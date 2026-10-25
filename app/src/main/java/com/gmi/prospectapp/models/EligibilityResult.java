package com.gmi.prospectapp.models;

import java.io.Serializable;

/**
 * EligibilityResult Data Model
 * Encapsulates the complete outcome of the SPM grade evaluation process.
 * Stores program-specific qualification flags, rationale, subject counts,
 * and personalized academic advisory recommendations.
 */
public class EligibilityResult implements Serializable {

    private String recommendedCourseTitle;
    private String matchBadge;
    private int matchBadgeColorRes;
    private String statusHeading;
    private String statusExplanation;
    
    // Per-course qualification statuses
    private boolean eligibleGAPP;
    private boolean eligibleGLPP;
    private boolean eligibleDiploma;
    
    // Rationale breakdown for each course
    private String gappReason;
    private String glppReason;
    private String diplomaReason;
    
    // Aggregated grade statistics
    private int totalCredits;
    private int totalDistinctions;
    private String generalAdvice;

    public EligibilityResult() {
    }

    public String getRecommendedCourseTitle() {
        return recommendedCourseTitle;
    }

    public void setRecommendedCourseTitle(String recommendedCourseTitle) {
        this.recommendedCourseTitle = recommendedCourseTitle;
    }

    public String getMatchBadge() {
        return matchBadge;
    }

    public void setMatchBadge(String matchBadge) {
        this.matchBadge = matchBadge;
    }

    public int getMatchBadgeColorRes() {
        return matchBadgeColorRes;
    }

    public void setMatchBadgeColorRes(int matchBadgeColorRes) {
        this.matchBadgeColorRes = matchBadgeColorRes;
    }

    public String getStatusHeading() {
        return statusHeading;
    }

    public void setStatusHeading(String statusHeading) {
        this.statusHeading = statusHeading;
    }

    public String getStatusExplanation() {
        return statusExplanation;
    }

    public void setStatusExplanation(String statusExplanation) {
        this.statusExplanation = statusExplanation;
    }

    public boolean isEligibleGAPP() {
        return eligibleGAPP;
    }

    public void setEligibleGAPP(boolean eligibleGAPP) {
        this.eligibleGAPP = eligibleGAPP;
    }

    public boolean isEligibleGLPP() {
        return eligibleGLPP;
    }

    public void setEligibleGLPP(boolean eligibleGLPP) {
        this.eligibleGLPP = eligibleGLPP;
    }

    public boolean isEligibleDiploma() {
        return eligibleDiploma;
    }

    public void setEligibleDiploma(boolean eligibleDiploma) {
        this.eligibleDiploma = eligibleDiploma;
    }

    public String getGappReason() {
        return gappReason;
    }

    public void setGappReason(String gappReason) {
        this.gappReason = gappReason;
    }

    public String getGlppReason() {
        return glppReason;
    }

    public void setGlppReason(String glppReason) {
        this.glppReason = glppReason;
    }

    public String getDiplomaReason() {
        return diplomaReason;
    }

    public void setDiplomaReason(String diplomaReason) {
        this.diplomaReason = diplomaReason;
    }

    public int getTotalCredits() {
        return totalCredits;
    }

    public void setTotalCredits(int totalCredits) {
        this.totalCredits = totalCredits;
    }

    public int getTotalDistinctions() {
        return totalDistinctions;
    }

    public void setTotalDistinctions(int totalDistinctions) {
        this.totalDistinctions = totalDistinctions;
    }

    public String getGeneralAdvice() {
        return generalAdvice;
    }

    public void setGeneralAdvice(String generalAdvice) {
        this.generalAdvice = generalAdvice;
    }

    public boolean hasAnyQualification() {
        return eligibleGAPP || eligibleGLPP || eligibleDiploma;
    }
}
