package o;
/* loaded from: classes5.dex */
public class lt3 extends xt3 implements ux0 {
    public final boolean b;

    public lt3(it3 it3Var) {
        super(true);
        q0(it3Var);
        this.b = V0();
    }

    public final boolean V0() {
        zl0 zl0Var;
        xt3 S;
        zl0 zl0Var2;
        yl0 m0 = m0();
        if (m0 instanceof zl0) {
            zl0Var = (zl0) m0;
        } else {
            zl0Var = null;
        }
        if (zl0Var != null && (S = zl0Var.S()) != null) {
            while (!S.j0()) {
                yl0 m02 = S.m0();
                if (m02 instanceof zl0) {
                    zl0Var2 = (zl0) m02;
                } else {
                    zl0Var2 = null;
                }
                if (zl0Var2 != null) {
                    S = zl0Var2.S();
                    if (S == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // o.ux0
    public boolean complete() {
        return v0(dd8.a);
    }

    @Override // o.xt3
    public boolean j0() {
        return this.b;
    }

    @Override // o.xt3
    public boolean k0() {
        return true;
    }
}
