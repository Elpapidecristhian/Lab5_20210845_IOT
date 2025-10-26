package com.example.lab5_iot.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.lab5_iot.model.Course;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class CourseRepository {
    private static final String PREF = "lab5_prefs";
    private static final String KEY_COURSES = "courses_json";
    private final SharedPreferences sp;
    private final Gson gson = new Gson();

    public CourseRepository(Context ctx) {
        sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public List<Course> getAll() {
        String json = sp.getString(KEY_COURSES, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Course>>() {}.getType();
        List<Course> list = gson.fromJson(json, type);
        return list == null ? new ArrayList<>() : list;
    }

    public void saveAll(List<Course> list) {
        sp.edit().putString(KEY_COURSES, gson.toJson(list)).apply();
    }

    public void upsert(Course c) {
        List<Course> list = getAll();
        int idx = -1;
        for (int i = 0; i < list.size(); i++)
            if (list.get(i).id.equals(c.id)) { idx = i; break; }
        if (idx >= 0) list.set(idx, c); else list.add(c);
        saveAll(list);
    }

    public void delete(String id) {
        List<Course> list = getAll();
        list.removeIf(x -> x.id.equals(id));
        saveAll(list);
    }
}
