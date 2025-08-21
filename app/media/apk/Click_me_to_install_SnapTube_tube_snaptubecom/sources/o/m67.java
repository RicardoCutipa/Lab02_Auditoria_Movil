package o;

import android.graphics.Path;
import java.util.List;
/* loaded from: classes.dex */
public class m67 extends u40 {
    public final g67 i;
    public final Path j;
    public List k;

    public m67(List list) {
        super(list);
        this.i = new g67();
        this.j = new Path();
    }

    @Override // o.u40
    /* renamed from: p */
    public Path i(oy3 oy3Var, float f) {
        this.i.c((g67) oy3Var.b, (g67) oy3Var.c, f);
        g67 g67Var = this.i;
        List list = this.k;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                g67Var = ((o67) this.k.get(size)).e(g67Var);
            }
        }
        bu4.h(g67Var, this.j);
        return this.j;
    }

    public void q(List list) {
        this.k = list;
    }
}
