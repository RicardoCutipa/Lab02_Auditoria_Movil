package com.bytedance.sdk.openadsdk.EW.NP;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class oA implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener EW;

    public oA(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.EW = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
    public void onError(final int i, final String str) {
        if (this.EW == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.NP.oA.1
            @Override // java.lang.Runnable
            public void run() {
                oA.this.EW.onError(i, str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    /* renamed from: EW */
    public void onAdLoaded(final PAGNativeAd pAGNativeAd) {
        if (this.EW == null) {
            return;
        }
        MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.EW.NP.oA.2
            @Override // java.lang.Runnable
            public void run() {
                oA.this.EW.onAdLoaded(pAGNativeAd);
            }
        });
    }
}
