package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class NP extends FrameLayout {
    private Context AJB;
    private AnimatorSet EW;
    private ObjectAnimator NP;
    private View Zd;
    private View bTk;
    private int dZO;
    private boolean lc;
    private View oA;
    private ImageView oIF;
    private int seu;

    public NP(Context context, int i, int i2) {
        super(context);
        this.lc = false;
        this.EW = new AnimatorSet();
        this.dZO = i;
        this.seu = i2;
        this.AJB = context;
        lc();
        Zd();
    }

    private void Zd() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Zd, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Zd, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.oA, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.oA, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.bTk, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.bTk, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.oIF, "rotation", 0.0f, -20.0f, 0.0f);
        this.NP = ofFloat7;
        ofFloat7.setDuration(1000L);
        this.EW.setDuration(1500L);
        this.EW.setInterpolator(new AccelerateDecelerateInterpolator());
        this.EW.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4).with(ofFloat5).with(ofFloat6);
        this.EW.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.NP.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                NP.this.lc = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (NP.this.lc) {
                    return;
                }
                NP.this.NP.start();
                NP.this.EW.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void lc() {
        View view = new View(this.AJB);
        this.Zd = view;
        view.setBackground(EW("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (this.dZO * 0.45d), (int) (this.seu * 0.45d));
        layoutParams.gravity = 17;
        this.Zd.setLayoutParams(layoutParams);
        addView(this.Zd);
        View view2 = new View(this.AJB);
        this.oA = view2;
        view2.setBackground(EW("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (this.dZO * 0.25d), (int) (this.seu * 0.25d));
        layoutParams2.gravity = 17;
        this.oA.setLayoutParams(layoutParams2);
        addView(this.oA);
        View view3 = new View(this.AJB);
        this.bTk = view3;
        view3.setBackground(EW("#807BBEFF", "#FF7BBEFF"));
        int i = this.dZO;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (i * 0.25d), (int) (i * 0.25d));
        layoutParams3.gravity = 17;
        this.bTk.setLayoutParams(layoutParams3);
        addView(this.bTk);
        ImageView imageView = new ImageView(this.AJB);
        this.oIF = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_blue_hand"));
        this.oIF.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (this.dZO * 0.62d), (int) (this.seu * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.oIF.setLayoutParams(layoutParams4);
        addView(this.oIF);
    }

    public void NP() {
        this.lc = true;
        ObjectAnimator objectAnimator = this.NP;
        if (objectAnimator == null || this.EW == null) {
            return;
        }
        objectAnimator.cancel();
        this.EW.cancel();
    }

    private GradientDrawable EW(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    public void EW() {
        this.lc = false;
        ObjectAnimator objectAnimator = this.NP;
        if (objectAnimator == null || this.EW == null) {
            return;
        }
        objectAnimator.start();
        this.EW.start();
    }
}
