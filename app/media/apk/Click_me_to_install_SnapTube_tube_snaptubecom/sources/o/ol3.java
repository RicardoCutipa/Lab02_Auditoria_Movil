package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
/* loaded from: classes2.dex */
public final class ol3 extends hx1 {
    public lx1 p;
    public nl3 q;

    public ol3(Context context, g60 g60Var, lx1 lx1Var, nl3 nl3Var) {
        super(context, g60Var);
        x(lx1Var);
        w(nl3Var);
    }

    public static ol3 s(Context context, ap0 ap0Var) {
        return new ol3(context, ap0Var, new uo0(ap0Var), new vo0(ap0Var));
    }

    public static ol3 t(Context context, c34 c34Var) {
        nl3 a34Var;
        x24 x24Var = new x24(c34Var);
        if (c34Var.g == 0) {
            a34Var = new z24(c34Var);
        } else {
            a34Var = new a34(context, c34Var);
        }
        return new ol3(context, c34Var, x24Var, a34Var);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.p.g(canvas, g());
            this.p.c(canvas, this.m);
            int i = 0;
            while (true) {
                nl3 nl3Var = this.q;
                int[] iArr = nl3Var.c;
                if (i < iArr.length) {
                    lx1 lx1Var = this.p;
                    Paint paint = this.m;
                    float[] fArr = nl3Var.b;
                    int i2 = i * 2;
                    lx1Var.b(canvas, paint, fArr[i2], fArr[i2 + 1], iArr[i]);
                    i++;
                } else {
                    canvas.restore();
                    return;
                }
            }
        }
    }

    @Override // o.hx1, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.p.d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.p.e();
    }

    @Override // o.hx1, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ boolean h() {
        return super.h();
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ boolean i() {
        return super.i();
    }

    @Override // o.hx1, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ boolean j() {
        return super.j();
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ void l(ei eiVar) {
        super.l(eiVar);
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ boolean p(boolean z, boolean z2, boolean z3) {
        return super.p(z, z2, z3);
    }

    @Override // o.hx1
    public boolean q(boolean z, boolean z2, boolean z3) {
        boolean q = super.q(z, z2, z3);
        if (!isRunning()) {
            this.q.a();
        }
        float a = this.c.a(this.a.getContentResolver());
        if (z && (z3 || (Build.VERSION.SDK_INT <= 21 && a > 0.0f))) {
            this.q.g();
        }
        return q;
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ boolean r(ei eiVar) {
        return super.r(eiVar);
    }

    @Override // o.hx1, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // o.hx1, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // o.hx1, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z, boolean z2) {
        return super.setVisible(z, z2);
    }

    @Override // o.hx1, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // o.hx1, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    public nl3 u() {
        return this.q;
    }

    public lx1 v() {
        return this.p;
    }

    public void w(nl3 nl3Var) {
        this.q = nl3Var;
        nl3Var.e(this);
    }

    public void x(lx1 lx1Var) {
        this.p = lx1Var;
        lx1Var.f(this);
    }
}
