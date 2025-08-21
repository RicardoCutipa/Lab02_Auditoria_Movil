package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
/* loaded from: classes2.dex */
public final class vo0 extends nl3 {
    public static final int[] l = {0, 1350, 2700, 4050};
    public static final int[] m = {667, 2017, 3367, 4717};
    public static final int[] n = {1000, 2350, 3700, 5050};

    /* renamed from: o  reason: collision with root package name */
    public static final Property f671o = new c(Float.class, "animationFraction");
    public static final Property p = new d(Float.class, "completeEndFraction");
    public ObjectAnimator d;
    public ObjectAnimator e;
    public final td2 f;
    public final g60 g;
    public int h;
    public float i;
    public float j;
    public ei k;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            vo0 vo0Var = vo0.this;
            vo0Var.h = (vo0Var.h + 4) % vo0.this.g.c.length;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            vo0.this.a();
            vo0 vo0Var = vo0.this;
            vo0Var.k.a(vo0Var.a);
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(vo0 vo0Var) {
            return Float.valueOf(vo0Var.o());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(vo0 vo0Var, Float f) {
            vo0Var.t(f.floatValue());
        }
    }

    /* loaded from: classes2.dex */
    public static class d extends Property {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(vo0 vo0Var) {
            return Float.valueOf(vo0Var.p());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(vo0 vo0Var, Float f) {
            vo0Var.u(f.floatValue());
        }
    }

    public vo0(ap0 ap0Var) {
        super(1);
        this.h = 0;
        this.k = null;
        this.g = ap0Var;
        this.f = new td2();
    }

    @Override // o.nl3
    public void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // o.nl3
    public void c() {
        s();
    }

    @Override // o.nl3
    public void d(ei eiVar) {
        this.k = eiVar;
    }

    @Override // o.nl3
    public void f() {
        if (this.e.isRunning()) {
            return;
        }
        if (this.a.isVisible()) {
            this.e.start();
        } else {
            a();
        }
    }

    @Override // o.nl3
    public void g() {
        q();
        s();
        this.d.start();
    }

    @Override // o.nl3
    public void h() {
        this.k = null;
    }

    public final float o() {
        return this.i;
    }

    public final float p() {
        return this.j;
    }

    public final void q() {
        if (this.d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f671o, 0.0f, 1.0f);
            this.d = ofFloat;
            ofFloat.setDuration(5400L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new a());
        }
        if (this.e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, p, 0.0f, 1.0f);
            this.e = ofFloat2;
            ofFloat2.setDuration(333L);
            this.e.setInterpolator(this.f);
            this.e.addListener(new b());
        }
    }

    public final void r(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float b2 = b(i, n[i2], 333);
            if (b2 >= 0.0f && b2 <= 1.0f) {
                int i3 = i2 + this.h;
                int[] iArr = this.g.c;
                int length = i3 % iArr.length;
                int a2 = vi4.a(iArr[length], this.a.getAlpha());
                int a3 = vi4.a(this.g.c[(length + 1) % iArr.length], this.a.getAlpha());
                this.c[0] = ct.b().evaluate(this.f.getInterpolation(b2), Integer.valueOf(a2), Integer.valueOf(a3)).intValue();
                return;
            }
        }
    }

    public void s() {
        this.h = 0;
        this.c[0] = vi4.a(this.g.c[0], this.a.getAlpha());
        this.j = 0.0f;
    }

    public void t(float f) {
        this.i = f;
        int i = (int) (f * 5400.0f);
        v(i);
        r(i);
        this.a.invalidateSelf();
    }

    public final void u(float f) {
        this.j = f;
    }

    public final void v(int i) {
        float[] fArr = this.b;
        float f = this.i;
        fArr[0] = (f * 1520.0f) - 20.0f;
        fArr[1] = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float b2 = b(i, l[i2], 667);
            float[] fArr2 = this.b;
            fArr2[1] = fArr2[1] + (this.f.getInterpolation(b2) * 250.0f);
            float b3 = b(i, m[i2], 667);
            float[] fArr3 = this.b;
            fArr3[0] = fArr3[0] + (this.f.getInterpolation(b3) * 250.0f);
        }
        float[] fArr4 = this.b;
        float f2 = fArr4[0];
        float f3 = fArr4[1];
        float f4 = f2 + ((f3 - f2) * this.j);
        fArr4[0] = f4;
        fArr4[0] = f4 / 360.0f;
        fArr4[1] = f3 / 360.0f;
    }
}
