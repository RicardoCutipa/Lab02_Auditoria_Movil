package com.google.android.gms.measurement;

import a2.c;
import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import p1.g4;
import p1.m3;
import p1.m4;
import p1.o6;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
@TargetApi(24)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements o6 {

    /* renamed from: a  reason: collision with root package name */
    public c f449a;

    @Override // p1.o6
    public final void a(Intent intent) {
    }

    @Override // p1.o6
    @TargetApi(24)
    public final void b(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    @Override // p1.o6
    public final boolean c(int i6) {
        throw new UnsupportedOperationException();
    }

    public final c d() {
        if (this.f449a == null) {
            this.f449a = new c(this, 0);
        }
        return this.f449a;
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

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        c d2 = d();
        m3 k6 = m4.a((Context) d2.f98b, null, null).k();
        String string = jobParameters.getExtras().getString("action");
        k6.f3775o.a(string, "Local AppMeasurementJobService called. action");
        if ("com.google.android.gms.measurement.UPLOAD".equals(string)) {
            d2.a(new g4(d2, k6, jobParameters, 5, 0));
            return true;
        }
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d().e(intent);
        return true;
    }
}
