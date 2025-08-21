package o;

import java.util.List;
/* loaded from: classes.dex */
public class ev0 extends py3 {
    public ev0(List list) {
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
            return qw2.c(bu4.b(f, 0.0f, 1.0f), ((Integer) oy3Var.b).intValue(), ((Integer) oy3Var.c).intValue());
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }

    @Override // o.u40
    /* renamed from: r */
    public Integer i(oy3 oy3Var, float f) {
        return Integer.valueOf(q(oy3Var, f));
    }
}
