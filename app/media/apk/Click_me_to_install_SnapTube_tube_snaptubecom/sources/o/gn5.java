package o;

import android.graphics.Path;
import android.graphics.PointF;
/* loaded from: classes.dex */
public class gn5 extends oy3 {
    public Path q;
    public final oy3 r;

    public gn5(pc4 pc4Var, oy3 oy3Var) {
        super(pc4Var, (PointF) oy3Var.b, (PointF) oy3Var.c, oy3Var.d, oy3Var.e, oy3Var.f, oy3Var.g, oy3Var.h);
        this.r = oy3Var;
        i();
    }

    public void i() {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3 = this.c;
        if (obj3 != null && (obj2 = this.b) != null && ((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) {
            z = true;
        } else {
            z = false;
        }
        Object obj4 = this.b;
        if (obj4 != null && (obj = this.c) != null && !z) {
            oy3 oy3Var = this.r;
            this.q = zi8.d((PointF) obj4, (PointF) obj, oy3Var.f625o, oy3Var.p);
        }
    }

    public Path j() {
        return this.q;
    }
}
