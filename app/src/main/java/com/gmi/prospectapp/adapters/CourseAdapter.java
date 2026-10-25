package com.gmi.prospectapp.adapters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.gmi.prospectapp.EligibilityActivity;
import com.gmi.prospectapp.R;
import com.gmi.prospectapp.models.Course;
import com.google.android.material.button.MaterialButton;

import java.util.List;

/**
 * CourseAdapter
 * RecyclerView adapter responsible for rendering the CardView items for Module A (Courses).
 * Supports modern Material Card components, dynamic theme badges, and direct navigation
 * to both the SPM Eligibility Check and GMI Direct Admission portal.
 */
public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private final Context context;
    private final List<Course> courseList;

    public CourseAdapter(Context context, List<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate modern card layout for each course item
        View view = LayoutInflater.from(context).inflate(R.layout.item_course_card, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);

        // Bind textual information to UI components
        holder.tvTitle.setText(course.getTitle());
        holder.tvSubtitle.setText(course.getSubtitle());
        holder.tvDuration.setText(course.getDuration());
        holder.tvOverview.setText(course.getOverview());
        holder.tvRequirements.setText(course.getEntryRequirements());
        holder.tvCareer.setText(course.getCareerProspects());
        holder.tvBadge.setText(course.getBadgeText());

        // Apply distinct visual badges based on the course type
        if ("GAPP".equalsIgnoreCase(course.getAcronym())) {
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_gold);
            holder.tvBadge.setTextColor(ContextCompat.getColor(context, R.color.german_gold_dark));
        } else if ("GLPP".equalsIgnoreCase(course.getAcronym())) {
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_red);
            holder.tvBadge.setTextColor(ContextCompat.getColor(context, R.color.german_red));
        } else {
            holder.tvBadge.setBackgroundResource(R.drawable.bg_badge_blue);
            holder.tvBadge.setTextColor(ContextCompat.getColor(context, R.color.primary_blue));
        }

        // Action: Check Eligibility button navigates straight to Module B with course preselected
        holder.btnCheckEligibility.setOnClickListener(v -> {
            Intent intent = new Intent(context, EligibilityActivity.class);
            intent.putExtra("TARGET_COURSE", course.getAcronym());
            context.startActivity(intent);
        });

        // Action: Direct Admission opens GMI's online admission application portal
        holder.btnApplyNow.setOnClickListener(v -> {
            String admissionUrl = context.getString(R.string.admission_portal_url);
            try {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(admissionUrl));
                context.startActivity(browserIntent);
            } catch (Exception e) {
                Toast.makeText(context, "Could not open browser. Please visit: " + admissionUrl, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return courseList != null ? courseList.size() : 0;
    }

    /**
     * ViewHolder caching references to UI elements in the CardView layout
     */
    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        final TextView tvBadge;
        final TextView tvDuration;
        final TextView tvTitle;
        final TextView tvSubtitle;
        final TextView tvOverview;
        final TextView tvRequirements;
        final TextView tvCareer;
        final MaterialButton btnCheckEligibility;
        final MaterialButton btnApplyNow;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBadge = itemView.findViewById(R.id.tvCourseBadge);
            tvDuration = itemView.findViewById(R.id.tvCourseDuration);
            tvTitle = itemView.findViewById(R.id.tvCourseTitle);
            tvSubtitle = itemView.findViewById(R.id.tvCourseSubtitle);
            tvOverview = itemView.findViewById(R.id.tvCourseOverview);
            tvRequirements = itemView.findViewById(R.id.tvCourseRequirements);
            tvCareer = itemView.findViewById(R.id.tvCourseCareer);
            btnCheckEligibility = itemView.findViewById(R.id.btnCheckEligibility);
            btnApplyNow = itemView.findViewById(R.id.btnApplyNow);
        }
    }
}
