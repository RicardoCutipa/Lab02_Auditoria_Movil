package o;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes4.dex */
public final class lp2 implements Application.ActivityLifecycleCallbacks {
    public static final a f = new a(null);
    public static volatile lp2 g;
    public final String a;
    public int b;
    public long c;
    public final CopyOnWriteArrayList d;
    public boolean e;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final lp2 a(Context context) {
            cr3.f(context, "context");
            if (lp2.g == null) {
                synchronized (this) {
                    try {
                        if (lp2.g == null) {
                            Context applicationContext = context.getApplicationContext();
                            cr3.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
                            lp2.g = new lp2((Application) applicationContext, null);
                        }
                        dd8 dd8Var = dd8.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            lp2 lp2Var = lp2.g;
            cr3.c(lp2Var);
            return lp2Var;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a();

        void b();
    }

    public /* synthetic */ lp2(Application application, nf1 nf1Var) {
        this(application);
    }

    public static final void h(lp2 lp2Var) {
        cr3.f(lp2Var, "this$0");
        if (lp2Var.e()) {
            ProductionEnv.debugLog(lp2Var.a, "switch to background");
            Iterator it2 = lp2Var.d.iterator();
            while (it2.hasNext()) {
                try {
                    ((b) it2.next()).b();
                } catch (Exception e) {
                    ProductionEnv.errorLog(lp2Var.a, "onAppBackground", e);
                }
            }
        }
    }

    public final void d(b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d.add(bVar);
    }

    public final boolean e() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.e;
    }

    public final boolean g() {
        if (this.b > 0) {
            return true;
        }
        return false;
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
        if (activity instanceof ExploreActivity) {
            this.e = true;
        }
        int i = this.b + 1;
        this.b = i;
        if (i == 1 && SystemClock.elapsedRealtime() - this.c > 500) {
            ProductionEnv.debugLog(this.a, "switch to foreground");
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                try {
                    ((b) it2.next()).a();
                } catch (Exception e) {
                    ProductionEnv.errorLog(this.a, "onAppForeground", e);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        if (activity instanceof ExploreActivity) {
            this.e = false;
        }
        int i = this.b - 1;
        this.b = i;
        if (i == 0) {
            this.c = SystemClock.elapsedRealtime();
            q18.a.postDelayed(new Runnable() { // from class: o.kp2
                @Override // java.lang.Runnable
                public final void run() {
                    lp2.h(lp2.this);
                }
            }, 500L);
        }
    }

    public lp2(Application application) {
        this.a = "ForegroundDetector";
        this.d = new CopyOnWriteArrayList();
        application.registerActivityLifecycleCallbacks(this);
    }
}
