package o;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.ClipMonitor.ClipMonitorService;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.playback.window.WindowPlayerHelper;
import com.wandoujia.base.utils.RxBus;
import java.util.Iterator;
import java.util.LinkedList;
/* loaded from: classes4.dex */
public final class cp implements Application.ActivityLifecycleCallbacks {
    public static boolean c;
    public static String d;
    public static long e;
    public static long f;
    public static int h;
    public static final cp a = new cp();
    public static final SparseArray b = new SparseArray();
    public static final LinkedList g = new LinkedList();

    public static final void h(Application application) {
        cr3.f(application, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        application.registerActivityLifecycleCallbacks(a);
    }

    public final void a(a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        LinkedList linkedList = g;
        if (!linkedList.contains(aVar)) {
            linkedList.add(aVar);
        }
    }

    public final int b() {
        return b.size();
    }

    public final int c() {
        return h;
    }

    public final boolean d() {
        if (b.size() == 0 && c) {
            return true;
        }
        return false;
    }

    public final void e(Activity activity) {
        e = System.currentTimeMillis();
        Iterator it2 = g.iterator();
        cr3.e(it2, "mBackgroundStateListeners.iterator()");
        while (it2.hasNext()) {
            Object next = it2.next();
            cr3.e(next, "iterator.next()");
            a aVar = (a) next;
            aVar.b(true);
            aVar.c(true, activity);
            if (aVar.a()) {
                it2.remove();
            }
        }
        if (Config.e3()) {
            ClipMonitorService.j(activity);
        }
    }

    public final void f(a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        g.remove(aVar);
    }

    public final void g(Activity activity) {
        long j;
        if (e != 0) {
            j = System.currentTimeMillis() - e;
        } else {
            j = 0;
        }
        f = j;
        Iterator it2 = g.iterator();
        while (it2.hasNext()) {
            a aVar = (a) it2.next();
            aVar.b(false);
            aVar.c(false, activity);
        }
        Config.O2();
        RxBus.d().i(new RxBus.d(1100, Long.valueOf(f)));
        k31.B(true);
        e = 0L;
        f = 0L;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        rz3.g(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        cr3.f(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        cr3.f(activity, "activity");
        WindowPlayerHelper.b(activity);
        lr.a.g();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        cr3.f(activity, "activity");
        WindowPlayerHelper.c(activity);
        d = activity.getClass().getSimpleName();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        cr3.f(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        cr3.f(activity, "activity");
        if (d()) {
            g(activity);
        }
        b.put(activity.hashCode(), activity.getLocalClassName());
        c = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        b.remove(activity.hashCode());
        if (d()) {
            h++;
            e(activity);
        }
        lr.a.g();
    }

    /* loaded from: classes4.dex */
    public static class a {
        public final boolean a;

        public a(boolean z) {
            this.a = z;
        }

        public final boolean a() {
            return this.a;
        }

        public void c(boolean z, Activity activity) {
            cr3.f(activity, "activity");
        }

        public void b(boolean z) {
        }
    }
}
