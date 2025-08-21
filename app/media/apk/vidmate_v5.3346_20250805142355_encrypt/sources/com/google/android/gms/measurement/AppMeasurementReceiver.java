package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import n.a;
import p1.f4;
import p1.i4;
import p1.m3;
import p1.m4;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends a implements i4 {

    /* renamed from: c  reason: collision with root package name */
    public f4 f450c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f450c == null) {
            this.f450c = new f4(this);
        }
        f4 f4Var = this.f450c;
        f4Var.getClass();
        m3 k6 = m4.a(context, null, null).k();
        if (intent == null) {
            k6.f3770j.b("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        k6.f3775o.a(action, "Local receiver got");
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            k6.f3775o.b("Starting wakeful intent.");
            ((AppMeasurementReceiver) f4Var.f3552a).getClass();
            SparseArray<PowerManager.WakeLock> sparseArray = a.f2654a;
            synchronized (sparseArray) {
                int i6 = a.f2655b;
                int i7 = i6 + 1;
                a.f2655b = i7;
                if (i7 <= 0) {
                    a.f2655b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i6);
                ComponentName startService = context.startService(className);
                if (startService != null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                    newWakeLock.setReferenceCounted(false);
                    newWakeLock.acquire(60000L);
                    sparseArray.put(i6, newWakeLock);
                }
            }
        } else if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            k6.f3770j.b("Install Referrer Broadcasts are deprecated");
        }
    }
}
