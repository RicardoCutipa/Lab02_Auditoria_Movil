package o;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.mbridge.msdk.MBridgeConstans;
import java.util.HashSet;
import java.util.Iterator;
/* loaded from: classes4.dex */
public final class ur5 implements Application.ActivityLifecycleCallbacks {
    public static final ur5 a = new ur5();
    public static final SparseArray b = new SparseArray();
    public static final HashSet c = new HashSet();
    public static final HashSet d = new HashSet();
    public static Application e;
    public static boolean f;
    public static long g;
    public static long h;

    public static final void a(v83 v83Var) {
        cr3.f(v83Var, "iAppLifecycle");
        c.add(v83Var);
    }

    public static final void b(sd3 sd3Var) {
        cr3.f(sd3Var, "iPlayAppLifecycle");
        d.add(sd3Var);
    }

    public static final boolean d() {
        if (b.size() == 0 && f) {
            return true;
        }
        return false;
    }

    public static final boolean f(v83 v83Var) {
        cr3.f(v83Var, "iAppLifecycle");
        return c.remove(v83Var);
    }

    public static final boolean g(sd3 sd3Var) {
        cr3.f(sd3Var, "iPlayAppLifecycle");
        return d.remove(sd3Var);
    }

    public static final void j(Application application) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        ur5 ur5Var = a;
        application.registerActivityLifecycleCallbacks(ur5Var);
        ur5Var.i(application);
    }

    public final long c() {
        if (g == 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - g;
    }

    public final void e() {
        g = SystemClock.elapsedRealtime();
        Iterator it2 = d.iterator();
        cr3.e(it2, "plays.iterator()");
        while (it2.hasNext()) {
            ((sd3) it2.next()).onBackground();
        }
    }

    public final void h() {
        long j;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = g;
        if (j2 != 0) {
            j = elapsedRealtime - j2;
        } else {
            j = 0;
        }
        h = j;
        Iterator it2 = c.iterator();
        cr3.e(it2, "startingVideoPlayInfos.iterator()");
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "iterator.next()");
            ((v83) next).i();
        }
        Iterator it3 = d.iterator();
        cr3.e(it3, "plays.iterator()");
        while (it3.hasNext()) {
            ((sd3) it3.next()).onFront();
        }
        g = 0L;
        h = 0L;
    }

    public final void i(Application application) {
        cr3.f(application, "<set-?>");
        e = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        cr3.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        cr3.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        cr3.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        cr3.f(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        cr3.f(activity, "activity");
        boolean d2 = d();
        b.put(activity.hashCode(), activity.getLocalClassName());
        f = true;
        if (d2) {
            h();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        b.remove(activity.hashCode());
        if (d()) {
            e();
        }
    }
}
