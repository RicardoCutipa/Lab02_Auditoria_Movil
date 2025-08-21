package o;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
/* loaded from: classes2.dex */
public final class uo0 extends lx1 {
    public int c;
    public float d;
    public float e;
    public float f;

    public uo0(ap0 ap0Var) {
        super(ap0Var);
        this.c = 1;
    }

    @Override // o.lx1
    public void a(Canvas canvas, float f) {
        g60 g60Var;
        int i;
        g60 g60Var2 = this.a;
        float f2 = (((ap0) g60Var2).g / 2.0f) + ((ap0) g60Var2).h;
        canvas.translate(f2, f2);
        canvas.rotate(-90.0f);
        float f3 = -f2;
        canvas.clipRect(f3, f3, f2, f2);
        if (((ap0) this.a).i == 0) {
            i = 1;
        } else {
            i = -1;
        }
        this.c = i;
        this.d = ((ap0) g60Var).a * f;
        this.e = ((ap0) g60Var).b * f;
        this.f = (((ap0) g60Var).g - ((ap0) g60Var).a) / 2.0f;
        if ((this.b.j() && ((ap0) this.a).e == 2) || (this.b.i() && ((ap0) this.a).f == 1)) {
            this.f += ((1.0f - f) * ((ap0) this.a).a) / 2.0f;
        } else if ((this.b.j() && ((ap0) this.a).e == 1) || (this.b.i() && ((ap0) this.a).f == 2)) {
            this.f -= ((1.0f - f) * ((ap0) this.a).a) / 2.0f;
        }
    }

    @Override // o.lx1
    public void b(Canvas canvas, Paint paint, float f, float f2, int i) {
        float f3;
        if (f == f2) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i);
        paint.setStrokeWidth(this.d);
        int i2 = this.c;
        float f4 = f * 360.0f * i2;
        if (f2 >= f) {
            f3 = f2 - f;
        } else {
            f3 = (f2 + 1.0f) - f;
        }
        float f5 = f3 * 360.0f * i2;
        float f6 = this.f;
        canvas.drawArc(new RectF(-f6, -f6, f6, f6), f4, f5, false, paint);
        if (this.e > 0.0f && Math.abs(f5) < 360.0f) {
            paint.setStyle(Paint.Style.FILL);
            float f7 = this.e;
            RectF rectF = new RectF(-f7, -f7, f7, f7);
            h(canvas, paint, this.d, this.e, f4, true, rectF);
            h(canvas, paint, this.d, this.e, f4 + f5, false, rectF);
        }
    }

    @Override // o.lx1
    public void c(Canvas canvas, Paint paint) {
        int a = vi4.a(((ap0) this.a).d, this.b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(a);
        paint.setStrokeWidth(this.d);
        float f = this.f;
        canvas.drawArc(new RectF(-f, -f, f, f), 0.0f, 360.0f, false, paint);
    }

    @Override // o.lx1
    public int d() {
        return i();
    }

    @Override // o.lx1
    public int e() {
        return i();
    }

    public final void h(Canvas canvas, Paint paint, float f, float f2, float f3, boolean z, RectF rectF) {
        float f4;
        if (z) {
            f4 = -1.0f;
        } else {
            f4 = 1.0f;
        }
        canvas.save();
        canvas.rotate(f3);
        float f5 = f / 2.0f;
        float f6 = f4 * f2;
        canvas.drawRect((this.f - f5) + f2, Math.min(0.0f, this.c * f6), (this.f + f5) - f2, Math.max(0.0f, f6 * this.c), paint);
        canvas.translate((this.f - f5) + f2, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f4) * 90.0f * this.c, true, paint);
        canvas.translate(f - (f2 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f4 * 90.0f * this.c, true, paint);
        canvas.restore();
    }

    public final int i() {
        g60 g60Var = this.a;
        return ((ap0) g60Var).g + (((ap0) g60Var).h * 2);
    }
}
