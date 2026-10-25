package com.gmi.prospectapp.models;

import java.io.Serializable;
import java.util.List;

/**
 * Course Data Model
 * Represents an academic programme offered at German-Malaysian Institute (GMI).
 * Holds comprehensive metadata including duration, entry requirements,
 * career outcomes, and UI visual indicators.
 */
public class Course implements Serializable {

    private String id;
    private String title;
    private String acronym;
    private String subtitle;
    private String duration;
    private String overview;
    private String entryRequirements;
    private String careerProspects;
    private List<String> keyHighlights;
    private String badgeText;
    private int badgeColorRes;

    public Course(String id, String title, String acronym, String subtitle, String duration,
                  String overview, String entryRequirements, String careerProspects,
                  List<String> keyHighlights, String badgeText, int badgeColorRes) {
        this.id = id;
        this.title = title;
        this.acronym = acronym;
        this.subtitle = subtitle;
        this.duration = duration;
        this.overview = overview;
        this.entryRequirements = entryRequirements;
        this.careerProspects = careerProspects;
        this.keyHighlights = keyHighlights;
        this.badgeText = badgeText;
        this.badgeColorRes = badgeColorRes;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAcronym() {
        return acronym;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getDuration() {
        return duration;
    }

    public String getOverview() {
        return overview;
    }

    public String getEntryRequirements() {
        return entryRequirements;
    }

    public String getCareerProspects() {
        return careerProspects;
    }

    public List<String> getKeyHighlights() {
        return keyHighlights;
    }

    public String getBadgeText() {
        return badgeText;
    }

    public int getBadgeColorRes() {
        return badgeColorRes;
    }
}
