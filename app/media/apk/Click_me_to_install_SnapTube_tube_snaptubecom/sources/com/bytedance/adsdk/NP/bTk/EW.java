package com.bytedance.adsdk.NP.bTk;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
/* loaded from: classes.dex */
public abstract class EW extends ValueAnimator {
    private final Set<ValueAnimator.AnimatorUpdateListener> EW = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorListener> NP = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorPauseListener> lc = new CopyOnWriteArraySet();

    public void EW(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.NP) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationStart(this, z);
            } else {
                animatorListener.onAnimationStart(this);
            }
        }
    }

    public void NP(boolean z) {
        for (Animator.AnimatorListener animatorListener : this.NP) {
            if (Build.VERSION.SDK_INT >= 26) {
                animatorListener.onAnimationEnd(this, z);
            } else {
                animatorListener.onAnimationEnd(this);
            }
        }
    }

    public void Zd() {
        for (Animator.AnimatorPauseListener animatorPauseListener : this.lc) {
            animatorPauseListener.onAnimationPause(this);
        }
    }

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.NP.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.lc.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.EW.add(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public void lc() {
        for (ValueAnimator.AnimatorUpdateListener animatorUpdateListener : this.EW) {
            animatorUpdateListener.onAnimationUpdate(this);
        }
    }

    public void oA() {
        for (Animator.AnimatorPauseListener animatorPauseListener : this.lc) {
            animatorPauseListener.onAnimationResume(this);
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.NP.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.EW.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.NP.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.lc.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.EW.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    public void EW() {
        for (Animator.AnimatorListener animatorListener : this.NP) {
            animatorListener.onAnimationRepeat(this);
        }
    }

    public void NP() {
        for (Animator.AnimatorListener animatorListener : this.NP) {
            animatorListener.onAnimationCancel(this);
        }
    }
}
