package o;

import android.animation.ValueAnimator;
import android.view.View;
import com.snaptube.mixed_list.view.card.immerse.ImmersiveFocusDelegate;
/* loaded from: classes3.dex */
public final class rk3 implements jb3, lb3 {
    public static final b g = new b(null);
    public final View a;
    public final long b;
    public final float c;
    public final /* synthetic */ ImmersiveFocusDelegate d;
    public boolean e;
    public c f;

    /* loaded from: classes3.dex */
    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "v");
            rk3.this.k();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "v");
            rk3.this.m();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public final class c extends ValueAnimator {
        public int a;

        public c() {
        }

        public final boolean a() {
            if (this.a == 2) {
                return true;
            }
            return false;
        }

        public final boolean b() {
            if (this.a == 1) {
                return true;
            }
            return false;
        }

        public final void c() {
            this.a = 2;
        }

        public final void e() {
            this.a = 1;
        }

        public final void f() {
            this.a = 0;
        }
    }

    public rk3(View view, kb3 kb3Var, long j, float f) {
        cr3.f(view, "mImmerseTargetView");
        this.a = view;
        this.b = j;
        this.c = f;
        this.d = new ImmersiveFocusDelegate(view, kb3Var, 0.0f, 0.0f, 12, null);
        view.addOnAttachStateChangeListener(new a());
    }

    public static final void e(float f, rk3 rk3Var, c cVar, ValueAnimator valueAnimator) {
        cr3.f(rk3Var, "this$0");
        cr3.f(cVar, "$valueAnimator");
        cr3.f(valueAnimator, "animation");
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f2 = f + ((1.0f - f) * animatedFraction);
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        rk3Var.n(f2);
        if (animatedFraction >= 1.0f) {
            cVar.f();
        }
    }

    public static final void f(float f, rk3 rk3Var, c cVar, ValueAnimator valueAnimator) {
        cr3.f(rk3Var, "this$0");
        cr3.f(cVar, "$valueAnimator");
        cr3.f(valueAnimator, "animation");
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f2 = rk3Var.c;
        float f3 = f + ((f2 - f) * animatedFraction);
        if (f3 >= f2) {
            f2 = f3;
        }
        rk3Var.n(f2);
        if (animatedFraction >= 1.0f) {
            cVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        if (j()) {
            this.a.setAlpha(this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m() {
        l();
        c i = i();
        if (i != null && i.isRunning()) {
            i.cancel();
            i.removeAllUpdateListeners();
            this.f = null;
        }
    }

    @Override // o.lb3
    public void E() {
        this.d.E();
    }

    @Override // o.lb3
    public boolean G() {
        return this.d.G();
    }

    @Override // o.jb3
    public void g() {
        if (!j()) {
            return;
        }
        final c h = h();
        if (h.isRunning() && h.b()) {
            return;
        }
        h.cancel();
        h.removeAllUpdateListeners();
        final float alpha = this.a.getAlpha();
        if (alpha == this.c) {
            return;
        }
        h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.qk3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                rk3.f(alpha, this, h, valueAnimator);
            }
        });
        h.setDuration(this.b);
        h.e();
        h.start();
    }

    public final c h() {
        if (i() == null) {
            this.f = new c();
            c i = i();
            cr3.c(i);
            i.setFloatValues(0.0f, 1.0f);
        }
        c i2 = i();
        cr3.c(i2);
        return i2;
    }

    public final c i() {
        if (this.f == null) {
            c cVar = new c();
            this.f = cVar;
            cVar.setFloatValues(0.0f, 1.0f);
        }
        return this.f;
    }

    public boolean j() {
        return this.e;
    }

    @Override // o.lb3
    public void l() {
        this.d.l();
    }

    public final void n(float f) {
        this.a.setAlpha(f);
    }

    @Override // o.lb3
    public boolean r(int i, int i2) {
        return this.d.r(i, i2);
    }

    @Override // o.jb3
    public void u() {
        if (!j()) {
            return;
        }
        final c h = h();
        if (h.isRunning() && h.a()) {
            return;
        }
        h.cancel();
        h.removeAllUpdateListeners();
        final float alpha = this.a.getAlpha();
        if (alpha >= 1.0f) {
            return;
        }
        h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.pk3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                rk3.e(alpha, this, h, valueAnimator);
            }
        });
        h.setDuration(this.b);
        h.c();
        h.start();
    }

    public /* synthetic */ rk3(View view, kb3 kb3Var, long j, float f, int i, nf1 nf1Var) {
        this(view, (i & 2) != 0 ? null : kb3Var, (i & 4) != 0 ? 250L : j, (i & 8) != 0 ? 0.35f : f);
    }
}
