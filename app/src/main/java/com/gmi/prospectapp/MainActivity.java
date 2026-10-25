package com.gmi.prospectapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;

/**
 * MainActivity - Central Dashboard & Navigation Hub
 *
 * Technical Architecture:
 * - Serves as the single point of entry and primary navigation launchpad for the GMI Prospect App.
 * - Utilizes explicit Android Intents to navigate between three distinct modules:
 *   1. Module A: CoursesActivity (Exploration of Diploma, GAPP, and GLPP)
 *   2. Module B: EligibilityActivity (Interactive SPM grade evaluation system)
 *   3. Module C: AboutActivity (App objectives, audience, and campus contact)
 * - Also provides an immediate shortcut for direct online university admission.
 */
public class MainActivity extends AppCompatActivity {

    // UI Navigation Cards
    private CardView cardNavCourses;
    private CardView cardNavEligibility;
    private CardView cardNavAbout;
    private MaterialButton btnQuickAdmission;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Set the content view to the dashboard layout
        setContentView(R.layout.activity_main);

        // Initialize UI component references
        initViews();

        // Bind interactive navigation intent handlers
        setupNavigationListeners();
    }

    /**
     * Finds and associates XML layout components with Java references
     */
    private void initViews() {
        cardNavCourses = findViewById(R.id.cardNavCourses);
        cardNavEligibility = findViewById(R.id.cardNavEligibility);
        cardNavAbout = findViewById(R.id.cardNavAbout);
        btnQuickAdmission = findViewById(R.id.btnQuickAdmission);
    }

    /**
     * Configures explicit Intent transitions for each of the three functional modules
     */
    private void setupNavigationListeners() {

        // MODULE A: Navigate to Courses Screen
        cardNavCourses.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CoursesActivity.class);
            startActivity(intent);
        });

        // MODULE B: Navigate to Dynamic SPM Eligibility Check System
        cardNavEligibility.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EligibilityActivity.class);
            startActivity(intent);
        });

        // MODULE C: Navigate to Contact / About Us Screen
        cardNavAbout.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        // DIRECT ADMISSION: Open the official GMI Online Application portal via implicit Intent
        btnQuickAdmission.setOnClickListener(v -> {
            String url = getString(R.string.admission_portal_url);
            try {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(browserIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Unable to launch browser: " + url, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
