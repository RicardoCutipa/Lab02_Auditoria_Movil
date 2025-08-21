package com.google.firebase.perf;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.SessionManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.b76;
import o.b98;
import o.h11;
import o.lk2;
import o.oh;
import o.rj2;
import o.vk3;
import o.w21;
/* loaded from: classes2.dex */
public class FirebasePerformance {
    public static final oh i = oh.e();
    public final Map a = new ConcurrentHashMap();
    public final h11 b;
    public final vk3 c;
    public Boolean d;
    public final rj2 e;
    public final b76 f;
    public final lk2 g;
    public final b76 h;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface HttpMethod {
        public static final String CONNECT = "CONNECT";
        public static final String DELETE = "DELETE";
        public static final String GET = "GET";
        public static final String HEAD = "HEAD";
        public static final String OPTIONS = "OPTIONS";
        public static final String PATCH = "PATCH";
        public static final String POST = "POST";
        public static final String PUT = "PUT";
        public static final String TRACE = "TRACE";
    }

    public FirebasePerformance(rj2 rj2Var, b76 b76Var, lk2 lk2Var, b76 b76Var2, RemoteConfigManager remoteConfigManager, h11 h11Var, SessionManager sessionManager) {
        this.d = null;
        this.e = rj2Var;
        this.f = b76Var;
        this.g = lk2Var;
        this.h = b76Var2;
        if (rj2Var == null) {
            this.d = Boolean.FALSE;
            this.b = h11Var;
            this.c = new vk3(new Bundle());
            return;
        }
        b98.k().r(rj2Var, lk2Var, b76Var2);
        Context j = rj2Var.j();
        vk3 a = a(j);
        this.c = a;
        remoteConfigManager.setFirebaseRemoteConfigProvider(b76Var);
        this.b = h11Var;
        h11Var.R(a);
        h11Var.O(j);
        sessionManager.setApplicationContext(j);
        this.d = h11Var.j();
        oh ohVar = i;
        if (ohVar.h() && d()) {
            ohVar.f(String.format("Firebase Performance Monitoring is successfully initialized! In a minute, visit the Firebase console to view your data: %s", w21.b(rj2Var.m().e(), j.getPackageName())));
        }
    }

    public static vk3 a(Context context) {
        Bundle bundle;
        vk3 vk3Var;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            Log.d("isEnabled", "No perf enable meta data found " + e.getMessage());
            bundle = null;
        }
        if (bundle != null) {
            vk3Var = new vk3(bundle);
        } else {
            vk3Var = new vk3();
        }
        return vk3Var;
    }

    public static FirebasePerformance c() {
        return (FirebasePerformance) rj2.k().i(FirebasePerformance.class);
    }

    public Map b() {
        return new HashMap(this.a);
    }

    public boolean d() {
        Boolean bool = this.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return rj2.k().s();
    }

    public synchronized void e(Boolean bool) {
        try {
            rj2.k();
            if (this.b.i().booleanValue()) {
                i.f("Firebase Performance is permanently disabled");
                return;
            }
            this.b.Q(bool);
            if (bool != null) {
                this.d = bool;
            } else {
                this.d = this.b.j();
            }
            if (Boolean.TRUE.equals(this.d)) {
                i.f("Firebase Performance is Enabled");
            } else if (Boolean.FALSE.equals(this.d)) {
                i.f("Firebase Performance is Disabled");
            }
        } catch (IllegalStateException unused) {
        }
    }

    public void f(boolean z) {
        e(Boolean.valueOf(z));
    }
}
