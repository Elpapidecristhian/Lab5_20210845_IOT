package com.example.lab5_iot.notifications;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.example.lab5_iot.ui.App;
import com.example.lab5_iot.R;
import com.example.lab5_iot.data.CourseRepository;
import com.example.lab5_iot.model.Course;
import java.util.List;

public class CourseReminderReceiver extends BroadcastReceiver {
    public static final String EXTRA_COURSE_ID = "course_id";

    @Override
    public void onReceive(Context ctx, Intent intent) {
        String id = intent.getStringExtra(EXTRA_COURSE_ID);
        CourseRepository repo = new CourseRepository(ctx);
        List<Course> all = repo.getAll();
        Course c = null;
        for (Course x : all)
            if (x.id.equals(id)) { c = x; break; }
        if (c == null) return;

        String channelId = channelFor(c);
        PendingIntent pi = PendingIntent.getActivity(ctx, 0,
                new Intent(ctx, com.example.lab5_iot.ui.CoursesActivity.class),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Notification n = new NotificationCompat.Builder(ctx, channelId)
                .setSmallIcon(iconFor(c))
                .setContentTitle(c.name)
                .setContentText(c.suggestion == null || c.suggestion.isEmpty()
                        ? "¡Hora de estudiar!" : c.suggestion)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pi)
                .build();

        NotificationManager nm = (NotificationManager)
                ctx.getSystemService(Context.NOTIFICATION_SERVICE);
        nm.notify(id.hashCode(), n);

        long delta = c.freqType == Course.FreqType.HOURS
                ? c.freqValue * 3600_000L
                : c.freqValue * 24L * 3600_000L;
        c.nextStartMillis = Math.max(c.nextStartMillis + delta,
                System.currentTimeMillis() + delta);
        repo.upsert(c);
        Schedulers.scheduleCourse(ctx, c);
    }

    private static int iconFor(Course c) {
        switch (c.category) {
            case TEORICO: return R.drawable.ic_teorico;
            case LABORATORIO: return R.drawable.ic_lab;
            case ELECTIVO: return R.drawable.ic_electivo;
            default: return R.drawable.ic_otros;
        }
    }

    private static String channelFor(Course c) {
        switch (c.category) {
            case TEORICO: return App.CH_TEORICOS;
            case LABORATORIO: return App.CH_LABS;
            case ELECTIVO: return App.CH_ELECTIVOS;
            default: return App.CH_OTROS;
        }
    }
}
