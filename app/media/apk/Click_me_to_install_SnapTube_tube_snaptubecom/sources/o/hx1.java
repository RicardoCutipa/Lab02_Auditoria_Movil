package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public abstract class hx1 extends Drawable implements Animatable {

    /* renamed from: o  reason: collision with root package name */
    public static final Property f576o = new c(Float.class, "growFraction");
    public final Context a;
    public final g60 b;
    public ValueAnimator d;
    public ValueAnimator e;
    public boolean f;
    public boolean g;
    public float h;
    public List i;
    public ei j;
    public boolean k;
    public float l;
    public int n;
    public final Paint m = new Paint();
    public pj c = new pj();

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            hx1.this.e();
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            hx1.super.setVisible(false, false);
            hx1.this.d();
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends Property {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(hx1 hx1Var) {
            return Float.valueOf(hx1Var.g());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(hx1 hx1Var, Float f) {
            hx1Var.m(f.floatValue());
        }
    }

    public hx1(Context context, g60 g60Var) {
        this.a = context;
        this.b = g60Var;
        setAlpha(255);
    }

    public final void d() {
        ei eiVar = this.j;
        if (eiVar != null) {
            eiVar.a(this);
        }
        List<ei> list = this.i;
        if (list != null && !this.k) {
            for (ei eiVar2 : list) {
                eiVar2.a(this);
            }
        }
    }

    public final void e() {
        ei eiVar = this.j;
        if (eiVar != null) {
            eiVar.b(this);
        }
        List<ei> list = this.i;
        if (list != null && !this.k) {
            for (ei eiVar2 : list) {
                eiVar2.b(this);
            }
        }
    }

    public final void f(ValueAnimator... valueAnimatorArr) {
        boolean z = this.k;
        this.k = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.k = z;
    }

    public float g() {
        if (!this.b.b() && !this.b.a()) {
            return 1.0f;
        }
        if (!this.g && !this.f) {
            return this.l;
        }
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean h() {
        return p(false, false, false);
    }

    public boolean i() {
        ValueAnimator valueAnimator = this.e;
        if ((valueAnimator != null && valueAnimator.isRunning()) || this.g) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        if (!j() && !i()) {
            return false;
        }
        return true;
    }

    public boolean j() {
        ValueAnimator valueAnimator = this.d;
        if ((valueAnimator != null && valueAnimator.isRunning()) || this.f) {
            return true;
        }
        return false;
    }

    public final void k() {
        if (this.d == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, f576o, 0.0f, 1.0f);
            this.d = ofFloat;
            ofFloat.setDuration(500L);
            this.d.setInterpolator(nj.b);
            o(this.d);
        }
        if (this.e == null) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this, f576o, 1.0f, 0.0f);
            this.e = ofFloat2;
            ofFloat2.setDuration(500L);
            this.e.setInterpolator(nj.b);
            n(this.e);
        }
    }

    public void l(ei eiVar) {
        if (this.i == null) {
            this.i = new ArrayList();
        }
        if (!this.i.contains(eiVar)) {
            this.i.add(eiVar);
        }
    }

    public void m(float f) {
        if (this.l != f) {
            this.l = f;
            invalidateSelf();
        }
    }

    public final void n(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    public final void o(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    public boolean p(boolean z, boolean z2, boolean z3) {
        boolean z4;
        float a2 = this.c.a(this.a.getContentResolver());
        if (z3 && a2 > 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        return q(z, z2, z4);
    }

    public boolean q(boolean z, boolean z2, boolean z3) {
        ValueAnimator valueAnimator;
        boolean z4;
        boolean a2;
        k();
        if (!isVisible() && !z) {
            return false;
        }
        if (z) {
            valueAnimator = this.d;
        } else {
            valueAnimator = this.e;
        }
        if (!z3) {
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                f(valueAnimator);
            }
            return super.setVisible(z, false);
        } else if (z3 && valueAnimator.isRunning()) {
            return false;
        } else {
            if (z && !super.setVisible(z, false)) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z) {
                a2 = this.b.b();
            } else {
                a2 = this.b.a();
            }
            if (!a2) {
                f(valueAnimator);
                return z4;
            }
            if (!z2 && valueAnimator.isPaused()) {
                valueAnimator.resume();
            } else {
                valueAnimator.start();
            }
            return z4;
        }
    }

    public boolean r(ei eiVar) {
        List list = this.i;
        if (list != null && list.contains(eiVar)) {
            this.i.remove(eiVar);
            if (this.i.isEmpty()) {
                this.i = null;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.n = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.m.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return p(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        q(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        q(false, true, false);
    }
}
