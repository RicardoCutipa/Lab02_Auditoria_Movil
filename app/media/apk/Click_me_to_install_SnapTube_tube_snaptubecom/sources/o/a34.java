package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import com.google.android.material.R$animator;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class a34 extends nl3 {
    public static final int[] l = {533, 567, 850, 750};
    public static final int[] m = {1267, 1000, 333, 0};
    public static final Property n = new b(Float.class, "animationFraction");
    public ObjectAnimator d;
    public final Interpolator[] e;
    public final g60 f;
    public int g;
    public boolean h;
    public float i;
    public boolean j;
    public ei k;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (a34.this.j) {
                a34.this.d.setRepeatCount(-1);
                a34 a34Var = a34.this;
                a34Var.k.a(a34Var.a);
                a34.this.j = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            a34 a34Var = a34.this;
            a34Var.g = (a34Var.g + 1) % a34.this.f.c.length;
            a34.this.h = true;
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends Property {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(a34 a34Var) {
            return Float.valueOf(a34Var.q());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(a34 a34Var, Float f) {
            a34Var.u(f.floatValue());
        }
    }

    public a34(Context context, c34 c34Var) {
        super(2);
        this.g = 0;
        this.k = null;
        this.f = c34Var;
        this.e = new Interpolator[]{oj.a(context, R$animator.linear_indeterminate_line1_head_interpolator), oj.a(context, R$animator.linear_indeterminate_line1_tail_interpolator), oj.a(context, R$animator.linear_indeterminate_line2_head_interpolator), oj.a(context, R$animator.linear_indeterminate_line2_tail_interpolator)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float q() {
        return this.i;
    }

    private void r() {
        if (this.d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, n, 0.0f, 1.0f);
            this.d = ofFloat;
            ofFloat.setDuration(1800L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new a());
        }
    }

    private void s() {
        if (this.h) {
            Arrays.fill(this.c, vi4.a(this.f.c[this.g], this.a.getAlpha()));
            this.h = false;
        }
    }

    private void v(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.b[i2] = Math.max(0.0f, Math.min(1.0f, this.e[i2].getInterpolation(b(i, m[i2], l[i2]))));
        }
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
        t();
    }

    @Override // o.nl3
    public void d(ei eiVar) {
        this.k = eiVar;
    }

    @Override // o.nl3
    public void f() {
        if (this.a.isVisible()) {
            this.j = true;
            this.d.setRepeatCount(0);
            return;
        }
        a();
    }

    @Override // o.nl3
    public void g() {
        r();
        t();
        this.d.start();
    }

    @Override // o.nl3
    public void h() {
        this.k = null;
    }

    public void t() {
        this.g = 0;
        int a2 = vi4.a(this.f.c[0], this.a.getAlpha());
        int[] iArr = this.c;
        iArr[0] = a2;
        iArr[1] = a2;
    }

    public void u(float f) {
        this.i = f;
        v((int) (f * 1800.0f));
        s();
        this.a.invalidateSelf();
    }
}
