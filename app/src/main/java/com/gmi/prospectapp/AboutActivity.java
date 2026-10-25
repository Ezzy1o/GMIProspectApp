package com.gmi.prospectapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * AboutActivity - Module C (Contact / About Us)
 *
 * Technical Requirements & Design:
 * - Details the core application objectives (Transparent guidance, automated SPM criteria matching).
 * - Identifies primary target audience (SPM/IGCSE school leavers, parents, school career counselors).
 * - Presents structured, authentic contact information for the German-Malaysian Institute (GMI).
 * - Implements interactive Android Intents for direct communication:
 *   1. Phone dialer intent to call the GMI Admissions Hotline (+60 3-8921 9191)
 *   2. Email client intent for prospective student inquiries (prospect@gmi.edu.my)
 *   3. Geo-location intent to display GMI Campus on Google Maps
 *   4. Web browser intent for the official GMI portal and direct admission registration
 */
public class AboutActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private MaterialButton btnCallGmi;
    private MaterialButton btnEmailGmi;
    private MaterialButton btnMapGmi;
    private MaterialButton btnWebsiteGmi;
    private MaterialButton btnOnlineAdmission;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Bind layout views
        initViews();

        // Configure click listeners for all interactive intent triggers
        setupInteractiveActions();
    }

    /**
     * Associates UI elements with Java references
     */
    private void initViews() {
        btnBack = findViewById(R.id.btnBackAbout);
        btnCallGmi = findViewById(R.id.btnCallGmi);
        btnEmailGmi = findViewById(R.id.btnEmailGmi);
        btnMapGmi = findViewById(R.id.btnMapGmi);
        btnWebsiteGmi = findViewById(R.id.btnWebsiteGmi);
        btnOnlineAdmission = findViewById(R.id.btnOnlineAdmission);
    }

    /**
     * Sets up implicit Intents for phone, email, maps, and web links
     */
    private void setupInteractiveActions() {
        // Toolbar back navigation
        btnBack.setOnClickListener(v -> finish());

        // 1. Phone Call Intent: Launches device dialer with GMI hotline pre-filled
        btnCallGmi.setOnClickListener(v -> {
            try {
                Intent dialIntent = new Intent(Intent.ACTION_DIAL);
                dialIntent.setData(Uri.parse("tel:+60389219191"));
                startActivity(dialIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Could not open dialer: +60 3-8921 9191", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. Email Intent: Opens email client with admissions email and subject pre-filled
        btnEmailGmi.setOnClickListener(v -> {
            try {
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:prospect@gmi.edu.my"));
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "GMI Programme & SPM Eligibility Inquiry");
                startActivity(Intent.createChooser(emailIntent, "Send Email via..."));
            } catch (Exception e) {
                Toast.makeText(this, "No email client found. Email us at: prospect@gmi.edu.my", Toast.LENGTH_LONG).show();
            }
        });

        // 3. Map Intent: Opens Google Maps or map provider targeting GMI Kajang Campus
        btnMapGmi.setOnClickListener(v -> {
            try {
                Uri mapUri = Uri.parse("geo:0,0?q=German-Malaysian+Institute+Jalan+Ilmiah+Taman+Universiti+43000+Kajang+Selangor");
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);
                startActivity(mapIntent);
            } catch (Exception e) {
                // Fallback to web browser Google Maps link
                Uri webMap = Uri.parse("https://maps.google.com/?q=German-Malaysian+Institute");
                startActivity(new Intent(Intent.ACTION_VIEW, webMap));
            }
        });

        // 4. Website Intent: Opens official GMI website
        btnWebsiteGmi.setOnClickListener(v -> {
            try {
                Intent webIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.contact_website_url)));
                startActivity(webIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Could not open browser for GMI website.", Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Direct Admission Portal Intent: Navigates straight to the online application form
        btnOnlineAdmission.setOnClickListener(v -> {
            try {
                Intent admissionIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.admission_portal_url)));
                startActivity(admissionIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Could not open online admission portal.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
