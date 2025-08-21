package o;

import android.animation.TypeEvaluator;
import android.graphics.Point;
/* loaded from: classes4.dex */
public final class y24 implements TypeEvaluator {
    public final Point a = new Point();

    @Override // android.animation.TypeEvaluator
    /* renamed from: a */
    public Point evaluate(float f, Point point, Point point2) {
        cr3.f(point, "startValue");
        cr3.f(point2, "endValue");
        float f2 = 1 - f;
        Point point3 = this.a;
        point3.x = (int) ((point.x * f2) + (point2.x * f));
        point3.y = (int) ((f2 * point.y) + (f * point2.y));
        return point3;
    }
}
