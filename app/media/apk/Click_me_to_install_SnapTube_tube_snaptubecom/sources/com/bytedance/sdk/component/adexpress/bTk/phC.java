package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class phC extends FrameLayout {
    private Context EW;
    private ImageView NP;
    private ImageView Zd;
    private AnimatorSet bTk;
    private AnimatorSet dZO;
    private ImageView lc;
    private TextView oA;
    private AnimatorSet oIF;
    private AnimatorSet seu;

    public phC(@NonNull Context context) {
        super(context);
        this.bTk = new AnimatorSet();
        this.oIF = new AnimatorSet();
        this.dZO = new AnimatorSet();
        this.seu = new AnimatorSet();
        this.EW = context;
        lc();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setGuideText(String str) {
        this.oA.setText(str);
    }

    private void Zd() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.NP, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.lc, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.lc, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.Zd, "alpha", 0.0f, 1.0f);
        this.dZO.setDuration(300L);
        this.dZO.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.NP, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), 90.0f));
        ofFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), 90.0f));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.phC.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) phC.this.Zd.getLayoutParams();
                layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                phC.this.Zd.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.lc, "translationX", 0.0f, com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), 90.0f));
        ofFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.seu.setDuration(1500L);
        this.seu.playTogether(ofFloat5, ofInt, ofFloat6);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.NP, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.Zd, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.lc, "alpha", 1.0f, 0.0f);
        this.oIF.setDuration(50L);
        this.oIF.playTogether(ofFloat7, ofFloat8, ofFloat9);
        this.bTk.playSequentially(this.dZO, this.seu, this.oIF);
    }

    private void lc() {
        ImageView imageView = new ImageView(this.EW);
        this.Zd = imageView;
        imageView.setBackgroundResource(com.bytedance.sdk.component.utils.du.Zd(this.EW, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 30.0f);
        addView(this.Zd, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.EW);
        this.lc = imageView2;
        imageView2.setImageResource(com.bytedance.sdk.component.utils.du.Zd(this.EW, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 50.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 30.0f);
        addView(this.lc, layoutParams2);
        ImageView imageView3 = new ImageView(this.EW);
        this.NP = imageView3;
        imageView3.setImageResource(com.bytedance.sdk.component.utils.du.Zd(this.EW, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 80.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 30.0f);
        addView(this.NP, layoutParams3);
        TextView textView = new TextView(this.EW);
        this.oA = textView;
        textView.setTextColor(-1);
        this.oA.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.oA, layoutParams4);
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.phC.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) phC.this.NP.getLayoutParams();
                layoutParams5.topMargin = (int) ((phC.this.lc.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(phC.this.getContext(), 7.0f));
                int EW = (-phC.this.lc.getMeasuredWidth()) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(phC.this.EW, 30.0f));
                layoutParams5.leftMargin = EW;
                layoutParams5.setMarginStart(EW);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                phC.this.NP.setLayoutParams(layoutParams5);
                FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) phC.this.Zd.getLayoutParams();
                layoutParams6.topMargin = (int) ((phC.this.lc.getMeasuredHeight() / 2.0f) - com.bytedance.sdk.component.adexpress.Zd.dZO.EW(phC.this.getContext(), 5.0f));
                layoutParams6.leftMargin = (int) ((phC.this.lc.getMeasuredWidth() / 2.0f) + ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(phC.this.EW, 30.0f)));
                layoutParams5.setMarginStart(layoutParams5.leftMargin);
                layoutParams5.setMarginEnd(layoutParams5.rightMargin);
                phC.this.Zd.setLayoutParams(layoutParams6);
            }
        });
    }

    public void EW() {
        Zd();
        this.bTk.start();
        this.bTk.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.bTk.phC.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                phC.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.phC.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        phC.this.bTk.start();
                    }
                }, 200L);
            }
        });
    }

    public void NP() {
        try {
            AnimatorSet animatorSet = this.bTk;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.dZO;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.seu;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.oIF;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
