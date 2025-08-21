package o;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.animation.Interpolator;
/* loaded from: classes3.dex */
public abstract class t70 {
    public long b = 1000;
    public AnimatorSet a = new AnimatorSet();

    public static void e(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setRotation(0.0f);
        view.setRotationY(0.0f);
        view.setRotationX(0.0f);
        view.setPivotX(view.getMeasuredWidth() / 2.0f);
        view.setPivotY(view.getMeasuredHeight() / 2.0f);
    }

    public t70 a(Animator.AnimatorListener animatorListener) {
        this.a.addListener(animatorListener);
        return this;
    }

    public void b() {
        j();
    }

    public AnimatorSet c() {
        return this.a;
    }

    public abstract void d(View view);

    public t70 f(long j) {
        this.b = j;
        return this;
    }

    public t70 g(Interpolator interpolator) {
        this.a.setInterpolator(interpolator);
        return this;
    }

    public t70 h(long j) {
        c().setStartDelay(j);
        return this;
    }

    public t70 i(View view) {
        e(view);
        d(view);
        return this;
    }

    public void j() {
        this.a.setDuration(this.b);
        this.a.start();
    }
}
