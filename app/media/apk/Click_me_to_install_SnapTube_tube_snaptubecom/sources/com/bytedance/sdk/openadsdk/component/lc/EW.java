package com.bytedance.sdk.openadsdk.component.lc;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.openadsdk.EW.lc.NP {
    private final PAGInterstitialAdInteractionListener EW;

    public EW(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.EW = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.EW.lc.NP
    public void EW() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.EW;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.EW.lc.NP
    public void NP() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.EW;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.EW;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }
}
