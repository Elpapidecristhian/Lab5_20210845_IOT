package com.example.lab5_iot.ui;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

public class App extends Application {

    public static final String CH_TEORICOS = "CH_TEORICOS";
    public static final String CH_LABS = "CH_LABS";
    public static final String CH_ELECTIVOS = "CH_ELECTIVOS";
    public static final String CH_OTROS = "CH_OTROS";
    public static final String CH_MOTIV = "CH_MOTIV";

    @Override
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(
                    new NotificationChannel(CH_TEORICOS, "Teóricos", NotificationManager.IMPORTANCE_HIGH));
            nm.createNotificationChannel(
                    new NotificationChannel(CH_LABS, "Laboratorios", NotificationManager.IMPORTANCE_HIGH));
            nm.createNotificationChannel(
                    new NotificationChannel(CH_ELECTIVOS, "Electivos", NotificationManager.IMPORTANCE_DEFAULT));
            nm.createNotificationChannel(
                    new NotificationChannel(CH_OTROS, "Otros", NotificationManager.IMPORTANCE_DEFAULT));
            nm.createNotificationChannel(
                    new NotificationChannel(CH_MOTIV, "Motivacional", NotificationManager.IMPORTANCE_DEFAULT));
        }
    }
}
