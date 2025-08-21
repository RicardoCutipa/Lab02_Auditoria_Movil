package p1;

import java.math.BigDecimal;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class l7 extends m7 {

    /* renamed from: g  reason: collision with root package name */
    public n1.f0 f3709g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ f7 f3710h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(f7 f7Var, String str, int i6, n1.f0 f0Var) {
        super(str, i6);
        this.f3710h = f7Var;
        this.f3709g = f0Var;
    }

    @Override // p1.m7
    public final int a() {
        return this.f3709g.w();
    }

    @Override // p1.m7
    public final boolean e() {
        return true;
    }

    @Override // p1.m7
    public final boolean f() {
        return false;
    }

    public final boolean g(Long l6, Long l7, n1.y0 y0Var, boolean z5) {
        boolean z6;
        boolean z7;
        Object obj;
        n1.n7.b();
        if (this.f3710h.r().x(this.f3808a, m.f3719e0)) {
            z6 = true;
        } else {
            z6 = false;
        }
        boolean z8 = this.f3709g.z();
        boolean A = this.f3709g.A();
        boolean C = this.f3709g.C();
        if (!z8 && !A && !C) {
            z7 = false;
        } else {
            z7 = true;
        }
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (z5 && !z7) {
            o3 o3Var = this.f3710h.k().f3775o;
            Integer valueOf = Integer.valueOf(this.f3809b);
            if (this.f3709g.v()) {
                num = Integer.valueOf(this.f3709g.w());
            }
            o3Var.c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
            return true;
        }
        n1.d0 y5 = this.f3709g.y();
        boolean A2 = y5.A();
        if (y0Var.H()) {
            if (!y5.x()) {
                this.f3710h.k().f3770j.a(this.f3710h.o().B(y0Var.D()), "No number filter for long property. property");
            } else {
                long I = y0Var.I();
                try {
                    bool4 = m7.d(new BigDecimal(I), y5.y(), 0.0d);
                } catch (NumberFormatException unused) {
                }
                bool = m7.b(bool4, A2);
            }
        } else if (y0Var.J()) {
            if (!y5.x()) {
                this.f3710h.k().f3770j.a(this.f3710h.o().B(y0Var.D()), "No number filter for double property. property");
            } else {
                double K = y0Var.K();
                try {
                    bool3 = m7.d(new BigDecimal(K), y5.y(), Math.ulp(K));
                } catch (NumberFormatException unused2) {
                }
                bool = m7.b(bool3, A2);
            }
        } else if (y0Var.F()) {
            if (!y5.v()) {
                if (!y5.x()) {
                    this.f3710h.k().f3770j.a(this.f3710h.o().B(y0Var.D()), "No string or number filter defined. property");
                } else if (z6.Q(y0Var.G())) {
                    String G = y0Var.G();
                    n1.e0 y6 = y5.y();
                    if (z6.Q(G)) {
                        try {
                            bool2 = m7.d(new BigDecimal(G), y6, 0.0d);
                        } catch (NumberFormatException unused3) {
                        }
                    }
                    bool = m7.b(bool2, A2);
                } else {
                    this.f3710h.k().f3770j.c("Invalid user property value for Numeric number filter. property, value", this.f3710h.o().B(y0Var.D()), y0Var.G());
                }
            } else {
                bool = m7.b(m7.c(y0Var.G(), y5.w(), this.f3710h.k()), A2);
            }
        } else {
            this.f3710h.k().f3770j.a(this.f3710h.o().B(y0Var.D()), "User property has no value, property");
        }
        o3 o3Var2 = this.f3710h.k().f3775o;
        if (bool == null) {
            obj = "null";
        } else {
            obj = bool;
        }
        o3Var2.a(obj, "Property filter result");
        if (bool == null) {
            return false;
        }
        this.f3810c = Boolean.TRUE;
        if (C && !bool.booleanValue()) {
            return true;
        }
        if (!z5 || this.f3709g.z()) {
            this.f3811d = bool;
        }
        if (bool.booleanValue() && z7 && y0Var.x()) {
            long z9 = y0Var.z();
            if (l6 != null) {
                z9 = l6.longValue();
            }
            if (z6 && this.f3709g.z() && !this.f3709g.A() && l7 != null) {
                z9 = l7.longValue();
            }
            if (this.f3709g.A()) {
                this.f3812f = Long.valueOf(z9);
            } else {
                this.e = Long.valueOf(z9);
            }
        }
        return true;
    }
}
