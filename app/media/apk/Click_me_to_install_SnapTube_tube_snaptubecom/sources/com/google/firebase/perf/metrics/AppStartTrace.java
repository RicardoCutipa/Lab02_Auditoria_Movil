package com.google.firebase.perf.metrics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import androidx.annotation.Keep;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.provider.FirebasePerfProvider;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Constants$TraceNames;
import com.google.firebase.perf.util.Timer;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.b98;
import o.gm2;
import o.h11;
import o.h16;
import o.oh;
import o.wt0;
/* loaded from: classes2.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks {
    public static final long r = TimeUnit.MINUTES.toMicros(1);
    public static volatile AppStartTrace s;
    public static ExecutorService t;
    public final b98 b;
    public final wt0 c;
    public final h11 d;
    public final i.b e;
    public Context f;
    public WeakReference g;
    public WeakReference h;
    public PerfSession p;
    public boolean a = false;
    public boolean i = false;
    public Timer j = null;
    public Timer k = null;
    public Timer l = null;
    public Timer m = null;
    public Timer n = null;

    /* renamed from: o  reason: collision with root package name */
    public Timer f265o = null;
    public boolean q = false;

    /* loaded from: classes2.dex */
    public static class a implements Runnable {
        public final AppStartTrace a;

        public a(AppStartTrace appStartTrace) {
            this.a = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.k == null) {
                this.a.q = true;
            }
        }
    }

    public AppStartTrace(b98 b98Var, wt0 wt0Var, h11 h11Var, ExecutorService executorService) {
        this.b = b98Var;
        this.c = wt0Var;
        this.d = h11Var;
        t = executorService;
        this.e = i.M().q("_experiment_app_start_ttid");
    }

    public static AppStartTrace h() {
        if (s != null) {
            return s;
        }
        return i(b98.k(), new wt0());
    }

    public static AppStartTrace i(b98 b98Var, wt0 wt0Var) {
        if (s == null) {
            synchronized (AppStartTrace.class) {
                try {
                    if (s == null) {
                        s = new AppStartTrace(b98Var, wt0Var, h11.g(), new ThreadPoolExecutor(0, 1, r + 10, TimeUnit.SECONDS, new LinkedBlockingQueue()));
                    }
                } finally {
                }
            }
        }
        return s;
    }

    public static Timer j() {
        long startElapsedRealtime;
        long startUptimeMillis;
        if (Build.VERSION.SDK_INT >= 24) {
            startElapsedRealtime = Process.getStartElapsedRealtime();
            startUptimeMillis = Process.getStartUptimeMillis();
            return Timer.h(startElapsedRealtime, startUptimeMillis);
        }
        return FirebasePerfProvider.getAppStartTime();
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    public Timer k() {
        return this.j;
    }

    public final boolean l() {
        if (this.f265o != null && this.n != null) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void m() {
        p(this.e);
    }

    public final /* synthetic */ void n() {
        p(this.e);
    }

    public final void o() {
        i.b p = i.M().q(Constants$TraceNames.APP_START_TRACE_NAME.toString()).o(k().f()).p(k().d(this.m));
        ArrayList arrayList = new ArrayList(3);
        arrayList.add((i) i.M().q(Constants$TraceNames.ON_CREATE_TRACE_NAME.toString()).o(k().f()).p(k().d(this.k)).build());
        i.b M = i.M();
        M.q(Constants$TraceNames.ON_START_TRACE_NAME.toString()).o(this.k.f()).p(this.k.d(this.l));
        arrayList.add((i) M.build());
        i.b M2 = i.M();
        M2.q(Constants$TraceNames.ON_RESUME_TRACE_NAME.toString()).o(this.l.f()).p(this.l.d(this.m));
        arrayList.add((i) M2.build());
        p.i(arrayList).j(this.p.a());
        this.b.C((i) p.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        if (!this.q && this.k == null) {
            this.g = new WeakReference(activity);
            this.k = this.c.a();
            if (FirebasePerfProvider.getAppStartTime().d(this.k) > r) {
                this.i = true;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (l()) {
            return;
        }
        Timer a2 = this.c.a();
        this.e.k((i) i.M().q("_experiment_onPause").o(a2.f()).p(j().d(a2)).build());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        try {
            if (!this.q && !this.i) {
                boolean h = this.d.h();
                if (h) {
                    View findViewById = activity.findViewById(16908290);
                    gm2.e(findViewById, new Runnable() { // from class: o.pr
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppStartTrace.this.q();
                        }
                    });
                    h16.a(findViewById, new Runnable() { // from class: o.qr
                        @Override // java.lang.Runnable
                        public final void run() {
                            AppStartTrace.this.r();
                        }
                    });
                }
                if (this.m != null) {
                    return;
                }
                this.h = new WeakReference(activity);
                this.m = this.c.a();
                this.j = FirebasePerfProvider.getAppStartTime();
                this.p = SessionManager.getInstance().perfSession();
                oh e = oh.e();
                e.a("onResume(): " + activity.getClass().getName() + ": " + this.j.d(this.m) + " microseconds");
                t.execute(new Runnable() { // from class: o.rr
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppStartTrace.this.o();
                    }
                });
                if (!h && this.a) {
                    t();
                }
            }
        } finally {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.q && this.l == null && !this.i) {
            this.l = this.c.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (l()) {
            return;
        }
        Timer a2 = this.c.a();
        this.e.k((i) i.M().q("_experiment_onStop").o(a2.f()).p(j().d(a2)).build());
    }

    public final void p(i.b bVar) {
        this.b.C((i) bVar.build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
    }

    public final void q() {
        if (this.n != null) {
            return;
        }
        Timer j = j();
        this.n = this.c.a();
        this.e.o(j.f()).p(j.d(this.n));
        this.e.k((i) i.M().q("_experiment_classLoadTime").o(FirebasePerfProvider.getAppStartTime().f()).p(FirebasePerfProvider.getAppStartTime().d(this.n)).build());
        i.b M = i.M();
        M.q("_experiment_uptimeMillis").o(j.f()).p(j.e(this.n));
        this.e.k((i) M.build());
        this.e.j(this.p.a());
        if (l()) {
            t.execute(new Runnable() { // from class: o.sr
                @Override // java.lang.Runnable
                public final void run() {
                    AppStartTrace.this.m();
                }
            });
            if (this.a) {
                t();
            }
        }
    }

    public final void r() {
        if (this.f265o != null) {
            return;
        }
        Timer j = j();
        this.f265o = this.c.a();
        this.e.k((i) i.M().q("_experiment_preDraw").o(j.f()).p(j.d(this.f265o)).build());
        i.b M = i.M();
        M.q("_experiment_preDraw_uptimeMillis").o(j.f()).p(j.e(this.f265o));
        this.e.k((i) M.build());
        if (l()) {
            t.execute(new Runnable() { // from class: o.tr
                @Override // java.lang.Runnable
                public final void run() {
                    AppStartTrace.this.n();
                }
            });
            if (this.a) {
                t();
            }
        }
    }

    public synchronized void s(Context context) {
        if (this.a) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.a = true;
            this.f = applicationContext;
        }
    }

    public synchronized void t() {
        if (!this.a) {
            return;
        }
        ((Application) this.f).unregisterActivityLifecycleCallbacks(this);
        this.a = false;
    }
}
