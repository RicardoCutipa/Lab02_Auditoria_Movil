package o;

import java.util.List;
/* loaded from: classes.dex */
public class ez2 extends py3 {
    public final cz2 i;

    public ez2(List list) {
        super(list);
        cz2 cz2Var = (cz2) ((oy3) list.get(0)).b;
        int c = cz2Var != null ? cz2Var.c() : 0;
        this.i = new cz2(new float[c], new int[c]);
    }

    @Override // o.u40
    /* renamed from: p */
    public cz2 i(oy3 oy3Var, float f) {
        this.i.d((cz2) oy3Var.b, (cz2) oy3Var.c, f);
        return this.i;
    }
}
