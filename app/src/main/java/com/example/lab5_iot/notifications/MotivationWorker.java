package com.example.lab5_iot.notifications;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.example.lab5_iot.ui.App;
import com.example.lab5_iot.R;

public class MotivationWorker extends Worker {
    public MotivationWorker(@NonNull Context context,
                            @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        String msg = getInputData().getString("msg");
        Notification n = new NotificationCompat.Builder(getApplicationContext(), App.CH_MOTIV)
                .setSmallIcon(R.drawable.ic_motiv)
                .setContentTitle("Motivación")
                .setContentText(msg == null ? "Un paso más hacia la meta" : msg)
                .setAutoCancel(true)
                .build();
        NotificationManager nm = (NotificationManager)
                getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
        nm.notify((int) System.currentTimeMillis(), n);
        return Result.success();
    }
}
