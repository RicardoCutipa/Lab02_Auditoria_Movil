package o;

import java.util.List;
/* loaded from: classes.dex */
public class on2 extends py3 {
    public on2(List list) {
        super(list);
    }

    public float p() {
        return q(b(), d());
    }

    public float q(oy3 oy3Var, float f) {
        Float f2;
        if (oy3Var.b != null && oy3Var.c != null) {
            be4 be4Var = this.e;
            if (be4Var != null && (f2 = (Float) be4Var.b(oy3Var.g, oy3Var.h.floatValue(), (Float) oy3Var.b, (Float) oy3Var.c, f, e(), f())) != null) {
                return f2.floatValue();
            }
            return bu4.i(oy3Var.f(), oy3Var.c(), f);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // o.u40
    /* renamed from: r */
    public Float i(oy3 oy3Var, float f) {
        return Float.valueOf(q(oy3Var, f));
    }
}
