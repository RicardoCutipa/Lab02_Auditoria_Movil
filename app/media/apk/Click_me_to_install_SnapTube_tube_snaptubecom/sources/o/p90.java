package o;

import android.animation.TypeEvaluator;
import android.graphics.Point;
/* loaded from: classes4.dex */
public final class p90 implements TypeEvaluator {
    public final Point a;
    public final Point b;

    public p90(Point point) {
        cr3.f(point, "controlPoint");
        this.a = point;
        this.b = new Point();
    }

    @Override // android.animation.TypeEvaluator
    /* renamed from: a */
    public Point evaluate(float f, Point point, Point point2) {
        cr3.f(point, "startValue");
        cr3.f(point2, "endValue");
        float f2 = 1 - f;
        float f3 = f2 * f2;
        float f4 = 2 * f * f2;
        Point point3 = this.a;
        float f5 = f * f;
        Point point4 = this.b;
        point4.x = (int) ((point.x * f3) + (point3.x * f4) + (point2.x * f5));
        point4.y = (int) ((f3 * point.y) + (f4 * point3.y) + (f5 * point2.y));
        return point4;
    }
}
