package o;

import android.graphics.PointF;
import java.util.List;
/* loaded from: classes.dex */
public class vz5 extends py3 {
    public final PointF i;

    public vz5(List list) {
        super(list);
        this.i = new PointF();
    }

    @Override // o.u40
    /* renamed from: p */
    public PointF i(oy3 oy3Var, float f) {
        return j(oy3Var, f, f, f);
    }

    @Override // o.u40
    /* renamed from: q */
    public PointF j(oy3 oy3Var, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        Object obj2 = oy3Var.b;
        if (obj2 != null && (obj = oy3Var.c) != null) {
            PointF pointF2 = (PointF) obj2;
            PointF pointF3 = (PointF) obj;
            be4 be4Var = this.e;
            if (be4Var != null && (pointF = (PointF) be4Var.b(oy3Var.g, oy3Var.h.floatValue(), pointF2, pointF3, f, e(), f())) != null) {
                return pointF;
            }
            PointF pointF4 = this.i;
            float f4 = pointF2.x;
            float f5 = f4 + (f2 * (pointF3.x - f4));
            float f6 = pointF2.y;
            pointF4.set(f5, f6 + (f3 * (pointF3.y - f6)));
            return this.i;
        }
        throw new IllegalStateException("Missing values for keyframe.");
    }
}
