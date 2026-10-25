package com.gmi.prospectapp.utils;

import com.gmi.prospectapp.R;
import com.gmi.prospectapp.models.EligibilityResult;
import com.gmi.prospectapp.models.SPMSubject;

import java.util.ArrayList;
import java.util.List;

/**
 * EligibilityEvaluator Logic Utility
 * Encapsulates the algorithmic evaluation of Malaysian SPM grades against
 * German-Malaysian Institute (GMI) program criteria for:
 * 1. GAPP (German A-Level Preparatory Program)
 * 2. GLPP (German Language Preparatory Program)
 * 3. Diploma in Engineering Technology & IT
 *
 * Flowchart / Algorithm Representation:
 * -------------------------------------------------------------
 * START
 *  INPUT: Grades for BM, English, Math, Add Math, Physics, History, Elective
 *  VALIDATE: Check for missing/unselected subjects -> IF invalid THEN throw/return error
 *  CHECK: BM >= Pass (E) AND History >= Pass (E)
 *    IF NO -> RESULT: Ineligible (SPM Certificate Requirement Not Met) -> END
 *  COUNT: Total Credits (C or better) and Total Distinctions (A-, A, A+)
 *  EVALUATE GAPP:
 *    IF Math in {A+, A} AND AddMath in {A+, A, A-} AND Physics in {A+, A, A-}
 *       AND English in {A+, A, A-, B+} AND BM in {A+, A, A-, B+, B, C+, C}
 *       AND Total Distinctions >= 5
 *    THEN Eligible for GAPP = TRUE
 *  EVALUATE GLPP:
 *    IF English in {A+, A, A-, B+, B} AND Math in {A+, A, A-, B+, B, C+}
 *       AND Physics in {A+, A, A-, B+, B, C+} AND Total Credits >= 5
 *    THEN Eligible for GLPP = TRUE
 *  EVALUATE DIPLOMA:
 *    IF Math in {A+, A, A-, B+, B, C+, C}
 *       AND (Physics is Credit OR AddMath is Credit OR Elective is Credit)
 *       AND Total Credits >= 3
 *    THEN Eligible for DIPLOMA = TRUE
 *  MATCH BEST SUITABLE COURSE:
 *    IF GAPP THEN Match = GAPP (Highest Prestige Pre-U)
 *    ELSE IF GLPP THEN Match = GLPP
 *    ELSE IF DIPLOMA THEN Match = Diploma Programmes
 *    ELSE Match = Foundation / TVET Certificate
 * END
 * -------------------------------------------------------------
 */
public class EligibilityEvaluator {

