package com.gmi.prospectapp.utils;

import com.gmi.prospectapp.R;
import com.gmi.prospectapp.models.Course;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * CourseRepository
 * Provides static mock and curated dataset of GMI academic programmes for Module A.
 * Details the three mandatory courses: Diploma, GAPP, and GLPP.
 */
public class CourseRepository {

    public static List<Course> getCourses() {
        List<Course> courses = new ArrayList<>();

        // 1. Diploma in Engineering Technology & IT
        courses.add(new Course(
                "DIPLOMA",
                "Diploma in Engineering Technology & IT",
                "DIPLOMA",
                "German Dual Vocational TVET System",
                "3 Years (6 Semesters)",
                "A flagship 3-year technical diploma program modelled after the renowned German Dual Vocational Training system. Blends 70% hands-on laboratory workshops with strong engineering theory. Covers specialized disciplines such as Mechatronics, Process Instrumentation, Electronics, Software Engineering, and Cyber Security.",
                "Minimum 3 to 5 Credits (Grade C) in SPM including Mathematics and at least one Science or Technical subject (Physics, Chemistry, Additional Math, or Engineering Drawing), with a Pass in Bahasa Melayu, English, and Sejarah.",
                "Mechatronics Technologist, Industrial Automation Engineer, Robotics Specialist, Systems Integration Engineer, Software Developer, Cyber Security Analyst.",
                Arrays.asList(
                        "70% Practical Hands-on Workshop Training",
                        "Accredited by MQA and Board of Engineers Malaysia (BEM)",
                        "6-Month Industrial Internship with leading German & MNC firms",
                        "State-of-the-art Industry 4.0 & Siemens/Festool training facilities"
                ),
                "TVET DUAL SYSTEM",
                R.color.primary_blue
        ));

        // 2. GAPP (German A-Level Preparatory Program)
        courses.add(new Course(
                "GAPP",
                "German A-Level Preparatory Program",
                "GAPP",
                "Fast-track Pre-University Pathway to Germany",
                "21 - 24 Months",
                "GMI's premier flagship pre-university program designed for high-achieving SPM school-leavers seeking undergraduate engineering and technology degrees at renowned German Universities of Applied Sciences (Fachhochschulen / TU9 universities). Combines Cambridge International A-Levels with intensive German language training (Goethe-Zertifikat B1/B2) and German cultural immersion.",
                "Minimum 5 to 7 As/A- in SPM including Grade A in Mathematics, min A- in Additional Mathematics and Physics, min B+ in English, and Credit in Bahasa Melayu.",
                "Direct bachelor degree admission into tuition-free German State Universities. Future careers as Automotive Engineers, Aerospace Specialists, Research Scientists, and Advanced Robotics Designers.",
                Arrays.asList(
                        "Cambridge International A-Levels (Maths, Physics, Chemistry)",
                        "German Language Training to Goethe-Zertifikat B1/B2 standard",
                        "Pathway to tuition-free world-class German universities",
                        "Comprehensive visa, placement, and intercultural coaching"
                ),
                "PREMIER PRE-U",
                R.color.german_gold
        ));

        // 3. GLPP (German Language Preparatory Program)
        courses.add(new Course(
                "GLPP",
                "German Language Preparatory Program",
                "GLPP",
                "Intensive German Language & Foundation",
                "12 - 18 Months",
                "An accelerated preparatory pathway focusing on deep German language immersion from CEFR A1 up to academic university entry level (B2 / TestDaF). Complemented by engineering mathematics and science foundation modules, this program directly prepares students for the German Studienkolleg entrance examination and university admissions.",
                "Minimum 5 Credits (Grade C or better, with Grade B recommended) in SPM including English, Mathematics, and Physics/Science, with a Pass in Bahasa Melayu and Sejarah.",
                "Direct qualification for German university entrance exams (Feststellungsprüfung / Studienkolleg) leading to bachelor's degrees across Germany.",
                Arrays.asList(
                        "Intensive German Language Immersion (A1 to B2 CEFR)",
                        "Foundation Science, Engineering Drawing & Applied Mathematics",
                        "German Intercultural Communication & Living Skills",
                        "Official Goethe-Institut examination center on campus"
                ),
                "INTENSIVE LANGUAGE",
                R.color.german_red
        ));

        return courses;
    }
}
