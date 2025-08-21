package com.bytedance.sdk.openadsdk.component.reward.EW;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
/* loaded from: classes.dex */
public class Mw {
    com.bytedance.sdk.openadsdk.core.widget.seu EW;
    private final com.bytedance.sdk.openadsdk.core.model.UtC NP;
    private final int Zd;
    private com.bytedance.sdk.openadsdk.core.widget.dZO bTk;
    private final Context lc;
    private final EW oA;
    private AnimatorSet oIF;

    public Mw(EW ew) {
        this.lc = ew.kso;
        this.NP = ew.NP;
        this.Zd = ew.eZ;
        this.oA = ew;
    }

    public void EW() {
        try {
            if (rHn.lc(this.NP)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.dZO dzo = new com.bytedance.sdk.openadsdk.core.widget.dZO(this.lc);
            this.bTk = dzo;
            this.EW = dzo.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.oA.dZO downloadButton = this.bTk.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.oA.MsH.oA());
            }
            this.bTk.EW(this.NP, this.Zd);
        } catch (Throwable unused) {
        }
    }

    public void NP() {
        ValueAnimator ofInt = ValueAnimator.ofInt(1, 80);
        ofInt.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.Mw.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.seu seuVar = Mw.this.EW;
                if (seuVar != null) {
                    seuVar.setProgress(intValue);
                }
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(81, 99);
        ofInt2.setDuration(3000L);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.EW.Mw.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.seu seuVar = Mw.this.EW;
                if (seuVar != null) {
                    seuVar.setProgress(intValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.oIF = animatorSet;
        animatorSet.play(ofInt).before(ofInt2);
        this.oIF.start();
    }

    public View Zd() {
        return this.bTk;
    }

    public void lc() {
        AnimatorSet animatorSet = this.oIF;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
