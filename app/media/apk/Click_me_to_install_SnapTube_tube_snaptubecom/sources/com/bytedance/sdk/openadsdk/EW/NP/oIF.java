package com.bytedance.sdk.openadsdk.EW.NP;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class oIF implements bTk {
    private final PAGNativeAdInteractionListener EW;

    public oIF(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.EW = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.EW.NP.bTk
    public boolean NP() {
        if (this.EW != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.NP.oIF.1
            @Override // java.lang.Runnable
            public void run() {
                if (oIF.this.EW != null) {
                    oIF.this.EW.onAdClicked();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.EW.NP.bTk
    public void EW(PAGNativeAd pAGNativeAd) {
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.NP.oIF.2
            @Override // java.lang.Runnable
            public void run() {
                if (oIF.this.EW != null) {
                    oIF.this.EW.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.EW.NP.bTk
    public void EW() {
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.NP.oIF.3
            @Override // java.lang.Runnable
            public void run() {
                if (oIF.this.EW != null) {
                    oIF.this.EW.onAdDismissed();
                }
            }
        });
    }
}
