package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.firebase.crashlytics.internal.Logger;
import s1.h;
import s1.i;
import s1.u;
import u1.c;
/* loaded from: classes.dex */
public class DataCollectionArbiter {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f635a;

    /* renamed from: b  reason: collision with root package name */
    public final c f636b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f637c;

    /* renamed from: d  reason: collision with root package name */
    public i<Void> f638d;
    public boolean e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f639f;

    /* renamed from: g  reason: collision with root package name */
    public Boolean f640g;

    /* renamed from: h  reason: collision with root package name */
    public i<Void> f641h;

    public DataCollectionArbiter(c cVar) {
        Boolean bool;
        Object obj = new Object();
        this.f637c = obj;
        this.f638d = new i<>();
        this.e = false;
        this.f639f = false;
        this.f641h = new i<>();
        cVar.a();
        Context context = cVar.f4488a;
        this.f636b = cVar;
        SharedPreferences sharedPrefs = CommonUtils.getSharedPrefs(context);
        this.f635a = sharedPrefs;
        if (sharedPrefs.contains("firebase_crashlytics_collection_enabled")) {
            this.f639f = false;
            bool = Boolean.valueOf(sharedPrefs.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            bool = null;
        }
        this.f640g = bool == null ? a(context) : bool;
        synchronized (obj) {
            if (isAutomaticDataCollectionEnabled()) {
                this.f638d.c(null);
                this.e = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean a(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.String r0 = "firebase_crashlytics_collection_enabled"
            r1 = 0
            android.content.pm.PackageManager r2 = r5.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r2 == 0) goto L34
            java.lang.String r5 = r5.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            r3 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r5 = r2.getApplicationInfo(r5, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r5 == 0) goto L34
            android.os.Bundle r2 = r5.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r2 == 0) goto L34
            boolean r2 = r2.containsKey(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            if (r2 == 0) goto L34
            android.os.Bundle r5 = r5.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            boolean r5 = r5.getBoolean(r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2a
            goto L35
        L2a:
            r5 = move-exception
            com.google.firebase.crashlytics.internal.Logger r0 = com.google.firebase.crashlytics.internal.Logger.getLogger()
            java.lang.String r2 = "Unable to get PackageManager. Falling through"
            r0.d(r2, r5)
        L34:
            r5 = r1
        L35:
            if (r5 != 0) goto L3b
            r5 = 0
            r4.f639f = r5
            return r1
        L3b:
            r0 = 1
            r4.f639f = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r5 = r0.equals(r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.common.DataCollectionArbiter.a(android.content.Context):java.lang.Boolean");
    }

    public void grantDataCollectionPermission(boolean z5) {
        if (z5) {
            this.f641h.c(null);
            return;
        }
        throw new IllegalStateException("An invalid data collection token was used.");
    }

    public synchronized boolean isAutomaticDataCollectionEnabled() {
        boolean h6;
        String str;
        String str2;
        Boolean bool = this.f640g;
        if (bool != null) {
            h6 = bool.booleanValue();
        } else {
            h6 = this.f636b.h();
        }
        if (h6) {
            str = "ENABLED";
        } else {
            str = "DISABLED";
        }
        if (this.f640g == null) {
            str2 = "global Firebase setting";
        } else if (this.f639f) {
            str2 = "firebase_crashlytics_collection_enabled manifest flag";
        } else {
            str2 = "API";
        }
        Logger.getLogger().d(String.format("Crashlytics automatic data collection %s by %s.", str, str2));
        return h6;
    }

    public synchronized void setCrashlyticsDataCollectionEnabled(Boolean bool) {
        Boolean a6;
        if (bool != null) {
            try {
                this.f639f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            a6 = bool;
        } else {
            c cVar = this.f636b;
            cVar.a();
            a6 = a(cVar.f4488a);
        }
        this.f640g = a6;
        SharedPreferences.Editor edit = this.f635a.edit();
        if (bool != null) {
            edit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            edit.remove("firebase_crashlytics_collection_enabled");
        }
        edit.commit();
        synchronized (this.f637c) {
            if (isAutomaticDataCollectionEnabled()) {
                if (!this.e) {
                    this.f638d.c(null);
                    this.e = true;
                }
            } else if (this.e) {
                this.f638d = new i<>();
                this.e = false;
            }
        }
    }

    public h<Void> waitForAutomaticDataCollectionEnabled() {
        u<Void> uVar;
        synchronized (this.f637c) {
            uVar = this.f638d.f4360a;
        }
        return uVar;
    }

    public h<Void> waitForDataCollectionPermission() {
        return Utils.race(this.f641h.f4360a, waitForAutomaticDataCollectionEnabled());
    }
}
