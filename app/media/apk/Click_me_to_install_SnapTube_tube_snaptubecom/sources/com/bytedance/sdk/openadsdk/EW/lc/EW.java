package com.bytedance.sdk.openadsdk.EW.lc;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class EW implements PAGInterstitialAdLoadListener {
    private final PAGInterstitialAdLoadListener EW;

    public EW(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.EW = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
    public void onError(final int i, final String str) {
        if (this.EW == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.lc.EW.1
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.EW != null) {
                    EW.this.EW.onError(i, str);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: EW */
    public void onAdLoaded(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.lc.EW.2
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.EW != null) {
                    EW.this.EW.onAdLoaded(pAGInterstitialAd);
                }
            }
        });
    }
}
