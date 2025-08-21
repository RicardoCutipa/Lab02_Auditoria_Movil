package o;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
/* loaded from: classes2.dex */
public final class il1 extends hx1 {
    public static final sn2 u = new a("indicatorLevel");
    public lx1 p;
    public final il7 q;
    public final hl7 r;
    public float s;
    public boolean t;

    /* loaded from: classes2.dex */
    public static class a extends sn2 {
        public a(String str) {
            super(str);
        }

        @Override // o.sn2
        /* renamed from: c */
        public float a(il1 il1Var) {
            return il1Var.x() * 10000.0f;
        }

        @Override // o.sn2
        /* renamed from: d */
        public void b(il1 il1Var, float f) {
            il1Var.z(f / 10000.0f);
        }
    }

    public il1(Context context, g60 g60Var, lx1 lx1Var) {
        super(context, g60Var);
        this.t = false;
        y(lx1Var);
        il7 il7Var = new il7();
        this.q = il7Var;
        il7Var.d(1.0f);
        il7Var.f(50.0f);
        hl7 hl7Var = new hl7(this, u);
        this.r = hl7Var;
        hl7Var.p(il7Var);
        m(1.0f);
    }

    public static il1 u(Context context, ap0 ap0Var) {
        return new il1(context, ap0Var, new uo0(ap0Var));
    }

    public static il1 v(Context context, c34 c34Var) {
        return new il1(context, c34Var, new x24(c34Var));
    }

    public void A(float f) {
        setLevel((int) (f * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.p.g(canvas, g());
            this.p.c(canvas, this.m);
            this.p.b(canvas, this.m, 0.0f, x(), vi4.a(this.b.c[0], getAlpha()));
            canvas.restore();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.r.b();
        z(getLevel() / 10000.0f);
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ void l(ei eiVar) {
        super.l(eiVar);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        if (this.t) {
            this.r.b();
            z(i / 10000.0f);
            return true;
        }
        this.r.i(x() * 10000.0f);
        this.r.m(i);
        return true;
    }

    @Override // o.hx1
    public /* bridge */ /* synthetic */ boolean p(boolean z, boolean z2, boolean z3) {
        return super.p(z, z2, z3);
    }

    @Override // o.hx1
    public boolean q(boolean z, boolean z2, boolean z3) {
        boolean q = super.q(z, z2, z3);
        float a2 = this.c.a(this.a.getContentResolver());
        if (a2 == 0.0f) {
            this.t = true;
        } else {
            this.t = false;
            this.q.f(50.0f / a2);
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

    public lx1 w() {
        return this.p;
    }

    public final float x() {
        return this.s;
    }

    public void y(lx1 lx1Var) {
        this.p = lx1Var;
        lx1Var.f(this);
    }

    public final void z(float f) {
        this.s = f;
        invalidateSelf();
    }
}
