package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class z24 extends nl3 {
    public static final Property j = new b(Float.class, "animationFraction");
    public ObjectAnimator d;
    public td2 e;
    public final g60 f;
    public int g;
    public boolean h;
    public float i;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            z24 z24Var = z24.this;
            z24Var.g = (z24Var.g + 1) % z24.this.f.c.length;
            z24.this.h = true;
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends Property {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(z24 z24Var) {
            return Float.valueOf(z24Var.n());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(z24 z24Var, Float f) {
            z24Var.r(f.floatValue());
        }
    }

    public z24(c34 c34Var) {
        super(3);
        this.g = 1;
        this.f = c34Var;
        this.e = new td2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float n() {
        return this.i;
    }

    private void o() {
        if (this.d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, j, 0.0f, 1.0f);
            this.d = ofFloat;
            ofFloat.setDuration(333L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new a());
        }
    }

    private void s(int i) {
        this.b[0] = 0.0f;
        float b2 = b(i, 0, 667);
        float[] fArr = this.b;
        float interpolation = this.e.getInterpolation(b2);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.b;
        float interpolation2 = this.e.getInterpolation(b2 + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.b[5] = 1.0f;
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
        q();
    }

    @Override // o.nl3
    public void g() {
        o();
        q();
        this.d.start();
    }

    public final void p() {
        if (this.h && this.b[3] < 1.0f) {
            int[] iArr = this.c;
            iArr[2] = iArr[1];
            iArr[1] = iArr[0];
            iArr[0] = vi4.a(this.f.c[this.g], this.a.getAlpha());
            this.h = false;
        }
    }

    public void q() {
        this.h = true;
        this.g = 1;
        Arrays.fill(this.c, vi4.a(this.f.c[0], this.a.getAlpha()));
    }

    public void r(float f) {
        this.i = f;
        s((int) (f * 333.0f));
        p();
        this.a.invalidateSelf();
    }

    @Override // o.nl3
    public void f() {
    }

    @Override // o.nl3
    public void h() {
    }

    @Override // o.nl3
    public void d(ei eiVar) {
    }
}
