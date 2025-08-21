package o;

import android.graphics.Canvas;
import android.graphics.Paint;
/* loaded from: classes2.dex */
public abstract class lx1 {
    public g60 a;
    public hx1 b;

    public lx1(g60 g60Var) {
        this.a = g60Var;
    }

    public abstract void a(Canvas canvas, float f);

    public abstract void b(Canvas canvas, Paint paint, float f, float f2, int i);

    public abstract void c(Canvas canvas, Paint paint);

    public abstract int d();

    public abstract int e();

    public void f(hx1 hx1Var) {
        this.b = hx1Var;
    }

    public void g(Canvas canvas, float f) {
        this.a.e();
        a(canvas, f);
    }
}
