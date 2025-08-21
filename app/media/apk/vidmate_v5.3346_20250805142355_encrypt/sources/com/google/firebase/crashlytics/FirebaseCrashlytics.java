package com.google.firebase.crashlytics;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import s1.h;
import u1.c;
/* loaded from: classes.dex */
public class FirebaseCrashlytics {

    /* renamed from: a  reason: collision with root package name */
    public final CrashlyticsCore f463a;

    public FirebaseCrashlytics(CrashlyticsCore crashlyticsCore) {
        this.f463a = crashlyticsCore;
    }

    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) c.c().b(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    public h<Boolean> checkForUnsentReports() {
        return this.f463a.checkForUnsentReports();
    }

    public void deleteUnsentReports() {
        this.f463a.deleteUnsentReports();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f463a.didCrashOnPreviousExecution();
    }

    public void log(String str) {
        this.f463a.log(str);
    }

    public void recordException(Throwable th) {
        if (th == null) {
            Logger.getLogger().w("Crashlytics is ignoring a request to log a null exception.");
        } else {
            this.f463a.logException(th);
        }
    }

    public void sendUnsentReports() {
        this.f463a.sendUnsentReports();
    }

    public void setCrashlyticsCollectionEnabled(boolean z5) {
        this.f463a.setCrashlyticsCollectionEnabled(Boolean.valueOf(z5));
    }

    public void setCustomKey(String str, boolean z5) {
        this.f463a.setCustomKey(str, Boolean.toString(z5));
    }

    public void setUserId(String str) {
        this.f463a.setUserId(str);
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f463a.setCrashlyticsCollectionEnabled(bool);
    }

    public void setCustomKey(String str, double d2) {
        this.f463a.setCustomKey(str, Double.toString(d2));
    }

    public void setCustomKey(String str, float f6) {
        this.f463a.setCustomKey(str, Float.toString(f6));
    }

    public void setCustomKey(String str, int i6) {
        this.f463a.setCustomKey(str, Integer.toString(i6));
    }

    public void setCustomKey(String str, long j6) {
        this.f463a.setCustomKey(str, Long.toString(j6));
    }

    public void setCustomKey(String str, String str2) {
        this.f463a.setCustomKey(str, str2);
    }
}
