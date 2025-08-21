package o;

import java.util.List;
/* loaded from: classes.dex */
public class mr6 extends py3 {
    public final nr6 i;

    public mr6(List list) {
        super(list);
        this.i = new nr6();
    }

    @Override // o.u40
    /* renamed from: p */
    public nr6 i(oy3 oy3Var, float f) {
        Object obj;
        nr6 nr6Var;
        Object obj2 = oy3Var.b;
        if (obj2 != null && (obj = oy3Var.c) != null) {
            nr6 nr6Var2 = (nr6) obj2;
            nr6 nr6Var3 = (nr6) obj;
            be4 be4Var = this.e;
            if (be4Var != null && (nr6Var = (nr6) be4Var.b(oy3Var.g, oy3Var.h.floatValue(), nr6Var2, nr6Var3, f, e(), f())) != null) {
                return nr6Var;
            }
            this.i.d(bu4.i(nr6Var2.b(), nr6Var3.b(), f), bu4.i(nr6Var2.c(), nr6Var3.c(), f));
            return this.i;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
