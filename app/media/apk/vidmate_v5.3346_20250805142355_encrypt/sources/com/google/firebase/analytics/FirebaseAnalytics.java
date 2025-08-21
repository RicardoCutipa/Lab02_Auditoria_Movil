package com.google.firebase.analytics;

import a1.n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import j2.r;
import n1.d;
import n1.jb;
import p1.m4;
import p1.r5;
import u1.c;
import x1.a;
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.4.0 */
/* loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* renamed from: d  reason: collision with root package name */
    public static volatile FirebaseAnalytics f459d;

    /* renamed from: a  reason: collision with root package name */
    public final m4 f460a;

    /* renamed from: b  reason: collision with root package name */
    public final jb f461b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f462c;

    public FirebaseAnalytics(m4 m4Var) {
        n.g(m4Var);
        this.f460a = m4Var;
        this.f461b = null;
        this.f462c = false;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f459d == null) {
            synchronized (FirebaseAnalytics.class) {
                if (f459d == null) {
                    if (jb.d(context)) {
                        f459d = new FirebaseAnalytics(jb.a(context, null));
                    } else {
                        f459d = new FirebaseAnalytics(m4.a(context, null, null));
                    }
                }
            }
        }
        return f459d;
    }

    @Keep
    public static r5 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        jb a6;
        if (!jb.d(context) || (a6 = jb.a(context, bundle)) == null) {
            return null;
        }
        return new a(a6);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        r rVar = FirebaseInstanceId.f985j;
        return FirebaseInstanceId.getInstance(c.c()).a();
    }

    @Keep
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        if (this.f462c) {
            jb jbVar = this.f461b;
            jbVar.getClass();
            jbVar.c(new d(jbVar, activity, str, str2));
        } else if (!u1.a.O()) {
            this.f460a.k().f3770j.b("setCurrentScreen must be called from the main thread");
        } else {
            this.f460a.q().D(activity, str, str2);
        }
    }

    public FirebaseAnalytics(jb jbVar) {
        n.g(jbVar);
        this.f460a = null;
        this.f461b = jbVar;
        this.f462c = true;
    }
}
