package com.example.lab5_iot.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lab5_iot.R;
import com.example.lab5_iot.model.Course;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CoursesAdapter extends RecyclerView.Adapter<CoursesAdapter.ViewHolder> {

    public interface CourseActions {
        void onDelete(Course c);
    }

    private final LayoutInflater inflater;
    private final List<Course> data = new ArrayList<>();
    private final CourseActions actions;
    private final SimpleDateFormat sdf =
            new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

    public CoursesAdapter(Context ctx, CourseActions a) {
        this.inflater = LayoutInflater.from(ctx);
        this.actions = a;
    }

    public void submit(List<Course> list) {
        data.clear();
        data.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = inflater.inflate(R.layout.item_course, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Course c = data.get(position);
        holder.tvName.setText(c.name);
        holder.tvCat.setText(c.category.toString());

        String freqText = (c.freqType == Course.FreqType.HOURS)
                ? "Cada " + c.freqValue + " horas"
                : "Cada " + c.freqValue + " días";
        holder.tvFreq.setText(freqText);

        holder.tvNext.setText("Próxima sesión: " + sdf.format(c.nextStartMillis));
        holder.btnDelete.setOnClickListener(v -> actions.onDelete(c));
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCat, tvFreq, tvNext;
        ImageView btnDelete;

        ViewHolder(@NonNull View v) {
            super(v);
            tvName = v.findViewById(R.id.tvName);
            tvCat = v.findViewById(R.id.tvCat);
            tvFreq = v.findViewById(R.id.tvFreq);
            tvNext = v.findViewById(R.id.tvNext);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}
