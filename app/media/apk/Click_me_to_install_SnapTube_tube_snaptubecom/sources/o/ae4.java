package o;

import android.view.Choreographer;
/* loaded from: classes.dex */
public class ae4 extends h50 implements Choreographer.FrameCallback {
    public pc4 j;
    public float c = 1.0f;
    public boolean d = false;
    public long e = 0;
    public float f = 0.0f;
    public int g = 0;
    public float h = -2.14748365E9f;
    public float i = 2.14748365E9f;
    public boolean k = false;

    public void A(int i) {
        z(i, (int) this.i);
    }

    public void B(float f) {
        this.c = f;
    }

    public final void C() {
        if (this.j == null) {
            return;
        }
        float f = this.f;
        if (f >= this.h && f <= this.i) {
            return;
        }
        throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f)));
    }

    @Override // o.h50
    public void a() {
        super.a();
        b(o());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        s();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        float m;
        float l;
        r();
        if (this.j != null && isRunning()) {
            yy3.a("LottieValueAnimator#doFrame");
            long j2 = this.e;
            long j3 = 0;
            if (j2 != 0) {
                j3 = j - j2;
            }
            float k = ((float) j3) / k();
            float f = this.f;
            if (o()) {
                k = -k;
            }
            float f2 = f + k;
            this.f = f2;
            boolean z = !bu4.d(f2, m(), l());
            this.f = bu4.b(this.f, m(), l());
            this.e = j;
            f();
            if (z) {
                if (getRepeatCount() != -1 && this.g >= getRepeatCount()) {
                    if (this.c < 0.0f) {
                        l = m();
                    } else {
                        l = l();
                    }
                    this.f = l;
                    s();
                    b(o());
                } else {
                    c();
                    this.g++;
                    if (getRepeatMode() == 2) {
                        this.d = !this.d;
                        v();
                    } else {
                        if (o()) {
                            m = l();
                        } else {
                            m = m();
                        }
                        this.f = m;
                    }
                    this.e = j;
                }
            }
            C();
            yy3.b("LottieValueAnimator#doFrame");
        }
    }

    public void g() {
        this.j = null;
        this.h = -2.14748365E9f;
        this.i = 2.14748365E9f;
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float m;
        float l;
        float m2;
        if (this.j == null) {
            return 0.0f;
        }
        if (o()) {
            m = l() - this.f;
            l = l();
            m2 = m();
        } else {
            m = this.f - m();
            l = l();
            m2 = m();
        }
        return m / (l - m2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(i());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        pc4 pc4Var = this.j;
        if (pc4Var == null) {
            return 0L;
        }
        return pc4Var.d();
    }

    public void h() {
        s();
        b(o());
    }

    public float i() {
        pc4 pc4Var = this.j;
        if (pc4Var == null) {
            return 0.0f;
        }
        return (this.f - pc4Var.p()) / (this.j.f() - this.j.p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.k;
    }

    public float j() {
        return this.f;
    }

    public final float k() {
        pc4 pc4Var = this.j;
        if (pc4Var == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / pc4Var.i()) / Math.abs(this.c);
    }

    public float l() {
        pc4 pc4Var = this.j;
        if (pc4Var == null) {
            return 0.0f;
        }
        float f = this.i;
        if (f == 2.14748365E9f) {
            return pc4Var.f();
        }
        return f;
    }

    public float m() {
        pc4 pc4Var = this.j;
        if (pc4Var == null) {
            return 0.0f;
        }
        float f = this.h;
        if (f == -2.14748365E9f) {
            return pc4Var.p();
        }
        return f;
    }

    public float n() {
        return this.c;
    }

    public final boolean o() {
        if (n() < 0.0f) {
            return true;
        }
        return false;
    }

    public void p() {
        s();
    }

    public void q() {
        float m;
        this.k = true;
        e(o());
        if (o()) {
            m = l();
        } else {
            m = m();
        }
        x((int) m);
        this.e = 0L;
        this.g = 0;
        r();
    }

    public void r() {
        if (isRunning()) {
            t(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void s() {
        t(true);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i != 2 && this.d) {
            this.d = false;
            v();
        }
    }

    public void t(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.k = false;
        }
    }

    public void u() {
        this.k = true;
        r();
        this.e = 0L;
        if (o() && j() == m()) {
            this.f = l();
        } else if (!o() && j() == l()) {
            this.f = m();
        }
    }

    public void v() {
        B(-n());
    }

    public void w(pc4 pc4Var) {
        boolean z;
        if (this.j == null) {
            z = true;
        } else {
            z = false;
        }
        this.j = pc4Var;
        if (z) {
            z(Math.max(this.h, pc4Var.p()), Math.min(this.i, pc4Var.f()));
        } else {
            z((int) pc4Var.p(), (int) pc4Var.f());
        }
        float f = this.f;
        this.f = 0.0f;
        x((int) f);
        f();
    }

    public void x(float f) {
        if (this.f == f) {
            return;
        }
        this.f = bu4.b(f, m(), l());
        this.e = 0L;
        f();
    }

    public void y(float f) {
        z(this.h, f);
    }

    public void z(float f, float f2) {
        float p;
        float f3;
        if (f <= f2) {
            pc4 pc4Var = this.j;
            if (pc4Var == null) {
                p = -3.4028235E38f;
            } else {
                p = pc4Var.p();
            }
            pc4 pc4Var2 = this.j;
            if (pc4Var2 == null) {
                f3 = Float.MAX_VALUE;
            } else {
                f3 = pc4Var2.f();
            }
            float b = bu4.b(f, p, f3);
            float b2 = bu4.b(f2, p, f3);
            if (b != this.h || b2 != this.i) {
                this.h = b;
                this.i = b2;
                x((int) bu4.b(this.f, b, b2));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
