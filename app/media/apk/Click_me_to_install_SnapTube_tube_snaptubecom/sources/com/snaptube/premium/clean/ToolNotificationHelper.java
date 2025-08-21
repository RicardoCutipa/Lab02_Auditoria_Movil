package com.snaptube.premium.clean;

import com.dayuwuxian.clean.notification.BatteryLowNotification;
import com.snaptube.premium.clean.ToolNotificationHelper;
import com.snaptube.premium.notification.BatteryChargingNotification;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.concurrent.Callable;
import o.ac5;
import o.ar0;
import o.as7;
import o.bj7;
import o.cj7;
import o.co1;
import o.cr3;
import o.dd8;
import o.jb1;
import o.kv2;
import o.l31;
import o.nd5;
import o.ou6;
import o.vc5;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ToolNotificationHelper {
    public static final ToolNotificationHelper a = new ToolNotificationHelper();
    public static co1 b;
    public static co1 c;

    public static final Boolean l() {
        return Boolean.valueOf(ac5.g());
    }

    public static final nd5 m(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (nd5) vu2Var.invoke(obj);
    }

    public static final nd5 n(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (nd5) vu2Var.invoke(obj);
    }

    public static final void o(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void p(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final Boolean r() {
        if (!ac5.g()) {
            return Boolean.TRUE;
        }
        return Boolean.valueOf(ar0.a());
    }

    public static final nd5 s(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (nd5) vu2Var.invoke(obj);
    }

    public static final nd5 t(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (nd5) vu2Var.invoke(obj);
    }

    public static final void u(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void v(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void k() {
        as7.a(b);
        vc5 l = vc5.l(new Callable() { // from class: o.v48
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean l2;
                l2 = ToolNotificationHelper.l();
                return l2;
            }
        });
        final ToolNotificationHelper$scheduleNotify$2 toolNotificationHelper$scheduleNotify$2 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotify$2
            @Override // o.vu2
            public final nd5 invoke(@NotNull Boolean bool) {
                cr3.f(bool, "it");
                if (!bool.booleanValue()) {
                    return vc5.q(-1L);
                }
                return jb1.s(GlobalConfig.getAppContext()).k();
            }
        };
        vc5 h = l.h(new kv2() { // from class: o.w48
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 m;
                m = ToolNotificationHelper.m(vu2.this, obj);
                return m;
            }
        });
        final ToolNotificationHelper$scheduleNotify$3 toolNotificationHelper$scheduleNotify$3 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotify$3
            @Override // o.vu2
            public final nd5 invoke(@NotNull Long l2) {
                cr3.f(l2, "it");
                if (l2.longValue() == -1) {
                    return vc5.q(Boolean.TRUE);
                }
                if (ar0.b(l2.longValue())) {
                    return vc5.q(Boolean.TRUE);
                }
                if (ar0.a()) {
                    return vc5.q(Boolean.TRUE);
                }
                Long o2 = jb1.s(GlobalConfig.getAppContext()).o();
                cr3.e(o2, "totalLargeFileSize");
                if (ar0.c(o2.longValue())) {
                    return vc5.q(Boolean.TRUE);
                }
                if (bj7.a.a(cj7.a.g())) {
                    return vc5.q(Boolean.TRUE);
                }
                if (BatteryLowNotification.a.d()) {
                    return vc5.q(Boolean.TRUE);
                }
                if (ar0.d()) {
                    return vc5.q(Boolean.TRUE);
                }
                return vc5.q(Boolean.valueOf(ar0.e()));
            }
        };
        vc5 B = h.h(new kv2() { // from class: o.x48
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 n;
                n = ToolNotificationHelper.n(vu2.this, obj);
                return n;
            }
        }).B(ou6.c());
        final ToolNotificationHelper$scheduleNotify$4 toolNotificationHelper$scheduleNotify$4 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotify$4
            public final void invoke(Boolean bool) {
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }
        };
        l31 l31Var = new l31() { // from class: o.y48
            @Override // o.l31
            public final void accept(Object obj) {
                ToolNotificationHelper.o(vu2.this, obj);
            }
        };
        final ToolNotificationHelper$scheduleNotify$5 toolNotificationHelper$scheduleNotify$5 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotify$5
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        };
        b = B.x(l31Var, new l31() { // from class: o.z48
            @Override // o.l31
            public final void accept(Object obj) {
                ToolNotificationHelper.p(vu2.this, obj);
            }
        });
    }

    public final void q() {
        as7.a(c);
        vc5 l = vc5.l(new Callable() { // from class: o.a58
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean r;
                r = ToolNotificationHelper.r();
                return r;
            }
        });
        final ToolNotificationHelper$scheduleNotifyWithOrder$2 toolNotificationHelper$scheduleNotifyWithOrder$2 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotifyWithOrder$2
            @Override // o.vu2
            public final nd5 invoke(@NotNull Boolean bool) {
                cr3.f(bool, "it");
                if (bool.booleanValue()) {
                    return vc5.q(-1L);
                }
                return jb1.s(GlobalConfig.getAppContext()).k();
            }
        };
        vc5 h = l.h(new kv2() { // from class: o.b58
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 s;
                s = ToolNotificationHelper.s(vu2.this, obj);
                return s;
            }
        });
        final ToolNotificationHelper$scheduleNotifyWithOrder$3 toolNotificationHelper$scheduleNotifyWithOrder$3 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotifyWithOrder$3
            @Override // o.vu2
            public final nd5 invoke(@NotNull Long l2) {
                cr3.f(l2, "it");
                if (l2.longValue() == -1) {
                    return vc5.q(Boolean.TRUE);
                }
                if (ar0.b(l2.longValue())) {
                    return vc5.q(Boolean.TRUE);
                }
                if (BatteryLowNotification.a.d()) {
                    return vc5.q(Boolean.TRUE);
                }
                Long o2 = jb1.s(GlobalConfig.getAppContext()).o();
                cr3.e(o2, "totalLargeFileSize");
                if (ar0.c(o2.longValue())) {
                    return vc5.q(Boolean.TRUE);
                }
                if (bj7.a.a(cj7.a.g())) {
                    return vc5.q(Boolean.TRUE);
                }
                if (ar0.d()) {
                    return vc5.q(Boolean.TRUE);
                }
                return vc5.q(Boolean.valueOf(ar0.e()));
            }
        };
        vc5 B = h.h(new kv2() { // from class: o.c58
            @Override // o.kv2
            public final Object apply(Object obj) {
                nd5 t;
                t = ToolNotificationHelper.t(vu2.this, obj);
                return t;
            }
        }).B(ou6.c());
        final ToolNotificationHelper$scheduleNotifyWithOrder$4 toolNotificationHelper$scheduleNotifyWithOrder$4 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotifyWithOrder$4
            public final void invoke(Boolean bool) {
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return dd8.a;
            }
        };
        l31 l31Var = new l31() { // from class: o.d58
            @Override // o.l31
            public final void accept(Object obj) {
                ToolNotificationHelper.u(vu2.this, obj);
            }
        };
        final ToolNotificationHelper$scheduleNotifyWithOrder$5 toolNotificationHelper$scheduleNotifyWithOrder$5 = new vu2() { // from class: com.snaptube.premium.clean.ToolNotificationHelper$scheduleNotifyWithOrder$5
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                ProductionEnv.printStacktrace(th);
            }
        };
        c = B.x(l31Var, new l31() { // from class: o.e58
            @Override // o.l31
            public final void accept(Object obj) {
                ToolNotificationHelper.v(vu2.this, obj);
            }
        });
    }

    public final void w() {
        BatteryChargingNotification.a.e();
    }

    public final void x() {
        BatteryLowNotification.a.f();
    }
}
