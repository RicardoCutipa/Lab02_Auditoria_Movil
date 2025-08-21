package com.snaptube.ad.tracker;

import android.app.Application;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import o.a7;
import o.b7;
import o.cr3;
import o.d61;
import o.f78;
import o.j78;
import o.ke;
import o.n83;
import o.nn1;
import o.ru8;
import o.su8;
import o.v68;
import o.xg3;
import o.yg3;
import o.zd0;
/* loaded from: classes3.dex */
public final class TrackManager {
    public static final TrackManager a = new TrackManager();

    static {
        Context applicationContext = j78.a().getApplicationContext();
        cr3.d(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(f78.a);
    }

    public static final void a(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        zd0.d(d61.a(nn1.b()), null, null, new TrackManager$beginToRender$1$1(v68Var, null), 3, null);
    }

    public static final v68 c(yg3 yg3Var, yg3.a aVar) {
        v68 ru8Var;
        long j;
        long j2;
        long j3;
        cr3.f(yg3Var, "ad");
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (yg3Var instanceof xg3) {
            ru8Var = new a7(aVar, ((xg3) yg3Var).getTrackActivities());
        } else {
            ru8Var = new ru8(aVar);
        }
        n83 a2 = ke.a(GlobalConfig.getAppContext());
        int r = a2.r();
        if (r > 0) {
            j = r;
        } else {
            j = 50;
        }
        ru8Var.t(j);
        int P = a2.P();
        if (P > 0) {
            j2 = P;
        } else {
            j2 = 100;
        }
        ru8Var.y(j2);
        int z = a2.z();
        if (z > 0) {
            j3 = z;
        } else {
            j3 = 1000;
        }
        ru8Var.x(j3);
        float u = a2.u();
        if (u <= 0.0f) {
            u = 0.5f;
        }
        ru8Var.w(u);
        ru8Var.u(a2.Q());
        ru8Var.v(a2.h());
        return ru8Var;
    }

    public static final void d(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        if (v68Var instanceof ru8) {
            v68Var.s(true);
        }
    }

    public static final void e(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        if (v68Var instanceof ru8) {
            v68Var.s(true);
        }
    }

    public static final void f(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        if (v68Var instanceof ru8) {
            v68Var.s(true);
        }
    }

    public static final void g(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        if (v68Var instanceof ru8) {
            v68Var.s(true);
        }
    }

    public static final void h(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        v68Var.s(true);
    }

    public static final void i(View view, yg3 yg3Var) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(yg3Var, "ad");
        v68 trackingModel = yg3Var.getTrackingModel();
        if (trackingModel instanceof a7) {
            b7.a.b((a7) trackingModel);
        } else if (trackingModel instanceof ru8) {
            su8.a.e(view, (ru8) trackingModel);
        } else if (trackingModel == null) {
        } else {
            throw new IllegalStateException("Unknown ad tracking model type");
        }
    }

    public static final void j(yg3 yg3Var) {
        cr3.f(yg3Var, "ad");
        ProductionEnv.i("TrackerManager", "stopTracking");
        v68 trackingModel = yg3Var.getTrackingModel();
        if (trackingModel instanceof a7) {
            b7.a.c((a7) trackingModel);
        } else if (trackingModel instanceof ru8) {
            su8.a.f((ru8) trackingModel);
        } else if (trackingModel == null) {
        } else {
            throw new IllegalStateException("Unknown ad tracking model type");
        }
    }

    public static final void k(v68 v68Var) {
        long j;
        long j2;
        cr3.f(v68Var, GuardianManager.MODEL);
        n83 a2 = ke.a(GlobalConfig.getAppContext());
        int D = a2.D();
        if (D > 0) {
            j = D;
        } else {
            j = 200;
        }
        v68Var.y(j);
        int s = a2.s();
        if (s > 0) {
            j2 = s;
        } else {
            j2 = AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS;
        }
        v68Var.x(j2);
    }

    public final void b(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        zd0.d(d61.a(nn1.b()), null, null, new TrackManager$displayImpression$1(v68Var, null), 3, null);
    }

    public final void l(v68 v68Var) {
        cr3.f(v68Var, GuardianManager.MODEL);
        zd0.d(d61.a(nn1.b()), null, null, new TrackManager$viewableImpression$1(v68Var, null), 3, null);
    }
}
