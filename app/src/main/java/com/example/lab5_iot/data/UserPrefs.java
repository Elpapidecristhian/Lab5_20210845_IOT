package com.example.lab5_iot.data;

import android.content.Context;
import android.content.SharedPreferences;

public class UserPrefs {
    private static final String PREF = "lab5_prefs";
    private static final String KEY_NAME = "user_name";
    private static final String KEY_MOTIVATION = "motivation_msg";
    private static final String KEY_MOTIV_FREQ_HOURS = "motivation_hours";

    private final SharedPreferences sp;

    public UserPrefs(Context ctx) {
        sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }

    public void setName(String v) { sp.edit().putString(KEY_NAME, v).apply(); }
    public String getName() { return sp.getString(KEY_NAME, "Estudiante"); }

    public void setMotivation(String v) { sp.edit().putString(KEY_MOTIVATION, v).apply(); }
    public String getMotivation() { return sp.getString(KEY_MOTIVATION, "Hoy es un gran día para aprender"); }

    public void setMotivationHours(int h) { sp.edit().putInt(KEY_MOTIV_FREQ_HOURS, Math.max(1, h)).apply(); }
    public int getMotivationHours() { return Math.max(1, sp.getInt(KEY_MOTIV_FREQ_HOURS, 6)); }
}
