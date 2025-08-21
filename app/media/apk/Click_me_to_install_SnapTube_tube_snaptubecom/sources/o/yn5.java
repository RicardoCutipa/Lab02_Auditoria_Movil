package o;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
/* loaded from: classes4.dex */
public abstract class yn5 {
    public static final Bundle a(boolean z) {
        ActivityOptions makeBasic;
        if (z && ai.f()) {
            makeBasic = ActivityOptions.makeBasic();
            makeBasic.setPendingIntentBackgroundActivityStartMode(1);
            return makeBasic.toBundle();
        }
        return null;
    }

    public static final int b(int i) {
        int i2;
        if ((134217728 & i) != 0) {
            if (Build.VERSION.SDK_INT >= 31) {
                i2 = 33554432;
            } else {
                return i;
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            i2 = 67108864;
        } else {
            return i;
        }
        return i | i2;
    }

    public static final PendingIntent c(Context context, int i, Intent[] intentArr, int i2) {
        cr3.f(context, "context");
        cr3.f(intentArr, "intent");
        return PendingIntent.getActivities(context, i, intentArr, b(i2));
    }

    public static final PendingIntent d(Context context, int i, Intent intent, int i2) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, b(i2));
        cr3.e(activity, "getActivity(context, req…ddMutabilityFlags(flags))");
        return activity;
    }

    public static final PendingIntent e(Context context, int i, Intent intent, int i2, boolean z) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, b(i2), a(z));
        cr3.e(activity, "getActivity(context, req…(isAllowBackgroundStart))");
        return activity;
    }

    public static final PendingIntent f(Context context, int i, Intent intent, int i2) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        return PendingIntent.getBroadcast(context, i, intent, b(i2));
    }

    public static final PendingIntent g(Context context, int i, Intent intent, int i2) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, b(i2));
        cr3.e(broadcast, "getBroadcast(context, re…ddMutabilityFlags(flags))");
        return broadcast;
    }

    public static final PendingIntent h(Context context, int i, Intent intent, int i2) {
        cr3.f(context, "context");
        cr3.f(intent, "intent");
        return PendingIntent.getService(context, i, intent, b(i2));
    }
}
