package com.gmi.prospectapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.NestedScrollView;

import com.gmi.prospectapp.models.EligibilityResult;
import com.gmi.prospectapp.models.SPMSubject;
import com.gmi.prospectapp.utils.EligibilityEvaluator;
import com.google.android.material.button.MaterialButton;

/**
 * EligibilityActivity - Module B (Dynamic SPM Eligibility Check System)
 *
 * Technical Requirements & Design:
 * 1. Robust Input Form:
 *    - Captures SPM grades across core subjects: Bahasa Melayu, English, Mathematics,
 *      Additional Mathematics, Physics/Science, History (compulsory), and an optional Elective.
 *    - Populates standardized Spinners with official Malaysian SPM grade options (A+ to G).
 *
 * 2. Java Evaluation Engine:
 *    - Leverages EligibilityEvaluator to execute complex matching logic across Diploma,
 *      GAPP, and GLPP academic criteria.
 *    - Automatically identifies and highlights the "Most Suitable Course" for the candidate.
 *
 * 3. Direct Admission Button:
 *    - Embedded prominent "Direct Admission" action that initiates an Intent directly to
 *      GMI's official student application portal.
 *
 * 4. Rigorous Error Handling:
 *    - Validates against unselected/empty inputs using immediate user feedback via Toast messages
 *      and UI focus management to prevent incomplete or invalid evaluations.
 */
public class EligibilityActivity extends AppCompatActivity {

    // Input Form Spinners
    private Spinner spnBM;
    private Spinner spnEnglish;
    private Spinner spnMath;
    private Spinner spnAddMath;
    private Spinner spnPhysics;
    private Spinner spnHistory;
    private Spinner spnElective;

    // Action Buttons
    private MaterialButton btnEvaluate;
    private MaterialButton btnReset;
    private MaterialButton btnDirectAdmission;
    private MaterialButton btnCallAdmissions;
    private ImageButton btnBack;

