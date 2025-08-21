package com.bytedance.sdk.component.adexpress.dynamic.animation.EW;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jio;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class Zd implements jio {
    com.bytedance.sdk.component.adexpress.dynamic.Zd.EW NP;
    public View lc;
    private Set<ScheduledFuture<?>> Zd = new HashSet();
    public List<ObjectAnimator> EW = EW();

    /* loaded from: classes.dex */
    public class EW implements Runnable {
        ObjectAnimator EW;
        ScheduledFuture<?> NP;

        public EW(ObjectAnimator objectAnimator) {
            this.EW = objectAnimator;
        }

        public void EW(ScheduledFuture<?> scheduledFuture) {
            this.NP = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc() != null) {
                com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc().lc().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.EW.resume();
                    }
                });
                if (this.NP != null) {
                    Zd.this.Zd.remove(this.NP);
                }
            }
        }
    }

    public Zd(View view, com.bytedance.sdk.component.adexpress.dynamic.Zd.EW ew) {
        this.lc = view;
        this.NP = ew;
    }

    public abstract List<ObjectAnimator> EW();

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jio
    public void NP() {
        List<ObjectAnimator> list = this.EW;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        for (ScheduledFuture<?> scheduledFuture : this.Zd) {
            scheduledFuture.cancel(true);
        }
    }

    public void lc() {
        List<ObjectAnimator> list = this.EW;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.NP.PS() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        EW ew = new EW(objectAnimator);
                        ScheduledFuture<?> EW2 = com.bytedance.sdk.component.adexpress.Zd.Zd.EW(ew, (long) (Zd.this.NP.PS() * 1000.0d), TimeUnit.MILLISECONDS);
                        ew.EW(EW2);
                        Zd.this.Zd.add(EW2);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }
                });
            }
        }
    }

    public ObjectAnimator EW(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.NP.Wd() * 1000.0d));
        if (this.NP.Jjt() > 0) {
            objectAnimator.setRepeatCount(this.NP.Jjt() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.NP.Mw())) {
            if (!"alternate".equals(this.NP.Mw()) && !"alternate-reverse".equals(this.NP.Mw())) {
                objectAnimator.setRepeatMode(1);
            } else {
                objectAnimator.setRepeatMode(2);
            }
        }
        if ("ease-in-out".equals(this.NP.dms())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if ("ease-in".equals(this.NP.Mw())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if ("ease-out".equals(this.NP.Mw())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.animation.EW.Zd.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    Zd.this.lc.setVisibility(0);
                    if (Zd.this.lc.getParent() instanceof com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk) {
                        ((View) Zd.this.lc.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }
}
