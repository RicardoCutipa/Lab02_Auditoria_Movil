package com.snaptube.premium.log;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import o.ig1;
import o.j24;
import o.jg1;
import o.x6;
/* loaded from: classes4.dex */
public class AppStartRecorder implements Application.ActivityLifecycleCallbacks, jg1 {
    public static String a;
    public static String b;
    public static String c;
    public static String d;

    public static String a() {
        return a;
    }

    public static String c() {
        return d;
    }

    public static String d() {
        return c;
    }

    public static String e() {
        return b;
    }

    public static String f(Intent intent, String str) {
        Intent intent2;
        try {
            String stringExtra = intent.getStringExtra(str);
            if (stringExtra == null && (intent2 = (Intent) intent.getParcelableExtra("intent")) != null) {
                return intent2.getStringExtra(str);
            }
            return stringExtra;
        } catch (Exception e) {
            ProductionEnv.errorLog("AppStartRecorder", e);
            return null;
        }
    }

    public static boolean g() {
        return TextUtils.equals(d, "manual_start");
    }

    public static void h(Intent intent) {
        if (intent == null) {
            a = "manual_start";
            d = "manual_start";
            return;
        }
        try {
            a = f(intent, "app_start_pos");
            d = f(intent, "app_start_pos_new");
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(a)) {
            a = "manual_start";
        }
        if (TextUtils.isEmpty(d)) {
            d = "manual_start";
        }
    }

    public static void i(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        b = f(intent, "referrer");
        c = f(intent, "full_url");
    }

    @Override // o.jg1
    public /* synthetic */ void F(j24 j24Var) {
        ig1.c(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void M(j24 j24Var) {
        ig1.d(this, j24Var);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        h(activity.getIntent());
        i(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // o.jg1
    public /* synthetic */ void onDestroy(j24 j24Var) {
        ig1.b(this, j24Var);
    }

    @Override // o.jg1
    public void onStart(j24 j24Var) {
        Activity c2;
        ig1.e(this, j24Var);
        if (Build.VERSION.SDK_INT > 23 && (c2 = x6.c()) != null) {
            h(c2.getIntent());
            i(c2);
        }
    }

    @Override // o.jg1
    public /* synthetic */ void onStop(j24 j24Var) {
        ig1.f(this, j24Var);
    }

    @Override // o.jg1
    public /* synthetic */ void u(j24 j24Var) {
        ig1.a(this, j24Var);
    }
}
