package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
/* loaded from: classes.dex */
public class lc extends FrameLayout {
    private Context EW;
    private ImageView NP;
    private TextView Zd;
    private AnimatorSet bTk;
    private ImageView lc;
    private PS oA;

    public lc(@NonNull Context context) {
        super(context);
        this.bTk = new AnimatorSet();
        this.EW = context;
        oA();
        bTk();
    }

    private void bTk() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.lc, "scaleX", 1.0f, 0.9f);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setRepeatMode(2);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.lc, "scaleY", 1.0f, 0.9f);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.bTk.setDuration(800L);
        this.bTk.playTogether(ofFloat, ofFloat2);
    }

    private void oA() {
        FrameLayout frameLayout = new FrameLayout(this.EW);
        this.oA = new PS(this.EW);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 95.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.oA, layoutParams);
        this.NP = new ImageView(this.EW);
        int EW = com.bytedance.sdk.component.utils.XiW.EW(this.EW, 60.0f);
        this.NP.setImageDrawable(com.bytedance.sdk.component.adexpress.Zd.seu.EW(1, null, null, new int[]{EW, EW}, Integer.valueOf(com.bytedance.sdk.component.utils.XiW.EW(this.EW, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 75.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.NP, layoutParams2);
        this.lc = new ImageView(this.EW);
        int EW2 = com.bytedance.sdk.component.utils.XiW.EW(this.EW, 50.0f);
        this.lc.setImageDrawable(com.bytedance.sdk.component.adexpress.Zd.seu.EW(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{EW2, EW2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 63.0f), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.EW, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.lc, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.EW);
        this.Zd = textView;
        textView.setTextColor(-1);
        this.Zd.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.Zd, layoutParams4);
    }

    public void EW() {
        this.bTk.start();
    }

    public void NP() {
        this.bTk.cancel();
    }

    public void Zd() {
        this.oA.NP();
        this.oA.lc();
    }

    public void lc() {
        this.oA.EW();
    }

    public void setGuideText(String str) {
        this.Zd.setText(str);
    }
}
