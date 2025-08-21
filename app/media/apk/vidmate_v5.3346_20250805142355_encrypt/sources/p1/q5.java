package p1;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.boost_multidex.Constants;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
@TargetApi(Constants.MIN_SDK_VERSION)
/* loaded from: classes.dex */
public final class q5 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e5 f3886a;

    public q5(e5 e5Var) {
        this.f3886a = e5Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String str;
        boolean z5;
        try {
            this.f3886a.k().f3775o.b("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent == null) {
                return;
            }
            Uri data = intent.getData();
            if (data != null && data.isHierarchical()) {
                this.f3886a.p();
                if (c7.T(intent)) {
                    str = "gs";
                } else {
                    str = "auto";
                }
                String str2 = str;
                String queryParameter = data.getQueryParameter("referrer");
                if (bundle == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f3886a.i().a(new s5(this, z5, data, str2, queryParameter));
            }
        } catch (Exception e) {
            this.f3886a.k().f3767g.a(e, "Throwable caught in onActivityCreated");
        } finally {
            this.f3886a.v().C(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        y5 v5 = this.f3886a.v();
        if (v5.r().D().booleanValue()) {
            v5.f4068g.remove(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        y5 v5 = this.f3886a.v();
        if (v5.r().D().booleanValue()) {
            z5 I = v5.I(activity);
            v5.f4067f = v5.e;
            v5.e = null;
            ((u1.a) v5.j()).getClass();
            v5.i().a(new t0(v5, I, SystemClock.elapsedRealtime(), 1));
        }
        n6 x5 = this.f3886a.x();
        ((u1.a) x5.j()).getClass();
        x5.i().a(new v2(x5, SystemClock.elapsedRealtime(), 1));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        n6 x5 = this.f3886a.x();
        ((u1.a) x5.j()).getClass();
        x5.i().a(new l5(x5, SystemClock.elapsedRealtime(), 1));
        y5 v5 = this.f3886a.v();
        if (v5.r().D().booleanValue()) {
            v5.E(activity, v5.I(activity), false);
            a u5 = ((m4) v5.f98b).u();
            ((u1.a) u5.j()).getClass();
            u5.i().a(new v2(u5, SystemClock.elapsedRealtime(), 0));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        z5 z5Var;
        y5 v5 = this.f3886a.v();
        if (v5.r().D().booleanValue() && bundle != null && (z5Var = (z5) v5.f4068g.get(activity)) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", z5Var.f4086c);
            bundle2.putString("name", z5Var.f4084a);
            bundle2.putString("referrer_name", z5Var.f4085b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