    /**
     * Evaluates a collection of subject grades against all GMI course criteria.
     *
     * @param bm        Bahasa Melayu
     * @param english   English / Bahasa Inggeris
     * @param math      Mathematics / Modern Math
     * @param addMath   Additional Mathematics
     * @param physics   Physics / Science
     * @param history   History / Sejarah (mandatory for SPM certificate)
     * @param elective  Elective / Additional subject
     * @return EligibilityResult containing matching recommendation and course breakdown
     */
    public static EligibilityResult evaluate(
            SPMSubject bm,
            SPMSubject english,
            SPMSubject math,
            SPMSubject addMath,
            SPMSubject physics,
            SPMSubject history,
            SPMSubject elective) {

        EligibilityResult result = new EligibilityResult();

        // 1. Compile subject list for aggregate calculations
        List<SPMSubject> allSubjects = new ArrayList<>();
        allSubjects.add(bm);
        allSubjects.add(english);
        allSubjects.add(math);
        allSubjects.add(addMath);
        allSubjects.add(physics);
        allSubjects.add(history);
        if (elective != null && elective.isValid()) {
            allSubjects.add(elective);
        }

        // 2. Count Credits and Distinctions
        int credits = 0;
        int distinctions = 0;
        for (SPMSubject s : allSubjects) {
            if (s.isCredit()) credits++;
            if (s.isDistinction()) distinctions++;
        }
        result.setTotalCredits(credits);
        result.setTotalDistinctions(distinctions);

        // 3. Mandatory SPM Requirement Check (Must pass BM & History to obtain certificate)
        boolean passedBM = bm.isPass();
        boolean passedHistory = history.isPass();

        if (!passedBM || !passedHistory) {
            result.setEligibleGAPP(false);
            result.setEligibleGLPP(false);
            result.setEligibleDiploma(false);
            result.setMatchBadge("INELIGIBLE (SPM CRITERIA)");
            result.setMatchBadgeColorRes(R.color.status_ineligible_border);
            result.setStatusHeading("SPM Minimum Passing Requirement Not Met");
            result.setStatusExplanation(
                    "According to Malaysian Ministry of Education regulations, candidates must pass both " +
                    "Bahasa Melayu (Grade E or better) and Sejarah (Grade E or better) to be awarded an SPM certificate."
            );
            result.setGappReason("Failed SPM base passing criteria (BM/Sejarah).");
            result.setGlppReason("Failed SPM base passing criteria (BM/Sejarah).");
            result.setDiplomaReason("Failed SPM base passing criteria (BM/Sejarah).");
            result.setGeneralAdvice("Consider sitting for SPM Ulangan (July Paper) for BM/Sejarah or enrolling in our TVET Certificate pathway.");
            result.setRecommendedCourseTitle("SPM Repeat / TVET Certificate Foundation");
            return result;
        }

        // =====================================================================
        // 4. Evaluate Module A: GAPP (German A-Level Preparatory Program)
        // Criteria:
        // - Distinctions: >= 5
        // - Mathematics: Grade A or A+
        // - Additional Mathematics: Min Grade A- (or B+)
        // - Physics: Min Grade A-
        // - English: Min Grade B+
        // - Bahasa Melayu: Min Grade C (Credit)
        // =====================================================================
        boolean gappMath = math.isAtLeast("A");
        boolean gappAddMath = addMath.isAtLeast("A-");
        boolean gappPhysics = physics.isAtLeast("A-");
        boolean gappEnglish = english.isAtLeast("B+");
        boolean gappBM = bm.isCredit();
        boolean gappDistinctions = distinctions >= 5;

        boolean isGappEligible = gappMath && gappAddMath && gappPhysics && gappEnglish && gappBM && gappDistinctions;
        result.setEligibleGAPP(isGappEligible);

        if (isGappEligible) {
            result.setGappReason("Qualified! You meet all elite criteria: 5+ Distinctions, A in Math, A- in Add Math & Physics, B+ in English.");
        } else {
            List<String> gappMissing = new ArrayList<>();
            if (!gappDistinctions) gappMissing.add("Requires at least 5 Distinctions (Current: " + distinctions + ")");
            if (!gappMath) gappMissing.add("Math requires Grade A/A+ (Current: " + math.getGrade() + ")");
            if (!gappAddMath) gappMissing.add("Add Math requires min A- (Current: " + addMath.getGrade() + ")");
            if (!gappPhysics) gappMissing.add("Physics requires min A- (Current: " + physics.getGrade() + ")");
            if (!gappEnglish) gappMissing.add("English requires min B+ (Current: " + english.getGrade() + ")");
            if (!gappBM) gappMissing.add("BM requires min Credit C (Current: " + bm.getGrade() + ")");
            result.setGappReason("Did not qualify: " + String.join("; ", gappMissing));
        }

        // =====================================================================
        // 5. Evaluate Module B: GLPP (German Language Preparatory Program)
        // Criteria:
        // - Total Credits: >= 5
        // - English: Min Grade B
        // - Mathematics: Min Grade B (or C+)
        // - Physics / Science: Min Grade B (or C+)
        // - BM: Min Credit (C)
        // =====================================================================
        boolean glppCredits = credits >= 5;
        boolean glppEnglish = english.isAtLeast("B");
        boolean glppMath = math.isAtLeast("C+");
        boolean glppPhysics = physics.isAtLeast("C+");
        boolean glppBM = bm.isCredit();

        boolean isGlppEligible = glppCredits && glppEnglish && glppMath && glppPhysics && glppBM;
        result.setEligibleGLPP(isGlppEligible);

        if (isGlppEligible) {
            result.setGlppReason("Qualified! You meet all criteria: 5+ Credits, Grade B in English, C+ in Math and Physics.");
        } else {
            List<String> glppMissing = new ArrayList<>();
            if (!glppCredits) glppMissing.add("Requires at least 5 Credits (Current: " + credits + ")");
            if (!glppEnglish) glppMissing.add("English requires min Grade B (Current: " + english.getGrade() + ")");
            if (!glppMath) glppMissing.add("Math requires min Grade C+ (Current: " + math.getGrade() + ")");
            if (!glppPhysics) glppMissing.add("Physics requires min Grade C+ (Current: " + physics.getGrade() + ")");
            if (!glppBM) glppMissing.add("BM requires min Credit C (Current: " + bm.getGrade() + ")");
            result.setGlppReason("Did not qualify: " + String.join("; ", glppMissing));
        }

        // =====================================================================
        // 6. Evaluate Module C: Diploma Programmes (Engineering Technology & IT)
        // Criteria:
        // - Total Credits: >= 3
        // - Mathematics: Min Grade C
        // - At least one Science/Technical: Physics OR Add Math OR Elective is Credit (C)
        // - BM & English: Pass (Min E)
        // =====================================================================
        boolean diplomaCredits = credits >= 3;
        boolean diplomaMath = math.isCredit();
        boolean diplomaScience = physics.isCredit() || addMath.isCredit() || (elective != null && elective.isCredit());
        boolean diplomaBM = bm.isPass();
        boolean diplomaEnglish = english.isPass();

        boolean isDiplomaEligible = diplomaCredits && diplomaMath && diplomaScience && diplomaBM && diplomaEnglish;
        result.setEligibleDiploma(isDiplomaEligible);

        if (isDiplomaEligible) {
            result.setDiplomaReason("Qualified! You meet all criteria: 3+ Credits, Credit in Math, and Credit in Science/Technical subject.");
        } else {
            List<String> diplomaMissing = new ArrayList<>();
            if (!diplomaCredits) diplomaMissing.add("Requires at least 3 Credits (Current: " + credits + ")");
            if (!diplomaMath) diplomaMissing.add("Math requires min Credit C (Current: " + math.getGrade() + ")");
            if (!diplomaScience) diplomaMissing.add("Requires min Credit in at least one Science/Tech subject");
            result.setDiplomaReason("Did not qualify: " + String.join("; ", diplomaMissing));
        }

        // =====================================================================
        // 7. Automatic Best Course Matching Hierarchy
        // Priority: GAPP > GLPP > Diploma > Pre-Diploma
        // =====================================================================
        if (isGappEligible) {
            result.setRecommendedCourseTitle("GAPP (German A-Level Preparatory Program)");
            result.setMatchBadge("PREMIER MATCH: GAPP");
            result.setMatchBadgeColorRes(R.color.german_gold);
            result.setStatusHeading("Outstanding! You qualify for GAPP");
            result.setStatusExplanation(
                    "Your academic profile demonstrates high distinction! You are recommended for GAPP, " +
                    "GMI's premier fast-track pathway to study engineering tuition-free in Germany. " +
                    "You also qualify for GLPP and all Diploma programmes."
            );
            result.setGeneralAdvice(
                    "Prepare your documents and schedule an interview with GMI's German Education Directorate."
            );
        } else if (isGlppEligible) {
            result.setRecommendedCourseTitle("GLPP (German Language Preparatory Program)");
            result.setMatchBadge("EXCELLENT MATCH: GLPP");
            result.setMatchBadgeColorRes(R.color.primary_blue);
            result.setStatusHeading("Great! You qualify for GLPP");
            result.setStatusExplanation(
                    "You have met the prerequisites for GLPP! This program will immerse you in intensive German language " +
                    "training and foundation science to qualify for German Studienkolleg and university degrees."
            );
            result.setGeneralAdvice(
                    "You are also eligible for our full range of 3-year Engineering Technology and IT Diploma programmes."
            );
        } else if (isDiplomaEligible) {
            result.setRecommendedCourseTitle("Diploma in Engineering Technology & IT");
            result.setMatchBadge("QUALIFIED: DIPLOMA");
            result.setMatchBadgeColorRes(R.color.status_eligible_border);
            result.setStatusHeading("Congratulations! You qualify for GMI Diploma");
            result.setStatusExplanation(
                    "You qualify for GMI's hands-on TVET German Dual-System Diploma programmes in Mechatronics, " +
                    "Electronics, Computer Network, Software Engineering, or Cyber Security."
            );
            result.setGeneralAdvice(
                    "Explore the Courses module to choose your preferred engineering specialization!"
            );
        } else {
            result.setRecommendedCourseTitle("Pre-Diploma / Certificate in Technology");
            result.setMatchBadge("ALTERNATIVE PATHWAY");
            result.setMatchBadgeColorRes(R.color.status_conditional_border);
            result.setStatusHeading("Alternative Pathway Recommended");
            result.setStatusExplanation(
                    "Your current grades do not fully meet direct entry for GAPP, GLPP, or Diploma programmes. " +
                    "However, GMI provides Pre-Diploma and TVET Certificate bridging pathways to help you qualify."
            );
            result.setGeneralAdvice(
                    "Contact our academic counselors to explore customized bridging and foundation intakes."
            );
        }

        return result;
    }
}
