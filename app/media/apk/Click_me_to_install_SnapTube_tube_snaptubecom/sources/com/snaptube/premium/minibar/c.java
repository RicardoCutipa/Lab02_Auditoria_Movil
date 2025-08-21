package com.snaptube.premium.minibar;

import android.app.Activity;
import android.support.v4.media.MediaMetadataCompat;
import android.view.View;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.preview.bar.MusicBarFragment;
import com.wandoujia.base.utils.RxBus;
import java.util.concurrent.CopyOnWriteArrayList;
import o.cr3;
import o.qt4;
import o.sh5;
import o.ta7;
import o.tc3;
import o.uc3;
import o.zr5;
/* loaded from: classes4.dex */
public final class c {
    public static final c a = new c();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static boolean c;

    /* loaded from: classes4.dex */
    public static final class a extends ta7 {
        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            cr3.f(activity, "activity");
            b a = b.j.a(activity);
            if (a.D()) {
                a.i();
            }
            super.onActivityDestroyed(activity);
        }

        @Override // o.ta7, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            cr3.f(activity, "activity");
            if (!(activity instanceof uc3)) {
                c.a.i(activity);
            }
        }
    }

    static {
        PhoenixApplication.B().registerActivityLifecycleCallbacks(new a());
    }

    public static /* synthetic */ void A(c cVar, Activity activity, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        cVar.z(activity, f, z);
    }

    public static /* synthetic */ void d(c cVar, Activity activity, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        cVar.c(activity, f);
    }

    public static final tc3 h(Activity activity) {
        if (com.snaptube.premium.minibar.a.b.B()) {
            a.u(false);
        }
        return b.j.a(activity);
    }

    public static final void k() {
        com.snaptube.premium.minibar.a.b.f();
    }

    public static /* synthetic */ void v(c cVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        cVar.u(z);
    }

    public final void B(zr5 zr5Var) {
        cr3.f(zr5Var, "callback");
        b.remove(zr5Var);
    }

    public final void C(sh5 sh5Var) {
        cr3.f(sh5Var, "nextMedia");
        for (zr5 zr5Var : b) {
            zr5Var.d(sh5Var);
        }
    }

    public final void a(int i) {
        Config.g5(Config.Y0() + i);
    }

    public final void b(Activity activity) {
        d(this, activity, 0.0f, 2, null);
    }

    public final void c(Activity activity, float f) {
        if (activity != null) {
            Boolean U3 = Config.U3();
            cr3.e(U3, "isMiniBarShowLastTime()");
            if (U3.booleanValue() && !Config.T3()) {
                a.z(activity, f, false);
            }
        }
    }

    public final void e(Activity activity) {
        h(activity).c();
    }

    public final View f(Activity activity) {
        return h(activity).d();
    }

    public final View g(View view) {
        cr3.f(view, "floatView");
        if (view instanceof FloatBarView) {
            return ((FloatBarView) view).getIvCover();
        }
        return null;
    }

    public final void i(Activity activity) {
        if (activity != null) {
            h(activity).f();
        }
    }

    public final void j(Activity activity) {
        if (activity != null) {
            h(activity).f();
            RxBus.d().f(1239);
        }
    }

    public final void l(Activity activity) {
        if (Config.w3()) {
            i(activity);
        }
    }

    public final boolean m() {
        return c;
    }

    public final boolean n(Activity activity) {
        return h(activity).g();
    }

    public final void o() {
        for (zr5 zr5Var : b) {
            zr5Var.a();
        }
    }

    public final void p() {
        for (zr5 zr5Var : b) {
            zr5Var.onConnected();
        }
    }

    public final void q(MediaMetadataCompat mediaMetadataCompat) {
        if (mediaMetadataCompat != null) {
            for (zr5 zr5Var : b) {
                zr5Var.onMetadataChanged(mediaMetadataCompat);
            }
        }
    }

    public final void r() {
        for (zr5 zr5Var : b) {
            zr5Var.onPause();
        }
    }

    public final void s(float f) {
        for (zr5 zr5Var : b) {
            zr5Var.c(f);
        }
    }

    public final void t(zr5 zr5Var) {
        cr3.f(zr5Var, "callback");
        b.add(zr5Var);
    }

    public final void u(boolean z) {
        for (zr5 zr5Var : b) {
            zr5Var.b(z);
        }
        c = false;
        if (z) {
            OnlineMusicPlaybackController.a.F();
            Config.y5(true);
            Config.h6(false);
        }
    }

    public final void w(Activity activity) {
        if (activity != null) {
            h(activity).k();
        }
    }

    public final void x(Activity activity) {
        A(this, activity, 0.0f, false, 6, null);
    }

    public final void y(Activity activity, float f) {
        A(this, activity, f, false, 4, null);
    }

    public final void z(Activity activity, float f, boolean z) {
        if (activity != null) {
            tc3 h = h(activity);
            if (!h.h() && !OnlinePlaylistFragment.B.d(activity)) {
                if (f == 0.0f) {
                    f = qt4.d(activity);
                }
                h.j(f + MusicBarFragment.s.a());
                h.a(activity);
                if (z) {
                    a.l(activity);
                } else {
                    Config.y5(false);
                }
                OnlineMusicPlaybackController.a.q();
                Config.h6(true);
                Config.g6(false);
                Config.c6(true);
                MiniBarReportUtilsKt.m();
                c = true;
            }
        }
    }
}
