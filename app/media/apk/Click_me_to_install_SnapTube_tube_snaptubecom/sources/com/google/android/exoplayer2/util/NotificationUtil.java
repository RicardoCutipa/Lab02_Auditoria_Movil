package com.google.android.exoplayer2.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import o.f75;
import o.i65;
import o.ni8;
/* loaded from: classes2.dex */
public abstract class NotificationUtil {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Importance {
    }

    public static void a(Context context, String str, int i, int i2, int i3) {
        if (ni8.a >= 26) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            f75.a();
            NotificationChannel a = i65.a(str, context.getString(i), i3);
            if (i2 != 0) {
                a.setDescription(context.getString(i2));
            }
            notificationManager.createNotificationChannel(a);
        }
    }
}
