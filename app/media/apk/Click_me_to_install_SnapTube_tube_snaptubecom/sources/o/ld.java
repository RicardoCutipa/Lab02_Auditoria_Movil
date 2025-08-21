package o;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import o.ld;
/* loaded from: classes4.dex */
public final class ld {
    public final View a;
    public final View b;
    public final View c;
    public final View d;

    /* loaded from: classes4.dex */
    public static final class a extends AnimatorListenerAdapter {
        public a() {
        }

        public static final void b(ld ldVar) {
            ViewGroup viewGroup;
            cr3.f(ldVar, "this$0");
            ViewParent parent = ldVar.c().getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(ldVar.c());
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            cr3.f(animator, "animation");
            ld.this.c().setVisibility(8);
            View c = ld.this.c();
            final ld ldVar = ld.this;
            c.post(new Runnable() { // from class: o.kd
                @Override // java.lang.Runnable
                public final void run() {
                    ld.a.b(ld.this);
                }
            });
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            cr3.f(animator, "animation");
            super.onAnimationStart(animator);
            ld.this.c().setPivotX(0.5f);
            ld.this.c().setPivotY(0.5f);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            cr3.f(animation, "animation");
            View d = ld.this.d();
            if (d != null) {
                d.setVisibility(8);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            cr3.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            cr3.f(animation, "animation");
            View d = ld.this.d();
            if (d != null) {
                d.setVisibility(0);
            }
        }
    }

    public ld(View view, View view2, View view3, View view4) {
        cr3.f(view, "originalView");
        cr3.f(view2, "animView");
        cr3.f(view3, "menuView");
        this.a = view;
        this.b = view2;
        this.c = view3;
        this.d = view4;
    }

    public static final void f(ld ldVar, ValueAnimator valueAnimator) {
        cr3.f(ldVar, "this$0");
        cr3.f(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type android.graphics.Point");
        Point point = (Point) animatedValue;
        ldVar.b.setX(point.x);
        ldVar.b.setY(point.y);
    }

    public static final void g(ld ldVar, ValueAnimator valueAnimator) {
        cr3.f(ldVar, "this$0");
        cr3.f(valueAnimator, "valueAnimator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        cr3.d(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float floatValue = ((Float) animatedValue).floatValue();
        ldVar.b.setScaleX(floatValue);
        ldVar.b.setScaleY(floatValue);
        if (valueAnimator.getAnimatedFraction() >= 0.9d) {
            ldVar.h(ldVar.c);
        }
    }

    public final View c() {
        return this.b;
    }

    public final View d() {
        return this.d;
    }

    public final void e(Animator.AnimatorListener animatorListener) {
        cr3.f(animatorListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        int[] iArr = new int[2];
        this.a.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.c.getLocationInWindow(iArr2);
        Point point = new Point();
        point.x = iArr[0];
        point.y = iArr[1] - (this.a.getHeight() / 2);
        Point point2 = new Point();
        point2.x = iArr2[0];
        point2.y = iArr2[1] + (this.c.getHeight() / 2);
        ValueAnimator ofObject = ValueAnimator.ofObject(new p90(new Point((this.a.getWidth() * 2) / 3, point.y)), point, point2);
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.id
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ld.f(ld.this, valueAnimator);
            }
        });
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.1f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: o.jd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ld.g(ld.this, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ofObject, ofFloat);
        animatorSet.setDuration(300L);
        animatorSet.addListener(animatorListener);
        animatorSet.addListener(new a());
        animatorSet.start();
    }

    public final void h(View view) {
        if (view.getAnimation() != null) {
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.2f, 1.0f, 1.2f, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        scaleAnimation.setDuration(100L);
        scaleAnimation.setRepeatCount(1);
        scaleAnimation.setRepeatMode(2);
        scaleAnimation.setFillAfter(false);
        view.startAnimation(scaleAnimation);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.1f, 1.0f, 0.1f, 1.0f, view.getWidth() / 2.0f, view.getHeight() / 2.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 0.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(scaleAnimation2);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setDuration(200L);
        animationSet.setAnimationListener(new b());
        View view2 = this.d;
        if (view2 != null) {
            view2.startAnimation(animationSet);
        }
    }
}
