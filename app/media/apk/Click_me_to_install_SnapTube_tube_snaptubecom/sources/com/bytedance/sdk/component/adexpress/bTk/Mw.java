package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class Mw extends FrameLayout {
    private Context EW;
    private ImageView NP;
    private AnimatorSet Zd;
    private TextView bTk;
    private fH lc;
    private boolean oA;

    public Mw(@NonNull Context context) {
        super(context);
        this.oA = true;
        this.EW = context;
        this.Zd = new AnimatorSet();
        lc();
        Zd();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.Mw.1
            @Override // java.lang.Runnable
            public void run() {
                int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.EW, 50.0f);
                int EW2 = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.EW, 50.0f);
                if (Mw.this.lc.getMeasuredHeight() > 0) {
                    EW = Mw.this.lc.getMeasuredHeight();
                }
                if (Mw.this.lc.getMeasuredWidth() > 0) {
                    EW2 = Mw.this.lc.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) Mw.this.NP.getLayoutParams();
                layoutParams.topMargin = ((int) ((EW / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.EW, 40.0f));
                layoutParams.leftMargin = ((int) ((EW2 / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.EW, 20.0f));
                layoutParams.bottomMargin = (int) (((-EW) / 2.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-EW2) / 2.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Mw.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                Mw.this.NP.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.bTk.setVisibility(0);
        this.bTk.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.bTk.setTextColor(i);
    }

    private void Zd() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.NP, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat.setDuration(600L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.Mw.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (Mw.this.oA) {
                    Mw.this.lc.EW();
                }
                Mw mw = Mw.this;
                mw.oA = !mw.oA;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(Mw.this.NP, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                Mw.this.NP.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.NP, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        ofFloat2.setDuration(600L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.Zd.playTogether(ofFloat, ofFloat2);
    }

    private void lc() {
        this.lc = new fH(this.EW);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 50.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 40.0f);
        int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 20.0f);
        layoutParams.leftMargin = EW;
        layoutParams.setMarginStart(EW);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.lc, layoutParams);
        this.NP = new ImageView(this.EW);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 78.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 78.0f));
        this.NP.setImageResource(com.bytedance.sdk.component.utils.du.Zd(this.EW, "tt_splash_hand"));
        addView(this.NP, layoutParams2);
        TextView textView = new TextView(this.EW);
        this.bTk = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 10.0f);
        addView(this.bTk, layoutParams3);
        this.bTk.setVisibility(8);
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
