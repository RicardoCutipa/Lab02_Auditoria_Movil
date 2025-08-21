package o;

import kotlinx.serialization.json.JsonElementSerializer;
import kotlinx.serialization.json.internal.WriteMode;
import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
/* loaded from: classes5.dex */
public final class up7 extends i0 implements ev3 {
    public final fz0 a;
    public final nu3 b;
    public final WriteMode c;
    public final ev3[] d;
    public final e47 e;
    public final ru3 f;
    public boolean g;
    public String h;

    /* loaded from: classes5.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WriteMode.values().length];
            try {
                iArr[WriteMode.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WriteMode.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WriteMode.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public up7(fz0 fz0Var, nu3 nu3Var, WriteMode writeMode, ev3[] ev3VarArr) {
        cr3.f(fz0Var, "composer");
        cr3.f(nu3Var, "json");
        cr3.f(writeMode, SnaptubeNetworkAdapter.MODE);
        this.a = fz0Var;
        this.b = nu3Var;
        this.c = writeMode;
        this.d = ev3VarArr;
        this.e = d().a();
        this.f = d().e();
        int ordinal = writeMode.ordinal();
        if (ev3VarArr != null) {
            ev3 ev3Var = ev3VarArr[ordinal];
            if (ev3Var == null && ev3Var == this) {
                return;
            }
            ev3VarArr[ordinal] = this;
        }
    }

    @Override // o.ev3
    public void B(kotlinx.serialization.json.b bVar) {
        cr3.f(bVar, "element");
        n(JsonElementSerializer.a, bVar);
    }

    @Override // o.i0, o.g32
    public void C(int i) {
        if (this.g) {
            G(String.valueOf(i));
        } else {
            this.a.h(i);
        }
    }

    @Override // o.i0, o.g32
    public void G(String str) {
        cr3.f(str, "value");
        this.a.m(str);
    }

    @Override // o.i0
    public boolean H(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        int i2 = a.a[this.c.ordinal()];
        if (i2 != 1) {
            boolean z = false;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (!this.a.a()) {
                        this.a.e(',');
                    }
                    this.a.c();
                    G(j37Var.f(i));
                    this.a.e(':');
                    this.a.o();
                } else {
                    if (i == 0) {
                        this.g = true;
                    }
                    if (i == 1) {
                        this.a.e(',');
                        this.a.o();
                        this.g = false;
                    }
                }
            } else if (!this.a.a()) {
                if (i % 2 == 0) {
                    this.a.e(',');
                    this.a.c();
                    z = true;
                } else {
                    this.a.e(':');
                    this.a.o();
                }
                this.g = z;
            } else {
                this.g = true;
                this.a.c();
            }
        } else {
            if (!this.a.a()) {
                this.a.e(',');
            }
            this.a.c();
        }
        return true;
    }

    public final fz0 K() {
        fz0 fz0Var = this.a;
        if (!(fz0Var instanceof mz0)) {
            return new mz0(fz0Var.a, this.g);
        }
        return fz0Var;
    }

    public final void L(j37 j37Var) {
        this.a.c();
        String str = this.h;
        cr3.c(str);
        G(str);
        this.a.e(':');
        this.a.o();
        G(j37Var.i());
    }

    @Override // o.g32
    public e47 a() {
        return this.e;
    }

    @Override // o.i0, o.g32
    public sz0 b(j37 j37Var) {
        ev3 ev3Var;
        cr3.f(j37Var, "descriptor");
        WriteMode b = g69.b(d(), j37Var);
        char c = b.begin;
        if (c != 0) {
            this.a.e(c);
            this.a.b();
        }
        if (this.h != null) {
            L(j37Var);
            this.h = null;
        }
        if (this.c == b) {
            return this;
        }
        ev3[] ev3VarArr = this.d;
        if (ev3VarArr == null || (ev3Var = ev3VarArr[b.ordinal()]) == null) {
            return new up7(this.a, d(), b, this.d);
        }
        return ev3Var;
    }

    @Override // o.i0, o.sz0
    public void c(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        if (this.c.end != 0) {
            this.a.p();
            this.a.c();
            this.a.e(this.c.end);
        }
    }

    @Override // o.ev3
    public nu3 d() {
        return this.b;
    }

    @Override // o.i0, o.g32
    public void g(double d) {
        if (this.g) {
            G(String.valueOf(d));
        } else {
            this.a.f(d);
        }
        if (!this.f.a()) {
            if (Double.isInfinite(d) || Double.isNaN(d)) {
                throw fv3.b(Double.valueOf(d), this.a.a.toString());
            }
        }
    }

    @Override // o.i0, o.g32
    public void h(byte b) {
        if (this.g) {
            G(String.valueOf((int) b));
        } else {
            this.a.d(b);
        }
    }

    @Override // o.i0, o.g32
    public void m(j37 j37Var, int i) {
        cr3.f(j37Var, "enumDescriptor");
        G(j37Var.f(i));
    }

    @Override // o.i0, o.g32
    public void n(t37 t37Var, Object obj) {
        cr3.f(t37Var, "serializer");
        if ((t37Var instanceof f1) && !d().e().k()) {
            f1 f1Var = (f1) t37Var;
            String c = yz5.c(t37Var.getDescriptor(), d());
            cr3.d(obj, "null cannot be cast to non-null type kotlin.Any");
            t37 b = zz5.b(f1Var, this, obj);
            yz5.f(f1Var, b, c);
            yz5.b(b.getDescriptor().d());
            this.h = c;
            b.serialize(this, obj);
            return;
        }
        t37Var.serialize(this, obj);
    }

    @Override // o.i0, o.g32
    public void q(long j) {
        if (this.g) {
            G(String.valueOf(j));
        } else {
            this.a.i(j);
        }
    }

    @Override // o.i0, o.sz0
    public boolean r(j37 j37Var, int i) {
        cr3.f(j37Var, "descriptor");
        return this.f.e();
    }

    @Override // o.i0, o.g32
    public void s() {
        this.a.j("null");
    }

    @Override // o.i0, o.g32
    public g32 t(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        if (vp7.a(j37Var)) {
            return new up7(K(), d(), this.c, (ev3[]) null);
        }
        return super.t(j37Var);
    }

    @Override // o.i0, o.g32
    public void u(short s) {
        if (this.g) {
            G(String.valueOf((int) s));
        } else {
            this.a.k(s);
        }
    }

    @Override // o.i0, o.g32
    public void w(boolean z) {
        if (this.g) {
            G(String.valueOf(z));
        } else {
            this.a.l(z);
        }
    }

    @Override // o.i0, o.g32
    public void x(float f) {
        if (this.g) {
            G(String.valueOf(f));
        } else {
            this.a.g(f);
        }
        if (!this.f.a()) {
            if (Float.isInfinite(f) || Float.isNaN(f)) {
                throw fv3.b(Float.valueOf(f), this.a.a.toString());
            }
        }
    }

    @Override // o.i0, o.g32
    public void y(char c) {
        G(String.valueOf(c));
    }

    @Override // o.i0, o.sz0
    public void z(j37 j37Var, int i, t37 t37Var, Object obj) {
        cr3.f(j37Var, "descriptor");
        cr3.f(t37Var, "serializer");
        if (obj != null || this.f.f()) {
            super.z(j37Var, i, t37Var, obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public up7(rw3 rw3Var, nu3 nu3Var, WriteMode writeMode, ev3[] ev3VarArr) {
        this(oz0.a(rw3Var, nu3Var), nu3Var, writeMode, ev3VarArr);
        cr3.f(rw3Var, "output");
        cr3.f(nu3Var, "json");
        cr3.f(writeMode, SnaptubeNetworkAdapter.MODE);
        cr3.f(ev3VarArr, "modeReuseCache");
    }
}
