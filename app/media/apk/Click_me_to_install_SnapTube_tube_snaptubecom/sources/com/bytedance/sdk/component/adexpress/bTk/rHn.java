package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
/* loaded from: classes.dex */
public class rHn extends RelativeLayout {
    private String AJB;
    private ImageView EW;
    private ImageView NP;
    private int YB;
    private TextView Zd;
    private AnimatorSet bTk;
    private AnimatorSet dZO;
    private ImageView lc;
    private TextView oA;
    private AnimatorSet oIF;
    private AnimatorSet seu;

    public rHn(Context context) {
        super(context);
        this.bTk = new AnimatorSet();
        this.oIF = new AnimatorSet();
        this.dZO = new AnimatorSet();
        this.seu = new AnimatorSet();
        this.YB = 100;
        EW(context);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.bTk;
    }

    public void lc() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.EW, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.EW, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.EW, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), -this.YB));
        ofFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(0, (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), this.YB));
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.bTk.rHn.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (rHn.this.lc != null) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) rHn.this.lc.getLayoutParams();
                    layoutParams.height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    rHn.this.lc.setLayoutParams(layoutParams);
                }
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.lc, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.lc, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.NP, "alpha", 0.0f, 1.0f);
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.NP, "alpha", 1.0f, 0.0f);
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.NP, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.NP, "scaleY", 0.0f, 1.0f);
        ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(this.NP, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), -this.YB));
        ofFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.oIF.setDuration(50L);
        this.seu.setDuration(1500L);
        this.dZO.setDuration(50L);
        this.oIF.playTogether(ofFloat2, ofFloat7, ofFloat5);
        this.dZO.playTogether(ofFloat, ofFloat6, ofFloat8, ofFloat9, ofFloat4);
        this.seu.playTogether(ofFloat3, ofInt, ofFloat10);
        this.bTk.playSequentially(this.dZO, this.seu, this.oIF);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        NP();
    }

    public void setGuideText(String str) {
        TextView textView = this.Zd;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.oA != null) {
            if (TextUtils.isEmpty(str)) {
                this.oA.setText("");
            } else {
                this.oA.setText(str);
            }
        }
    }

    public void EW(Context context) {
        if (context == null) {
            context = com.bytedance.sdk.component.adexpress.Zd.EW();
        }
        if (CampaignEx.CLICKMODE_ON.equals(this.AJB)) {
            addView(com.bytedance.sdk.component.adexpress.lc.EW.bTk(context));
            this.YB = (int) (this.YB * 1.25d);
        } else {
            addView(com.bytedance.sdk.component.adexpress.lc.EW.oA(context));
        }
        this.EW = (ImageView) findViewById(2097610734);
        this.NP = (ImageView) findViewById(2097610735);
        this.Zd = (TextView) findViewById(2097610730);
        this.lc = (ImageView) findViewById(2097610733);
        this.oA = (TextView) findViewById(2097610731);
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
            AnimatorSet animatorSet3 = this.oIF;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.seu;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
        }
    }

    public rHn(Context context, String str) {
        super(context);
        this.bTk = new AnimatorSet();
        this.oIF = new AnimatorSet();
        this.dZO = new AnimatorSet();
        this.seu = new AnimatorSet();
        this.YB = 100;
        setClipChildren(false);
        this.AJB = str;
        EW(context);
    }

    public void EW() {
        lc();
        this.bTk.start();
        this.bTk.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.component.adexpress.bTk.rHn.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                rHn.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.bTk.rHn.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        rHn.this.bTk.start();
                    }
                }, 200L);
            }
        });
    }
}
