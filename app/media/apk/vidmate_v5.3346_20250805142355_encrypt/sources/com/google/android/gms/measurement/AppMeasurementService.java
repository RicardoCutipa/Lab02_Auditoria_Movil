package com.google.android.gms.measurement;

import a2.c;
import android.app.Service;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import n.a;
import p1.m3;
import p1.m4;
import p1.o6;
import p1.q4;
import p1.v6;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements o6 {

    /* renamed from: a  reason: collision with root package name */
    public c f451a;

    @Override // p1.o6
    public final void a(Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = a.f2654a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray<PowerManager.WakeLock> sparseArray2 = a.f2654a;
            synchronized (sparseArray2) {
                PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            }
        }
    }

    @Override // p1.o6
    public final void b(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    @Override // p1.o6
    public final boolean c(int i6) {
        return stopSelfResult(i6);
    }

    public final c d() {
        if (this.f451a == null) {
            this.f451a = new c(this, 0);
        }
        return this.f451a;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        c d2 = d();
        if (intent == null) {
            d2.f().f3767g.b("onBind called with null intent");
            return null;
        }
        d2.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new q4(v6.a((Context) d2.f98b));
        }
        d2.f().f3770j.a(action, "onBind received unknown action");
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        d().b();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        d().d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d().m(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i6, final int i7) {
        final c d2 = d();
        final m3 k6 = m4.a((Context) d2.f98b, null, null).k();
        if (intent == null) {
            k6.f3770j.b("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        k6.f3775o.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i7), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            d2.a(new Runnable(d2, i7, k6, intent) { // from class: p1.m6

                /* renamed from: a  reason: collision with root package name */
                public final a2.c f3804a;

                /* renamed from: b  reason: collision with root package name */
                public final int f3805b;

                /* renamed from: c  reason: collision with root package name */
                public final m3 f3806c;

                /* renamed from: d  reason: collision with root package name */
                public final Intent f3807d;

                {
                    this.f3804a = d2;
                    this.f3805b = i7;
                    this.f3806c = k6;
                    this.f3807d = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    a2.c cVar = this.f3804a;
                    int i8 = this.f3805b;
                    m3 m3Var = this.f3806c;
                    Intent intent2 = this.f3807d;
                    if (((o6) ((Context) cVar.f98b)).c(i8)) {
                        m3Var.f3775o.a(Integer.valueOf(i8), "Local AppMeasurementService processed last upload request. StartId");
                        cVar.f().f3775o.b("Completed wakeful intent.");
                        ((o6) ((Context) cVar.f98b)).a(intent2);
                    }
                }
            });
            return 2;
        }
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d().e(intent);
        return true;
    }
}
