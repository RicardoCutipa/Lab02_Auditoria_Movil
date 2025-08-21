package com.google.firebase.crashlytics.internal;

import android.util.Log;
/* loaded from: classes.dex */
public class Logger {
    public static final String TAG = "FirebaseCrashlytics";

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f464c = new Logger(TAG);

    /* renamed from: a  reason: collision with root package name */
    public final String f465a;

    /* renamed from: b  reason: collision with root package name */
    public int f466b = 4;

    public Logger(String str) {
        this.f465a = str;
    }

    public static Logger getLogger() {
        return f464c;
    }

    public final boolean a(int i6) {
        if (this.f466b > i6 && !Log.isLoggable(this.f465a, i6)) {
            return false;
        }
        return true;
    }

    public void d(String str, Throwable th) {
        a(3);
    }

    public void e(String str, Throwable th) {
        a(6);
    }

    public void i(String str, Throwable th) {
        a(4);
    }

    public void log(int i6, String str) {
        log(i6, str, false);
    }

    public void v(String str, Throwable th) {
        a(2);
    }

    public void w(String str, Throwable th) {
        if (a(5)) {
            Log.w(this.f465a, str, th);
        }
    }

    public void d(String str) {
        d(str, null);
    }

    public void e(String str) {
        e(str, null);
    }

    public void i(String str) {
        i(str, null);
    }

    public void log(int i6, String str, boolean z5) {
        if (z5) {
            return;
        }
        a(i6);
    }

    public void v(String str) {
        v(str, null);
    }

    public void w(String str) {
        w(str, null);
    }
}
