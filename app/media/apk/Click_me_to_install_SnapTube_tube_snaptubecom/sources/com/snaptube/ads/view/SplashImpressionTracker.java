package com.snaptube.ads.view;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.SystemClock;
import o.cr3;
import o.d61;
import o.g6;
import o.it3;
import o.ta7;
import o.tb6;
import o.tu2;
import o.wq7;
import o.zd0;
/* loaded from: classes3.dex */
public final class SplashImpressionTracker {
    public final Context a;
    public final long b;
    public final tu2 c;
    public String d;
    public it3 e;
    public long f;
    public boolean g;
    public long h;
    public final a i;

    /* loaded from: classes3.dex */
    public static final class a extends ta7 {
        public a() {
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            cr3.f(activity, "activity");
            super.onActivityDestroyed(activity);
            if (SplashImpressionTracker.this.g(activity)) {
                SplashImpressionTracker.this.k();
            }
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            cr3.f(activity, "activity");
            super.onActivityStarted(activity);
            if (SplashImpressionTracker.this.g(activity)) {
                SplashImpressionTracker.this.i();
            }
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            cr3.f(activity, "activity");
            super.onActivityStopped(activity);
            if (SplashImpressionTracker.this.g(activity)) {
                SplashImpressionTracker.this.h();
            }
        }
    }

    public SplashImpressionTracker(Context context, long j, tu2 tu2Var) {
        cr3.f(context, "context");
        cr3.f(tu2Var, "onImpressionComplete");
        this.a = context;
        this.b = j;
        this.c = tu2Var;
        this.f = SystemClock.elapsedRealtime();
        this.i = new a();
    }

    public final boolean g(Activity activity) {
        return cr3.a(activity.getClass().getSimpleName(), this.d);
    }

    public final void h() {
        this.h += SystemClock.elapsedRealtime() - this.f;
        it3 it3Var = this.e;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }

    public final void i() {
        it3 d;
        this.f = SystemClock.elapsedRealtime();
        long d2 = tb6.d((this.b * 1000) - this.h, 0L);
        if (!this.g) {
            it3 it3Var = this.e;
            if (it3Var != null) {
                it3.a.a(it3Var, null, 1, null);
            }
            d = zd0.d(d61.b(), null, null, new SplashImpressionTracker$resumeImpressionTracking$1(d2, this, null), 3, null);
            this.e = d;
        }
    }

    public final void j() {
        String str;
        k();
        Activity d = g6.d();
        Application application = null;
        if (d != null) {
            str = d.getClass().getSimpleName();
        } else {
            str = null;
        }
        this.d = str;
        if (str != null && !wq7.A(str)) {
            Context applicationContext = this.a.getApplicationContext();
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
            }
            if (application != null) {
                application.registerActivityLifecycleCallbacks(this.i);
            }
            i();
        }
    }

    public final void k() {
        Application application;
        Context applicationContext = this.a.getApplicationContext();
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        } else {
            application = null;
        }
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.i);
        }
        it3 it3Var = this.e;
        if (it3Var != null) {
            it3.a.a(it3Var, null, 1, null);
        }
    }
}
