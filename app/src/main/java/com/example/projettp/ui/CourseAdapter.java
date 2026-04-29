package com.example.projettp.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.projettp.R;
import com.example.projettp.model.Course;

import java.util.ArrayList;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.VH> {

    public interface Listener {
        void onCourseClick(Course course);
    }

    private final Listener listener;
    private final List<Course> items = new ArrayList<>();

    public CourseAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Course> courses) {
        items.clear();
        if (courses != null) {
            items.addAll(courses);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Course c = items.get(position);
        holder.tvTitle.setText(c.title);
        holder.tvDesc.setText(c.description == null ? "" : c.description);
        holder.itemView.setOnClickListener(v -> listener.onCourseClick(c));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView tvDesc;

        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDesc = itemView.findViewById(R.id.tvDesc);
        }
    }
}
