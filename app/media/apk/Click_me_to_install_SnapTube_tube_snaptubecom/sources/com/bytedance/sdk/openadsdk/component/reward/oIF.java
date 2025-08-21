package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class oIF implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener EW;

    public oIF(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.EW = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: EW */
    public void onAdLoaded(final PAGRewardedAd pAGRewardedAd) {
        if (this.EW != null) {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.oIF.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = oIF.this.EW;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
    public void onError(final int i, final String str) {
        if (this.EW != null) {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.oIF.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = oIF.this.EW;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }
}