    // Result Card Views
    private NestedScrollView scrollEligibility;
    private CardView cardResult;
    private TextView tvResultBadge;
    private TextView tvResultHeading;
    private TextView tvResultExplanation;
    private TextView tvCreditsCount;
    private TextView tvDistinctionsCount;
    private TextView tvGappReason;
    private TextView tvGlppReason;
    private TextView tvDiplomaReason;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eligibility);

        // Bind layout views to Java fields
        initViews();

        // Populate grade Spinners with options from resources
        setupGradeSpinners();

        // Configure click listeners for evaluation and reset actions
        setupActionListeners();

        // Check if an incoming Intent suggested a specific target course
        handleIncomingIntent();
    }

    /**
     * Finds and assigns all XML view references
     */
    private void initViews() {
        scrollEligibility = findViewById(R.id.scrollEligibility);
        btnBack = findViewById(R.id.btnBackEligibility);

        // Form Spinners
        spnBM = findViewById(R.id.spnBM);
        spnEnglish = findViewById(R.id.spnEnglish);
        spnMath = findViewById(R.id.spnMath);
        spnAddMath = findViewById(R.id.spnAddMath);
        spnPhysics = findViewById(R.id.spnPhysics);
        spnHistory = findViewById(R.id.spnHistory);
        spnElective = findViewById(R.id.spnElective);

        // Form Control Buttons
        btnEvaluate = findViewById(R.id.btnEvaluate);
        btnReset = findViewById(R.id.btnReset);

        // Result Container & Sub-views
        cardResult = findViewById(R.id.cardResult);
        tvResultBadge = findViewById(R.id.tvResultBadge);
        tvResultHeading = findViewById(R.id.tvResultHeading);
        tvResultExplanation = findViewById(R.id.tvResultExplanation);
        tvCreditsCount = findViewById(R.id.tvCreditsCount);
        tvDistinctionsCount = findViewById(R.id.tvDistinctionsCount);
        tvGappReason = findViewById(R.id.tvGappReason);
        tvGlppReason = findViewById(R.id.tvGlppReason);
        tvDiplomaReason = findViewById(R.id.tvDiplomaReason);
        btnDirectAdmission = findViewById(R.id.btnDirectAdmission);
        btnCallAdmissions = findViewById(R.id.btnCallAdmissions);
    }

    /**
     * Initializes all Spinners with the standard SPM grading scale:
     * [-- Select Grade --, A+, A, A-, B+, B, C+, C, D, E, G]
     */
    private void setupGradeSpinners() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.spm_grade_options,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spnBM.setAdapter(adapter);
        spnEnglish.setAdapter(adapter);
        spnMath.setAdapter(adapter);
        spnAddMath.setAdapter(adapter);
        spnPhysics.setAdapter(adapter);
        spnHistory.setAdapter(adapter);
        spnElective.setAdapter(adapter);
    }

    /**
     * Configures interactive behavior for all buttons
     */
    private void setupActionListeners() {
        // Back toolbar navigation
        btnBack.setOnClickListener(v -> finish());

        // Evaluate Button click
        btnEvaluate.setOnClickListener(v -> validateAndEvaluate());

        // Reset Button click
        btnReset.setOnClickListener(v -> resetForm());

        // Direct Admission Button click (Mandatory technical requirement)
        btnDirectAdmission.setOnClickListener(v -> launchDirectAdmissionPortal());

        // Contact Admissions Counselor Button click
        btnCallAdmissions.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + getString(R.string.contact_phone).replaceAll("\\s+", "")));
            startActivity(callIntent);
        });
    }

    /**
     * Handles target course parameter if opened from Module A (Courses)
     */
    private void handleIncomingIntent() {
        if (getIntent() != null && getIntent().hasExtra("TARGET_COURSE")) {
            String target = getIntent().getStringExtra("TARGET_COURSE");
            Toast.makeText(this, "Target Programme: " + target + ". Enter your SPM grades below to verify.", Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Rigorous validation logic for input edge cases:
     * - Verifies that none of the mandatory core subjects have been left unselected (index 0).
     * - Delivers clear, subject-specific Toast notifications for missing fields.
     */
    private void validateAndEvaluate() {
        // Check Subject 1: Bahasa Melayu
        if (spnBM.getSelectedItemPosition() <= 0) {
            showValidationError("Please select your SPM grade for Bahasa Melayu (BM).", spnBM);
            return;
        }

        // Check Subject 2: English
        if (spnEnglish.getSelectedItemPosition() <= 0) {
            showValidationError("Please select your SPM grade for English.", spnEnglish);
            return;
        }

        // Check Subject 3: Mathematics
        if (spnMath.getSelectedItemPosition() <= 0) {
            showValidationError("Please select your SPM grade for Mathematics.", spnMath);
            return;
        }

        // Check Subject 4: Additional Mathematics
        if (spnAddMath.getSelectedItemPosition() <= 0) {
            showValidationError("Please select your SPM grade for Additional Mathematics.", spnAddMath);
            return;
        }

        // Check Subject 5: Physics / Science
        if (spnPhysics.getSelectedItemPosition() <= 0) {
            showValidationError("Please select your SPM grade for Physics / Science.", spnPhysics);
            return;
        }

        // Check Subject 6: Sejarah (Compulsory for SPM certificate)
        if (spnHistory.getSelectedItemPosition() <= 0) {
            showValidationError("Please select your SPM grade for Sejarah (History).", spnHistory);
            return;
        }

        // Retrieve selected grades
        String gradeBM = spnBM.getSelectedItem().toString();
        String gradeEnglish = spnEnglish.getSelectedItem().toString();
        String gradeMath = spnMath.getSelectedItem().toString();
        String gradeAddMath = spnAddMath.getSelectedItem().toString();
        String gradePhysics = spnPhysics.getSelectedItem().toString();
        String gradeHistory = spnHistory.getSelectedItem().toString();
        String gradeElective = spnElective.getSelectedItemPosition() > 0 ? spnElective.getSelectedItem().toString() : "";

        // Construct SPMSubject domain models
        SPMSubject subBM = new SPMSubject("Bahasa Melayu", gradeBM);
        SPMSubject subEnglish = new SPMSubject("English", gradeEnglish);
        SPMSubject subMath = new SPMSubject("Mathematics", gradeMath);
        SPMSubject subAddMath = new SPMSubject("Additional Mathematics", gradeAddMath);
        SPMSubject subPhysics = new SPMSubject("Physics / Science", gradePhysics);
        SPMSubject subHistory = new SPMSubject("Sejarah", gradeHistory);
        SPMSubject subElective = gradeElective.isEmpty() ? null : new SPMSubject("Elective", gradeElective);

        // Execute Java evaluation logic
        EligibilityResult result = EligibilityEvaluator.evaluate(
                subBM, subEnglish, subMath, subAddMath, subPhysics, subHistory, subElective
        );

        // Render evaluation result to UI
        displayResult(result);
    }

    /**
     * Helper to display an error Toast and request view focus
     */
    private void showValidationError(String message, View viewToFocus) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        viewToFocus.requestFocus();
    }

    /**
     * Renders the evaluation outcome to the result card and smoothly scrolls it into view
     */
    private void displayResult(EligibilityResult result) {
        // Set Match Status Badge & Coloring
        tvResultBadge.setText(result.getMatchBadge());
        tvResultBadge.setTextColor(ContextCompat.getColor(this, result.getMatchBadgeColorRes()));

        // Set Main Status Heading & Explanation
        tvResultHeading.setText(result.getStatusHeading());
        tvResultExplanation.setText(result.getStatusExplanation());

        // Set Aggregate Counts
        tvCreditsCount.setText("Total Credits: " + result.getTotalCredits());
        tvDistinctionsCount.setText("Distinctions (As): " + result.getTotalDistinctions());

        // Set Program-Specific Rationale
        tvGappReason.setText(result.getGappReason());
        tvGlppReason.setText(result.getGlppReason());
        tvDiplomaReason.setText(result.getDiplomaReason());

        // Make result card visible
        cardResult.setVisibility(View.VISIBLE);

        // Provide immediate haptic/audio Toast feedback
        Toast.makeText(this, "Evaluation Complete! Matched with: " + result.getRecommendedCourseTitle(), Toast.LENGTH_LONG).show();

        // Smooth scroll to display the result card
        scrollEligibility.post(() -> scrollEligibility.smoothScrollTo(0, cardResult.getTop()));
    }

    /**
     * Resets all input Spinners to their default position and hides the result card
     */
    private void resetForm() {
        spnBM.setSelection(0);
        spnEnglish.setSelection(0);
        spnMath.setSelection(0);
        spnAddMath.setSelection(0);
        spnPhysics.setSelection(0);
        spnHistory.setSelection(0);
        spnElective.setSelection(0);

        cardResult.setVisibility(View.GONE);
        scrollEligibility.smoothScrollTo(0, 0);

        Toast.makeText(this, "Grades reset. You may re-enter your SPM results.", Toast.LENGTH_SHORT).show();
    }

    /**
     * Launches the official GMI Online Admission application portal
     */
    private void launchDirectAdmissionPortal() {
        String admissionUrl = getString(R.string.admission_portal_url);
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(admissionUrl));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Unable to open browser. Please visit: " + admissionUrl, Toast.LENGTH_LONG).show();
        }
    }
}
