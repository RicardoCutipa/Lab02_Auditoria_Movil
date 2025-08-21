package com.snaptube.premium.notification;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.cq6;
import o.cr3;
import o.fa5;
import o.o18;
/* loaded from: classes4.dex */
public final class a {
    public static final a a = new a();
    public static final cq6 b = new cq6();

    public static final void f(Context context, String str, int i, Notification notification) {
        cr3.f(notification, "$notification");
        try {
            NotificationManagerCompat.from(context).notify(str, i, notification);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("NotificationException", e);
        }
    }

    public final void b(Context context, String str) {
        STNotification a2;
        cr3.f(context, "context");
        cr3.f(str, "channelId");
        if (str.length() != 0 && !fa5.a.b(context, str) && Build.VERSION.SDK_INT >= 26 && (a2 = STNotification.Companion.a(str)) != null) {
            NotificationManagerCompat.from(context).createNotificationChannel(b.c(context, a2));
        }
    }

    public final boolean c(String str) {
        fa5.a aVar = fa5.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        return aVar.d(appContext, str);
    }

    public void d(int i, Notification notification) {
        cr3.f(notification, "notification");
        e(null, i, notification);
    }

    public void e(final String str, final int i, final Notification notification) {
        String str2;
        cr3.f(notification, "notification");
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            str2 = notification.getChannelId();
        } else {
            str2 = "";
        }
        if (i2 >= 26 && TextUtils.isEmpty(str2)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("channel id is empty"));
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            cr3.e(str2, "channelId");
            if (!c(str2)) {
                ProductionEnv.i("STNotifier", "send notification fail because channel not enabled");
                return;
            }
        }
        final Context appContext = GlobalConfig.getAppContext();
        if (!TextUtils.isEmpty(str2)) {
            cr3.e(appContext, "context");
            cr3.e(str2, "channelId");
            b(appContext, str2);
        }
        o18.i(new Runnable() { // from class: o.dq6
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.premium.notification.a.f(appContext, str, i, notification);
            }
        });
    }
}
