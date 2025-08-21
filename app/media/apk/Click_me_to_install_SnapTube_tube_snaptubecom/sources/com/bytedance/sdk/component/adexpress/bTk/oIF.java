package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
/* loaded from: classes.dex */
public class oIF extends rHn {
    private TextView EW;
    private View NP;
    private AnimatorSet lc;

    public oIF(Context context) {
        super(context);
        this.lc = new AnimatorSet();
        NP(context);
    }

    private void NP(Context context) {
        View EW = com.bytedance.sdk.component.adexpress.lc.EW.EW(context);
        this.NP = EW;
        addView(EW);
        setClipChildren(false);
        this.EW = (TextView) findViewById(2097610748);
    }

    private void Zd() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.NP, "translationY", 0.0f, com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), -3.0f));
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(1000L);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.NP, "alpha", 1.0f, 0.8f);
        ofFloat2.setDuration(1000L);
        ofFloat2.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat2.setRepeatCount(-1);
        this.lc.playTogether(ofFloat, ofFloat2);
        this.lc.setDuration(1000L);
        this.lc.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.bTk.rHn
    public void EW(Context context) {
    }

    public void setButtonText(String str) {
        if (this.EW != null && !TextUtils.isEmpty(str)) {
            this.EW.setText(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.bTk.rHn
    public void EW() {
        Zd();
    }

    @Override // com.bytedance.sdk.component.adexpress.bTk.rHn
    public void NP() {
        this.lc.cancel();
    }
}
