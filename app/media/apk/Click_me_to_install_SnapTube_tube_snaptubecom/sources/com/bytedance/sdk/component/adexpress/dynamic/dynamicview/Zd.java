package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
/* loaded from: classes.dex */
public class Zd extends bTk {
    ObjectAnimator EW;
    ObjectAnimator NP;
    private int fg;
    private Runnable phC;

    public Zd(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.fg = 0;
        this.phC = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                Zd.this.EW();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.jio
    public void NP() {
        removeCallbacks(this.phC);
        ObjectAnimator objectAnimator = this.EW;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.EW.cancel();
        }
        ObjectAnimator objectAnimator2 = this.NP;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.NP.cancel();
        }
        super.NP();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.dZO - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.phC, 2500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW() {
        final View childAt = getChildAt(this.fg);
        final View childAt2 = getChildAt((this.fg + 1) % getChildCount());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.dZO + getChildAt(this.fg).getHeight())) / 2);
        this.EW = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.EW.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Zd.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.dZO + childAt2.getHeight()) / 2, 0.0f);
        this.NP = ofFloat2;
        ofFloat2.setInterpolator(new LinearInterpolator());
        this.NP.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Zd.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt2.setVisibility(0);
            }
        });
        this.EW.setDuration(500L);
        this.NP.setDuration(500L);
        this.EW.start();
        this.NP.start();
        int i = this.fg + 1;
        this.fg = i;
        this.fg = i % getChildCount();
        postDelayed(this.phC, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }
}
