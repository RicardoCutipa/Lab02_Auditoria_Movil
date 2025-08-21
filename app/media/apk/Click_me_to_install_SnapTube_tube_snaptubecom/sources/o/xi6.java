package o;

import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class xi6 extends q60 {
    public static xi6 A;
    public static xi6 B;
    public static xi6 C;
    public static xi6 D;

    public static xi6 A0(Drawable drawable) {
        return (xi6) new xi6().n(drawable);
    }

    public static xi6 B0(int i, int i2) {
        return (xi6) new xi6().d0(i, i2);
    }

    public static xi6 C0(int i) {
        return (xi6) new xi6().e0(i);
    }

    public static xi6 D0(Drawable drawable) {
        return (xi6) new xi6().f0(drawable);
    }

    public static xi6 E0(yx3 yx3Var) {
        return (xi6) new xi6().m0(yx3Var);
    }

    public static xi6 F0(boolean z) {
        if (z) {
            if (A == null) {
                A = (xi6) ((xi6) new xi6().o0(true)).b();
            }
            return A;
        }
        if (B == null) {
            B = (xi6) ((xi6) new xi6().o0(false)).b();
        }
        return B;
    }

    public static xi6 v0(w78 w78Var) {
        return (xi6) new xi6().r0(w78Var);
    }

    public static xi6 w0() {
        if (C == null) {
            C = (xi6) ((xi6) new xi6().c()).b();
        }
        return C;
    }

    public static xi6 x0() {
        if (D == null) {
            D = (xi6) ((xi6) new xi6().f()).b();
        }
        return D;
    }

    public static xi6 y0(Class cls) {
        return (xi6) new xi6().h(cls);
    }

    public static xi6 z0(xm1 xm1Var) {
        return (xi6) new xi6().i(xm1Var);
    }

    @Override // o.q60
    public boolean equals(Object obj) {
        if ((obj instanceof xi6) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // o.q60
    public int hashCode() {
        return super.hashCode();
    }
}
