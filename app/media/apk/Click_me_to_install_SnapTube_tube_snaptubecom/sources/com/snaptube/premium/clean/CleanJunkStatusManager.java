package com.snaptube.premium.clean;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.clean.CleanJunkStatusManager;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.List;
import java.util.Set;
import o.as7;
import o.au6;
import o.co1;
import o.cr3;
import o.dd8;
import o.dw0;
import o.ee5;
import o.gh3;
import o.ir0;
import o.it3;
import o.jb1;
import o.l31;
import o.ms0;
import o.nn1;
import o.ou6;
import o.oy2;
import o.vc5;
import o.vt6;
import o.vu2;
import o.wh3;
import o.xh;
import o.xp0;
import o.yh3;
import o.zd0;
import o.ze7;
import o.zi7;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.work.AppCacheScanWorker;
import snap.clean.boost.fast.security.master.work.OverallScanWorker;
/* loaded from: classes4.dex */
public final class CleanJunkStatusManager {
    public static co1 c;
    public static PhotoScanManager.a d;
    public static long e;
    public static it3 g;
    public static final CleanJunkStatusManager a = new CleanJunkStatusManager();
    public static long b = -1;
    public static final Runnable f = new Runnable() { // from class: o.vq0
        @Override // java.lang.Runnable
        public final void run() {
            CleanJunkStatusManager.w();
        }
    };
    public static String h = "default";

    /* loaded from: classes4.dex */
    public static final class a implements yh3 {
        @Override // o.yh3
        public void a() {
            CleanJunkStatusManager cleanJunkStatusManager = CleanJunkStatusManager.a;
            boolean r = cleanJunkStatusManager.r();
            ProductionEnv.debugLog("CleanJunkStatusManager", "workScanFinish in background" + r);
            if (cleanJunkStatusManager.q()) {
                CleanJunkStatusManager.e = 0L;
                ms0.d(CleanJunkStatusManager.h, CleanJunkStatusManager.e);
                CleanModule.SCAN_JUNK.saveLastBackgroundScanTime();
                xp0.d0(Boolean.FALSE);
                RxBus.d().f(1143);
                if (xp0.b.c()) {
                    cleanJunkStatusManager.x();
                    PhotoScanManager photoScanManager = PhotoScanManager.a;
                    Context appContext = GlobalConfig.getAppContext();
                    cr3.e(appContext, "getAppContext()");
                    photoScanManager.b(appContext);
                    Context appContext2 = GlobalConfig.getAppContext();
                    cr3.e(appContext2, "getAppContext()");
                    photoScanManager.c(appContext2);
                }
                CleanJunkStatusManager.t(cleanJunkStatusManager, null, 1, null);
            }
        }

