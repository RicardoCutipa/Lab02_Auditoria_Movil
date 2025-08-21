package p1;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicInteger;
import n1.hb;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class m4 implements y4 {
    public static volatile m4 G;
    public volatile Boolean A;
    public Boolean B;
    public Boolean C;
    public int D;
    public final long F;

    /* renamed from: a  reason: collision with root package name */
    public final Context f3776a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3777b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3778c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3779d;
    public final boolean e;

    /* renamed from: f  reason: collision with root package name */
    public final u1.a f3780f;

    /* renamed from: g  reason: collision with root package name */
    public final o7 f3781g;

    /* renamed from: h  reason: collision with root package name */
    public final w3 f3782h;

    /* renamed from: i  reason: collision with root package name */
    public final m3 f3783i;

    /* renamed from: j  reason: collision with root package name */
    public final j4 f3784j;

    /* renamed from: k  reason: collision with root package name */
    public final n6 f3785k;

    /* renamed from: l  reason: collision with root package name */
    public final c7 f3786l;

    /* renamed from: m  reason: collision with root package name */
    public final k3 f3787m;

    /* renamed from: n  reason: collision with root package name */
    public final u1.a f3788n;

    /* renamed from: o  reason: collision with root package name */
    public final y5 f3789o;

    /* renamed from: p  reason: collision with root package name */
    public final e5 f3790p;

    /* renamed from: q  reason: collision with root package name */
    public final a f3791q;

    /* renamed from: r  reason: collision with root package name */
    public final u5 f3792r;

    /* renamed from: s  reason: collision with root package name */
    public i3 f3793s;

    /* renamed from: t  reason: collision with root package name */
    public c6 f3794t;

    /* renamed from: u  reason: collision with root package name */
    public g f3795u;

    /* renamed from: v  reason: collision with root package name */
    public j3 f3796v;

    /* renamed from: w  reason: collision with root package name */
    public e4 f3797w;

    /* renamed from: y  reason: collision with root package name */
    public Boolean f3799y;

    /* renamed from: z  reason: collision with root package name */
    public long f3800z;

    /* renamed from: x  reason: collision with root package name */
    public boolean f3798x = false;
    public AtomicInteger E = new AtomicInteger(0);

    public m4(a5 a5Var) {
        long currentTimeMillis;
        Context context;
        Bundle bundle;
        boolean z5 = false;
        Context context2 = a5Var.f3431a;
        u1.a aVar = new u1.a();
        this.f3780f = aVar;
        c1.a.f355c = aVar;
        this.f3776a = context2;
        this.f3777b = a5Var.f3432b;
        this.f3778c = a5Var.f3433c;
        this.f3779d = a5Var.f3434d;
        this.e = a5Var.f3437h;
        this.A = a5Var.e;
        hb hbVar = a5Var.f3436g;
        if (hbVar != null && (bundle = hbVar.f2865g) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = hbVar.f2865g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        synchronized (n1.n1.f2957f) {
            Context applicationContext = context2.getApplicationContext();
            applicationContext = applicationContext == null ? context2 : applicationContext;
            if (n1.n1.f2958g != applicationContext) {
                n1.d1.c();
                n1.q1.b();
                synchronized (n1.i1.class) {
                    n1.i1 i1Var = n1.i1.f2868c;
                    if (i1Var != null && (context = i1Var.f2869a) != null && i1Var.f2870b != null) {
                        context.getContentResolver().unregisterContentObserver(n1.i1.f2868c.f2870b);
                    }
                    n1.i1.f2868c = null;
                }
                n1.n1.f2960i.incrementAndGet();
                n1.n1.f2958g = applicationContext;
                n1.n1.f2959h = c1.a.t(u1.a.f4468f);
            }
        }
        this.f3788n = u1.a.f4467d;
        Long l6 = a5Var.f3438i;
        if (l6 != null) {
            currentTimeMillis = l6.longValue();
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        this.F = currentTimeMillis;
        this.f3781g = new o7(this);
        w3 w3Var = new w3(this);
        w3Var.t();
        this.f3782h = w3Var;
        m3 m3Var = new m3(this);
        m3Var.t();
        this.f3783i = m3Var;
        c7 c7Var = new c7(this);
        c7Var.t();
        this.f3786l = c7Var;
        k3 k3Var = new k3(this);
        k3Var.t();
        this.f3787m = k3Var;
        this.f3791q = new a(this);
        y5 y5Var = new y5(this);
        y5Var.z();
        this.f3789o = y5Var;
        e5 e5Var = new e5(this);
        e5Var.z();
        this.f3790p = e5Var;
        n6 n6Var = new n6(this);
        n6Var.z();
        this.f3785k = n6Var;
        u5 u5Var = new u5(this);
        u5Var.t();
        this.f3792r = u5Var;
        j4 j4Var = new j4(this);
        j4Var.t();
        this.f3784j = j4Var;
        hb hbVar2 = a5Var.f3436g;
        if (hbVar2 != null && hbVar2.f2861b != 0) {
            z5 = true;
        }
        boolean z6 = !z5;
        if (context2.getApplicationContext() instanceof Application) {
            e5 n6 = n();
            if (n6.l().getApplicationContext() instanceof Application) {
                Application application = (Application) n6.l().getApplicationContext();
                if (n6.f3508d == null) {
                    n6.f3508d = new q5(n6);
                }
                if (z6) {
                    application.unregisterActivityLifecycleCallbacks(n6.f3508d);
                    application.registerActivityLifecycleCallbacks(n6.f3508d);
                    n6.k().f3775o.b("Registered activity lifecycle callback");
                }
            }
        } else {
            k().f3770j.b("Application context is not an Application");
        }
        j4Var.a(new z0.k(2, this, a5Var));
    }

    public static m4 a(Context context, hb hbVar, Long l6) {
        Bundle bundle;
        if (hbVar != null && (hbVar.e == null || hbVar.f2864f == null)) {
            hbVar = new hb(hbVar.f2860a, hbVar.f2861b, hbVar.f2862c, hbVar.f2863d, null, null, hbVar.f2865g);
        }
        a1.n.g(context);
        a1.n.g(context.getApplicationContext());
        if (G == null) {
            synchronized (m4.class) {
                if (G == null) {
                    G = new m4(new a5(context, hbVar, l6));
                }
            }
        } else if (hbVar != null && (bundle = hbVar.f2865g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            G.A = Boolean.valueOf(hbVar.f2865g.getBoolean("dataCollectionDefaultEnabled"));
        }
        return G;
    }

    public static void f(o4 o4Var) {
        if (o4Var != null) {
            if (o4Var.f3849c) {
                return;
            }
            String valueOf = String.valueOf(o4Var.getClass());
            StringBuilder sb = new StringBuilder(valueOf.length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        throw new IllegalStateException("Component not created");
    }

    public static void g(x4 x4Var) {
        if (x4Var != null) {
            if (x4Var.f4054c) {
                return;
            }
            String valueOf = String.valueOf(x4Var.getClass());
            StringBuilder sb = new StringBuilder(valueOf.length() + 27);
            sb.append("Component not initialized: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        throw new IllegalStateException("Component not created");
    }

    public final boolean b() {
        if (c() == 0) {
            return true;
        }
        return false;
    }

    public final int c() {
        i().n();
        if (this.f3781g.C()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        Boolean B = m().B();
        if (B != null) {
            if (B.booleanValue()) {
                return 0;
            }
            return 3;
        }
        o7 o7Var = this.f3781g;
        o7Var.h();
        Boolean w5 = o7Var.w("firebase_analytics_collection_enabled");
        if (w5 != null) {
            if (w5.booleanValue()) {
                return 0;
            }
            return 4;
        }
        Boolean bool2 = this.B;
        if (bool2 != null) {
            if (bool2.booleanValue()) {
                return 0;
            }
            return 5;
        } else if (z0.c.a("isMeasurementExplicitlyDisabled").f4832c) {
            return 6;
        } else {
            if (!this.f3781g.x(null, m.T) || this.A == null || this.A.booleanValue()) {
                return 0;
            }
            return 7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0031, code lost:
        if (java.lang.Math.abs(android.os.SystemClock.elapsedRealtime() - r6.f3800z) > 1000) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00bd, code lost:
        if (android.text.TextUtils.isEmpty(r0.f3649m) == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d() {
        /*
            r6 = this;
            boolean r0 = r6.f3798x
            if (r0 == 0) goto Lcd
            p1.j4 r0 = r6.i()
            r0.n()
            java.lang.Boolean r0 = r6.f3799y
            if (r0 == 0) goto L33
            long r1 = r6.f3800z
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L33
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc6
            u1.a r0 = r6.f3788n
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r2 = r6.f3800z
            long r0 = r0 - r2
            long r0 = java.lang.Math.abs(r0)
            r2 = 1000(0x3e8, double:4.94E-321)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 <= 0) goto Lc6
        L33:
            u1.a r0 = r6.f3788n
            r0.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            r6.f3800z = r0
            p1.c7 r0 = r6.o()
            java.lang.String r1 = "android.permission.INTERNET"
            boolean r0 = r0.r0(r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L7e
            p1.c7 r0 = r6.o()
            java.lang.String r3 = "android.permission.ACCESS_NETWORK_STATE"
            boolean r0 = r0.r0(r3)
            if (r0 == 0) goto L7e
            android.content.Context r0 = r6.f3776a
            g1.b r0 = g1.c.a(r0)
            boolean r0 = r0.c()
            if (r0 != 0) goto L7c
            p1.o7 r0 = r6.f3781g
            boolean r0 = r0.E()
            if (r0 != 0) goto L7c
            android.content.Context r0 = r6.f3776a
            boolean r0 = p1.f4.a(r0)
            if (r0 == 0) goto L7e
            android.content.Context r0 = r6.f3776a
            boolean r0 = p1.c7.f0(r0)
            if (r0 == 0) goto L7e
        L7c:
            r0 = 1
            goto L7f
        L7e:
            r0 = 0
        L7f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.f3799y = r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lc6
            p1.c7 r0 = r6.o()
            p1.j3 r3 = r6.t()
            r3.y()
            java.lang.String r3 = r3.f3648l
            p1.j3 r4 = r6.t()
            r4.y()
            java.lang.String r4 = r4.f3649m
            p1.j3 r5 = r6.t()
            r5.y()
            java.lang.String r5 = r5.f3650n
            boolean r0 = r0.Z(r3, r4, r5)
            if (r0 != 0) goto Lbf
            p1.j3 r0 = r6.t()
            r0.y()
            java.lang.String r0 = r0.f3649m
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lc0
        Lbf:
            r1 = 1
        Lc0:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r6.f3799y = r0
        Lc6:
            java.lang.Boolean r0 = r6.f3799y
            boolean r0 = r0.booleanValue()
            return r0
        Lcd:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "AppMeasurement is not initialized"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.m4.d():boolean");
    }

    public final o7 e() {
        return this.f3781g;
    }

    @Override // p1.y4
    public final u1.a h() {
        return this.f3780f;
    }

    @Override // p1.y4
    public final j4 i() {
        g(this.f3784j);
        return this.f3784j;
    }

    @Override // p1.y4
    public final e1.c j() {
        return this.f3788n;
    }

    @Override // p1.y4
    public final m3 k() {
        g(this.f3783i);
        return this.f3783i;
    }

    @Override // p1.y4
    public final Context l() {
        return this.f3776a;
    }

    public final w3 m() {
        w3 w3Var = this.f3782h;
        if (w3Var != null) {
            return w3Var;
        }
        throw new IllegalStateException("Component not created");
    }

    public final e5 n() {
        f(this.f3790p);
        return this.f3790p;
    }

    public final c7 o() {
        c7 c7Var = this.f3786l;
        if (c7Var != null) {
            return c7Var;
        }
        throw new IllegalStateException("Component not created");
    }

    public final k3 p() {
        k3 k3Var = this.f3787m;
        if (k3Var != null) {
            return k3Var;
        }
        throw new IllegalStateException("Component not created");
    }

    public final y5 q() {
        f(this.f3789o);
        return this.f3789o;
    }

    public final c6 r() {
        f(this.f3794t);
        return this.f3794t;
    }

    public final g s() {
        g(this.f3795u);
        return this.f3795u;
    }

    public final j3 t() {
        f(this.f3796v);
        return this.f3796v;
    }

    public final a u() {
        a aVar = this.f3791q;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Component not created");
    }
}
