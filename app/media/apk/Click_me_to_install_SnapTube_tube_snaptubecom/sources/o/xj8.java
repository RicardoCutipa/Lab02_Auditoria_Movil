package o;

import java.util.Collections;
/* loaded from: classes.dex */
public class xj8 extends u40 {
    public final Object i;

    public xj8(be4 be4Var) {
        this(be4Var, null);
    }

    @Override // o.u40
    public float c() {
        return 1.0f;
    }

    @Override // o.u40
    public Object h() {
        be4 be4Var = this.e;
        Object obj = this.i;
        return be4Var.b(0.0f, 0.0f, obj, obj, f(), f(), f());
    }

    @Override // o.u40
    public Object i(oy3 oy3Var, float f) {
        return h();
    }

    @Override // o.u40
    public void k() {
        if (this.e != null) {
            super.k();
        }
    }

    @Override // o.u40
    public void m(float f) {
        this.d = f;
    }

    public xj8(be4 be4Var, Object obj) {
        super(Collections.emptyList());
        n(be4Var);
        this.i = obj;
    }
}