        @Override // o.yh3
        public void b() {
            ProductionEnv.debugLog("CleanJunkStatusManager", "workStart in background");
            if (CleanJunkStatusManager.e == 0) {
                CleanJunkStatusManager.e = SystemClock.elapsedRealtime();
                ir0.K(CleanJunkStatusManager.h);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements wh3 {
        @Override // o.wh3
        public boolean a(String str) {
            cr3.f(str, "dir");
            return WhatsAppStatusHelper.a.l(str);
        }

        @Override // o.wh3
        public void b(Set set) {
            cr3.f(set, "dirs");
            WhatsAppStatusHelper.a.n(set);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements gh3 {
    }

    /* loaded from: classes4.dex */
    public static final class d implements PhotoScanManager.b {
        @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
        public void a() {
            zi7 zi7Var = zi7.a;
            if (zi7Var.d()) {
                vc5 B = zi7Var.f().B(ou6.c());
                cr3.e(B, "SpecialCleanManager.star…scribeOn(Schedulers.io())");
                ObservableKt.j(B, null, 1, null);
            }
            PhotoScanManager.a.s(CleanJunkStatusManager.d);
        }

        @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
        public void b() {
            PhotoScanManager.b.a.d(this);
        }

        @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
        public void c(List list) {
            PhotoScanManager.b.a.b(this, list);
        }

        @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
        public void d(List list) {
            PhotoScanManager.b.a.c(this, list);
        }

        @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
        public void e(List list) {
            PhotoScanManager.b.a.a(this, list);
        }

        @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
        public void f(GarbageType garbageType) {
            PhotoScanManager.b.a.e(this, garbageType);
        }
    }

    public static /* synthetic */ void t(CleanJunkStatusManager cleanJunkStatusManager, vu2 vu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            vu2Var = new vu2() { // from class: com.snaptube.premium.clean.CleanJunkStatusManager$refreshJunkInfo$1
                public final void invoke(long j) {
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke(((Number) obj2).longValue());
                    return dd8.a;
                }
            };
        }
        cleanJunkStatusManager.s(vu2Var);
    }

    public static final void u(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void v(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void w() {
        CleanJunkStatusManager cleanJunkStatusManager = a;
        PhoenixApplication B = PhoenixApplication.B();
        cr3.e(B, "getInstance()");
        cleanJunkStatusManager.z(B, true, "app_start");
    }

    public final long o() {
        return b;
    }

    public final void p() {
        dw0.a aVar = new dw0.a();
        ee5 E = PhoenixApplication.B().E();
        cr3.e(E, "getInstance().okHttpClient");
        ze7.a.c(aVar.b(E).d(false).f(new a()).e(new b()).c(new c()).a(), true);
        rx.c c2 = RxBus.d().c(1061, 1144, 1151, 1113);
        cr3.e(c2, "getInstance()\n          …_PERMISSION\n            )");
        ObservableKt.i(c2, new vu2() { // from class: com.snaptube.premium.clean.CleanJunkStatusManager$init$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                Runnable runnable;
                int i = dVar.a;
                if (i != 1061) {
                    if (i == 1113) {
                        Handler L = PhoenixApplication.L();
                        runnable = CleanJunkStatusManager.f;
                        L.removeCallbacks(runnable);
                        CleanJunkStatusManager cleanJunkStatusManager = CleanJunkStatusManager.a;
                        PhoenixApplication B = PhoenixApplication.B();
                        cr3.e(B, "getInstance()");
                        cleanJunkStatusManager.z(B, false, "permission_granted");
                        return;
                    } else if (i != 1144 && i != 1151) {
                        return;
                    }
                }
                CleanJunkStatusManager.t(CleanJunkStatusManager.a, null, 1, null);
            }
        });
        ProductionEnv.debugLog("CleanJunkStatusManager", "init delay 5s tryScanJunkInBackground");
        PhoenixApplication.L().postDelayed(f, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
        t(this, null, 1, null);
    }

    public final boolean q() {
        if (!AppCacheScanWorker.Companion.c() && !OverallScanWorker.Companion.c()) {
            return true;
        }
        return false;
    }

    public final boolean r() {
        if (AppCacheScanWorker.Companion.c() || OverallScanWorker.Companion.c()) {
            return true;
        }
        vt6 a2 = vt6.r.a();
        if (a2 != null && a2.w()) {
            return true;
        }
        return false;
    }

    public final void s(final vu2 vu2Var) {
        cr3.f(vu2Var, "onComplete");
        ProductionEnv.debugLog("CleanJunkStatusManager", "refreshJunkInfo start");
        co1 co1Var = c;
        if (co1Var != null) {
            as7.a(co1Var);
        }
        vc5 s = jb1.s(GlobalConfig.getAppContext()).k().B(ou6.c()).s(xh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.clean.CleanJunkStatusManager$refreshJunkInfo$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return dd8.a;
            }

            public final void invoke(long j) {
                long j2;
                long j3;
                long j4;
                CleanJunkStatusManager.b = j;
                j2 = CleanJunkStatusManager.b;
                ProductionEnv.debugLog("CleanJunkStatusManager", "refreshJunkInfo end junkSize = " + j2);
                NotificationToolBarHelper.Companion companion = NotificationToolBarHelper.a;
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                j3 = CleanJunkStatusManager.b;
                companion.v(appContext, j3);
                vu2 vu2Var3 = vu2.this;
                j4 = CleanJunkStatusManager.b;
                vu2Var3.invoke(Long.valueOf(j4));
            }
        };
        l31 l31Var = new l31() { // from class: o.wq0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanJunkStatusManager.u(vu2.this, obj);
            }
        };
        final vu2 vu2Var3 = new vu2() { // from class: com.snaptube.premium.clean.CleanJunkStatusManager$refreshJunkInfo$3
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                long j;
                ProductionEnv.throwExceptForDebugging(th);
                vu2 vu2Var4 = vu2.this;
                j = CleanJunkStatusManager.b;
                vu2Var4.invoke(Long.valueOf(j));
            }
        };
        c = s.x(l31Var, new l31() { // from class: o.xq0
            @Override // o.l31
            public final void accept(Object obj) {
                CleanJunkStatusManager.v(vu2.this, obj);
            }
        });
    }

    public final void x() {
        d dVar = new d();
        d = dVar;
        PhotoScanManager.a.y(dVar);
    }

    public final void y(Context context, boolean z) {
        ProductionEnv.d("CleanJunkStatusManager", "scanJunkInBackground  applyScanBackground --start");
        if (CleanModule.SCAN_JUNK.getLastBackgroundScanTime() <= 0) {
            z = false;
        }
        au6.a.a(context, z);
    }

    public final void z(Context context, boolean z, String str) {
        it3 d2;
        cr3.f(context, "context");
        cr3.f(str, "from");
        ProductionEnv.d("CleanJunkStatusManager", "scanJunkInBackground start judgement");
        it3 it3Var = g;
        if (it3Var == null || !it3Var.isActive()) {
            d2 = zd0.d(oy2.a, nn1.a(), null, new CleanJunkStatusManager$tryScanJunkInBackground$1(str, context, z, null), 2, null);
            g = d2;
            return;
        }
        ProductionEnv.d("CleanJunkStatusManager", "scanJunkInBackground jobJudgeScan isActive return ");
    }
}
