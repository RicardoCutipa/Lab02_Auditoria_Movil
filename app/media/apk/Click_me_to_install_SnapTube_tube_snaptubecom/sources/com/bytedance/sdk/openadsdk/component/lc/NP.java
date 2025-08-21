package com.bytedance.sdk.openadsdk.component.lc;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class NP implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener EW;

    public NP(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.EW = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: EW */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.EW != null) {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.lc.NP.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = NP.this.EW;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
    public void onError(final int i, final String str) {
        if (this.EW != null) {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.lc.NP.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = NP.this.EW;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(i, str);
                    }
                }
            });
        }
    }
}
