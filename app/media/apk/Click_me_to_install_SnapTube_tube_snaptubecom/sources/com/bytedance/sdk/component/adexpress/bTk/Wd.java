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
public class Wd extends FrameLayout {
    private Context EW;
    private ImageView NP;
    private AnimatorSet Zd;
    private TextView bTk;
    private Zd lc;
    private boolean oA;

    public Wd(@NonNull Context context) {
        super(context);
        this.oA = true;
        this.EW = context;
        this.Zd = new AnimatorSet();
        lc();
        Zd();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.Wd.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) Wd.this.NP.getLayoutParams();
                layoutParams.topMargin = ((int) ((Wd.this.lc.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Wd.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Wd.this.EW, 20.0f));
                layoutParams.leftMargin = ((int) ((Wd.this.lc.getMeasuredWidth() / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Wd.this.getContext(), 5.0f))) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Wd.this.EW, 20.0f));
                layoutParams.bottomMargin = (int) (((-Wd.this.lc.getMeasuredHeight()) / 2.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Wd.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-Wd.this.lc.getMeasuredWidth()) / 2.0f) + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(Wd.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                Wd.this.NP.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.bTk.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.bTk.setTextColor(i);
    }

    private void Zd() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.NP, "scaleX", 1.0f, 0.8f);
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.Wd.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (Wd.this.oA) {
                    Wd.this.lc.EW();
                    Wd.this.lc.setAlpha(1.0f);
                } else {
                    Wd.this.lc.NP();
                    Wd.this.lc.setAlpha(0.0f);
                }
                Wd wd = Wd.this;
                wd.oA = !wd.oA;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(Wd.this.NP, "alpha", 0.0f, 1.0f);
                ofFloat2.setDuration(200L);
                ofFloat2.setInterpolator(new LinearInterpolator());
                ofFloat2.start();
                Wd.this.NP.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.NP, "scaleY", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.Zd.playTogether(ofFloat, ofFloat2);
    }

    private void lc() {
        this.lc = new Zd(this.EW);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 80.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 80.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 20.0f);
        int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 20.0f);
        layoutParams.leftMargin = EW;
        layoutParams.setMarginStart(EW);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.lc, layoutParams);
        this.lc.EW();
        this.NP = new ImageView(this.EW);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 80.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 80.0f));
        this.NP.setImageResource(com.bytedance.sdk.component.utils.du.Zd(this.EW, "tt_splash_hand"));
        addView(this.NP, layoutParams2);
        TextView textView = new TextView(this.EW);
        this.bTk = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 10.0f);
        addView(this.bTk, layoutParams3);
    }

    public void NP() {
        AnimatorSet animatorSet = this.Zd;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        Zd zd = this.lc;
        if (zd != null) {
            zd.NP();
        }
    }

    public void EW() {
        this.Zd.start();
    }
}
