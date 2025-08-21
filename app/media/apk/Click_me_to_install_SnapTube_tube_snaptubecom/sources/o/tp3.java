package o;

import java.util.List;
/* loaded from: classes.dex */
public class tp3 extends py3 {
    public tp3(List list) {
        super(list);
    }

    public int p() {
        return q(b(), d());
    }

    public int q(oy3 oy3Var, float f) {
        Integer num;
        if (oy3Var.b != null && oy3Var.c != null) {
            be4 be4Var = this.e;
            if (be4Var != null && (num = (Integer) be4Var.b(oy3Var.g, oy3Var.h.floatValue(), (Integer) oy3Var.b, (Integer) oy3Var.c, f, e(), f())) != null) {
                return num.intValue();
            }
            return bu4.j(oy3Var.g(), oy3Var.d(), f);
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // o.u40
    /* renamed from: r */
    public Integer i(oy3 oy3Var, float f) {
        return Integer.valueOf(q(oy3Var, f));
    }
}
