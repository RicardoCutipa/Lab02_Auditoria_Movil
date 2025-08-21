package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class Jjt extends FrameLayout {
    private Context EW;
    private ImageView NP;
    private AnimatorSet Zd;
    private fH lc;
    private boolean oA;

    public Jjt(@NonNull Context context) {
        super(context);
        this.oA = true;
        this.EW = context;
        this.Zd = new AnimatorSet();
        lc();
        Zd();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.Jjt.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) Jjt.this.NP.getLayoutParams();
                layoutParams.topMargin = (int) ((Jjt.this.lc.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Jjt.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((Jjt.this.lc.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Jjt.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-Jjt.this.lc.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Jjt.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-Jjt.this.lc.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Jjt.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                Jjt.this.NP.setLayoutParams(layoutParams);
            }
        });
    }

    private void Zd() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.NP, "scaleX", 1.0f, 0.9f);
        ofFloat.setDuration(800L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.Jjt.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (Jjt.this.oA) {
                    Jjt.this.lc.EW();
                }
                Jjt jjt = Jjt.this;
                jjt.oA = !jjt.oA;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(Jjt.this.NP, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                ofFloat2.start();
                Jjt.this.NP.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.NP, "scaleY", 1.0f, 0.9f);
        ofFloat2.setDuration(800L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.Zd.playTogether(ofFloat, ofFloat2);
    }

    private void lc() {
        this.lc = new fH(this.EW);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 40.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.lc, layoutParams);
        this.NP = new ImageView(this.EW);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 62.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 62.0f));
        layoutParams2.gravity = 16;
        this.NP.setImageResource(com.bytedance.sdk.component.utils.du.Zd(this.EW, "tt_splash_hand"));
        addView(this.NP, layoutParams2);
    }

    public void NP() {
        AnimatorSet animatorSet = this.Zd;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        fH fHVar = this.lc;
        if (fHVar != null) {
            fHVar.NP();
        }
        ImageView imageView = this.NP;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void EW() {
        this.Zd.start();
    }
}
