package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
/* loaded from: classes.dex */
public class dZO extends rHn {
    private TextView EW;
    private ImageView NP;
    private ImageView Zd;
    private AnimatorSet bTk;
    private ImageView lc;
    private int oA;

    public dZO(Context context) {
        super(context);
        this.bTk = new AnimatorSet();
        NP(context);
    }

    private void NP(Context context) {
        addView(com.bytedance.sdk.component.adexpress.lc.EW.NP(context));
        this.NP = (ImageView) findViewById(2097610751);
        this.lc = (ImageView) findViewById(2097610750);
        this.Zd = (ImageView) findViewById(2097610749);
        this.EW = (TextView) findViewById(2097610748);
    }

    private void Zd() {
        ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        ofInt.setRepeatCount(-1);
        ofInt.start();
    }

    @Override // com.bytedance.sdk.component.adexpress.bTk.rHn
    public void EW(Context context) {
    }

    public float getAlphaColor() {
        return this.oA;
    }

    public void setAlphaColor(int i) {
        if (i >= 0 && i <= 60) {
            int i2 = i + 195;
            ImageView imageView = this.Zd;
            int rgb = Color.rgb(i2, i2, i2);
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView.setColorFilter(rgb, mode);
            int i3 = ((i + 20) % 60) + 195;
            this.lc.setColorFilter(Color.rgb(i3, i3, i3), mode);
            int i4 = ((i + 40) % 60) + 195;
            this.NP.setColorFilter(Color.rgb(i4, i4, i4), mode);
        }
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
        this.bTk.cancel();
    }
}
