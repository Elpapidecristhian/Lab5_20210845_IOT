package com.example.lab5_iot.notifications;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.Data;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.example.lab5_iot.data.UserPrefs;
import java.util.concurrent.TimeUnit;

public class Schedulers {

    public static void scheduleCourse(Context ctx, com.example.lab5_iot.model.Course c) {
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        Intent i = new Intent(ctx, CourseReminderReceiver.class)
                .putExtra(CourseReminderReceiver.EXTRA_COURSE_ID, c.id);
        PendingIntent pi = PendingIntent.getBroadcast(ctx, c.id.hashCode(), i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        long triggerAt = Math.max(System.currentTimeMillis() + 1000, c.nextStartMillis);
        am.set(AlarmManager.RTC_WAKEUP, triggerAt, pi);
    }

    public static void scheduleMotivation(Context ctx) {
        UserPrefs up = new UserPrefs(ctx);
        int hours = up.getMotivationHours();

        WorkManager wm = WorkManager.getInstance(ctx);
        wm.cancelAllWorkByTag("motivation");

        PeriodicWorkRequest req = new PeriodicWorkRequest.Builder(
                MotivationWorker.class, hours, TimeUnit.HOURS)
                .addTag("motivation")
                .setInputData(new Data.Builder()
                        .putString("msg", up.getMotivation())
                        .build())
                .build();

        wm.enqueue(req);
    }
}
