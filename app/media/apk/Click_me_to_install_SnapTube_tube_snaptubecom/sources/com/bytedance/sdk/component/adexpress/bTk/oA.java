package com.bytedance.sdk.component.adexpress.bTk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
/* loaded from: classes.dex */
public class oA extends FrameLayout {
    private ImageView EW;
    private AnimatorSet NP;

    public oA(Context context) {
        super(context);
        lc();
        Zd();
    }

    private void Zd() {
        this.NP = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.EW, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        ofFloat.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.EW, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        ofFloat2.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.NP.playTogether(ofFloat, ofFloat2);
    }

    private void lc() {
        ImageView imageView = new ImageView(getContext());
        this.EW = imageView;
        imageView.setImageResource(com.bytedance.sdk.component.utils.du.Zd(getContext(), "tt_white_hand"));
        int EW = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(EW, EW);
        layoutParams.gravity = 17;
        addView(this.EW, layoutParams);
    }

    public void EW() {
        AnimatorSet animatorSet = this.NP;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void NP() {
        AnimatorSet animatorSet = this.NP;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
