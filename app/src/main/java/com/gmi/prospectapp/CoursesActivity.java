package com.gmi.prospectapp;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gmi.prospectapp.adapters.CourseAdapter;
import com.gmi.prospectapp.models.Course;
import com.gmi.prospectapp.utils.CourseRepository;

import java.util.List;

/**
 * CoursesActivity - Module A (Academic Programmes)
 *
 * Technical Requirements & Design:
 * - Displays comprehensive academic information for three specific GMI courses:
 *   1. Diploma Programmes (Engineering Technology & IT)
 *   2. GAPP (German A-Level Preparatory Program)
 *   3. GLPP (German Language Preparatory Program)
 * - Implemented using RecyclerView and Material CardView components for optimal performance,
 *   smooth scrolling, and a polished visual presentation.
 * - Each card allows prospective students to read entry requirements, career paths, and
 *   directly trigger the Eligibility Check or launch Online Admission.
 */
public class CoursesActivity extends AppCompatActivity {

    private RecyclerView rvCourses;
    private ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_courses);

        // Initialize view references
        rvCourses = findViewById(R.id.rvCourses);
        btnBack = findViewById(R.id.btnBack);

        // Configure Toolbar navigation
        btnBack.setOnClickListener(v -> finish());

        // Setup RecyclerView layout and adapter
        setupRecyclerView();
    }

    /**
     * Initializes the RecyclerView with a vertical LinearLayoutManager and binds
     * the curated list of GMI academic offerings.
     */
    private void setupRecyclerView() {
        // Set layout manager to vertically scrollable list
        rvCourses.setLayoutManager(new LinearLayoutManager(this));

        // Retrieve curated dataset from the repository
        List<Course> courses = CourseRepository.getCourses();

        // Instantiate and attach custom CourseAdapter
        CourseAdapter adapter = new CourseAdapter(this, courses);
        rvCourses.setAdapter(adapter);
    }
}
