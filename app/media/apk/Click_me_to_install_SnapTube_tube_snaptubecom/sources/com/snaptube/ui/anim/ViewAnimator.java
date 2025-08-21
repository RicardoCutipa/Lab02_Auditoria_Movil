package com.snaptube.ui.anim;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import com.snaptube.ui.anim.ViewAnimator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.fj;
import o.hj;
import o.ij;
import o.j24;
/* loaded from: classes4.dex */
public class ViewAnimator {
    public AnimatorSet g;
    public hj i;
    public ij j;
    public List a = new ArrayList();
    public long b = 3000;
    public long c = 0;
    public Interpolator d = null;
    public int e = 0;
    public int f = 1;
    public View h = null;
    public ViewAnimator k = null;
    public ViewAnimator l = null;
    public j24 m = null;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface RepeatMode {
    }

    /* loaded from: classes4.dex */
    public class a implements Animator.AnimatorListener {
        public a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (ViewAnimator.this.j != null) {
                ViewAnimator.this.j.onStop();
            }
            if (ViewAnimator.this.l != null) {
                ViewAnimator.this.l.k = null;
                ViewAnimator.this.l.s();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewAnimator.this.i != null) {
                ViewAnimator.this.i.onStart();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewAnimator.this.g.start();
            ViewAnimator.this.h.getViewTreeObserver().removeOnPreDrawListener(this);
            return false;
        }
    }

    public static fj i(View... viewArr) {
        return new ViewAnimator().h(viewArr);
    }

    public fj h(View... viewArr) {
        fj fjVar = new fj(this, viewArr);
        this.a.add(fjVar);
        return fjVar;
    }

    public ViewAnimator j(j24 j24Var) {
        this.m = j24Var;
        return this;
    }

    public void k() {
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ViewAnimator viewAnimator = this.l;
        if (viewAnimator != null) {
            viewAnimator.k();
            this.l = null;
        }
    }

    public AnimatorSet l() {
        ArrayList<Animator> arrayList = new ArrayList();
        for (fj fjVar : this.a) {
            List<Animator> e = fjVar.e();
            if (fjVar.g() != null) {
                for (Animator animator : e) {
                    animator.setInterpolator(fjVar.g());
                }
            }
            arrayList.addAll(e);
        }
        Iterator it2 = this.a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            fj fjVar2 = (fj) it2.next();
            if (fjVar2.k()) {
                this.h = fjVar2.i();
                break;
            }
        }
        for (Animator animator2 : arrayList) {
            if (animator2 instanceof ValueAnimator) {
                ValueAnimator valueAnimator = (ValueAnimator) animator2;
                valueAnimator.setRepeatCount(this.e);
                valueAnimator.setRepeatMode(this.f);
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setDuration(this.b);
        animatorSet.setStartDelay(this.c);
        Interpolator interpolator = this.d;
        if (interpolator != null) {
            animatorSet.setInterpolator(interpolator);
        }
        animatorSet.addListener(new a());
        return animatorSet;
    }

    public ViewAnimator m(long j) {
        this.b = j;
        return this;
    }

    public ViewAnimator n(Interpolator interpolator) {
        this.d = interpolator;
        return this;
    }

    public boolean o() {
        boolean z;
        boolean z2;
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null && animatorSet.isRunning()) {
            z = true;
        } else {
            z = false;
        }
        ViewAnimator viewAnimator = this.l;
        if (viewAnimator != null && viewAnimator.o()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void p(j24 j24Var, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            k();
        }
    }

    public ViewAnimator q(hj hjVar) {
        this.i = hjVar;
        return this;
    }

    public ViewAnimator r(ij ijVar) {
        this.j = ijVar;
        return this;
    }

    public ViewAnimator s() {
        ViewAnimator viewAnimator = this.k;
        if (viewAnimator != null) {
            viewAnimator.s();
        } else {
            AnimatorSet l = l();
            this.g = l;
            View view = this.h;
            if (view != null) {
                view.getViewTreeObserver().addOnPreDrawListener(new b());
            } else {
                l.start();
            }
        }
        j24 j24Var = this.m;
        if (j24Var != null) {
            j24Var.getLifecycle().a(new g() { // from class: o.tr8
                @Override // androidx.lifecycle.g
                public final void onStateChanged(j24 j24Var2, Lifecycle.Event event) {
                    ViewAnimator.this.p(j24Var2, event);
                }
            });
        }
        return this;
    }

    public ViewAnimator t(long j) {
        this.c = j;
        return this;
    }

    public fj u(View... viewArr) {
        ViewAnimator viewAnimator = new ViewAnimator();
        this.l = viewAnimator;
        viewAnimator.k = this;
        return viewAnimator.h(viewArr);
    }
}
