package o;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class hn5 extends py3 {
    public final PointF i;
    public final float[] j;
    public final PathMeasure k;
    public gn5 l;

    public hn5(List list) {
        super(list);
        this.i = new PointF();
        this.j = new float[2];
        this.k = new PathMeasure();
    }

    @Override // o.u40
    /* renamed from: p */
    public PointF i(oy3 oy3Var, float f) {
        PointF pointF;
        gn5 gn5Var = (gn5) oy3Var;
        Path j = gn5Var.j();
        if (j == null) {
            return (PointF) oy3Var.b;
        }
        be4 be4Var = this.e;
        if (be4Var != null && (pointF = (PointF) be4Var.b(gn5Var.g, gn5Var.h.floatValue(), (PointF) gn5Var.b, (PointF) gn5Var.c, e(), f, f())) != null) {
            return pointF;
        }
        if (this.l != gn5Var) {
            this.k.setPath(j, false);
            this.l = gn5Var;
        }
        PathMeasure pathMeasure = this.k;
        pathMeasure.getPosTan(f * pathMeasure.getLength(), this.j, null);
        PointF pointF2 = this.i;
        float[] fArr = this.j;
        pointF2.set(fArr[0], fArr[1]);
        return this.i;
    }
}
