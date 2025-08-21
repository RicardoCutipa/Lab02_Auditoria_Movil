package com.snaptube.ads;

import android.app.Activity;
import android.util.ArrayMap;
import android.view.View;
import com.snaptube.ads.SplashScreenWrapper;
import com.snaptube.util.ProductionEnv;
import java.util.Map;
import o.cr3;
import o.i14;
import o.ma8;
import o.nk7;
/* loaded from: classes3.dex */
public final class SplashScreenWrapper {
    public static final SplashScreenWrapper a = new SplashScreenWrapper();
    public static final i14 b = kotlin.b.b(SplashScreenWrapper$keepOnScreenCondition$2.INSTANCE);
    public static boolean c = true;
    public static final Map d = new ArrayMap();

    public static final boolean f() {
        return false;
    }

    public final void c() {
        for (Map.Entry entry : d.entrySet()) {
            a.e((Activity) entry.getKey(), (nk7) entry.getValue());
        }
        d.clear();
    }

    public final void d(Activity activity) {
        Object obj = null;
        for (Map.Entry entry : d.entrySet()) {
            if (cr3.a(entry.getKey(), activity)) {
                obj = entry.getValue();
            }
        }
        nk7 nk7Var = (nk7) obj;
        if (nk7Var != null) {
            a.e(activity, nk7Var);
            nk7 nk7Var2 = (nk7) ma8.d(d).remove(activity);
        }
    }

    public final void e(Activity activity, nk7 nk7Var) {
        View view;
        if (nk7Var != null) {
            if (activity != null) {
                view = activity.findViewById(16908290);
            } else {
                view = null;
            }
            if (view != null && view.getViewTreeObserver() != null) {
                nk7Var.c(new nk7.d() { // from class: o.vk7
                    @Override // o.nk7.d
                    public final boolean a() {
                        boolean f;
                        f = SplashScreenWrapper.f();
                        return f;
                    }
                });
            }
        }
    }

    public final nk7.d g() {
        return (nk7.d) b.getValue();
    }

    public final void h(Activity activity) {
        cr3.f(activity, "activity");
        if (!c) {
            c();
            return;
        }
        Map map = d;
        if (map.get(activity) != null) {
            return;
        }
        nk7 a2 = nk7.b.a(activity);
        a2.c(g());
        map.put(activity, a2);
    }

    public final void i(boolean z, String str) {
        cr3.f(str, "message");
        ProductionEnv.debugLog("SplashScreenWrapper", "shouldKeepOnScreen=" + z + " " + str);
        if (c == z) {
            return;
        }
        c = z;
        if (!z) {
            c();
        }
    }
}
