package com.bytedance.sdk.openadsdk.mediation.oIF.EW;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class oA extends PAGInterstitialAd {
    private final PAGInterstitialRequest EW;
    private Context NP;
    private final PAGInterstitialAdLoadListener Zd;
    private PAGInterstitialAdInteractionCallback bTk;
    private EW lc;
    private PAGInterstitialAdInteractionListener oA;
    private final AtomicBoolean oIF = new AtomicBoolean(false);

    public oA(PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        Context context;
        this.EW = pAGInterstitialRequest;
        if (pAGInterstitialRequest.getContext() == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        } else {
            context = pAGInterstitialRequest.getContext();
        }
        this.NP = context;
        this.Zd = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        EW ew = this.lc;
        if (ew != null) {
            return ew.EW();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        EW ew = this.lc;
        if (ew == null) {
            return null;
        }
        return ew.lc();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        EW ew = this.lc;
        if (ew != null && ew.NP()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.bTk = pAGInterstitialAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.oA = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(@Nullable Activity activity) {
        if (this.oIF.compareAndSet(false, true)) {
            this.lc.EW(this.oA, this.bTk, activity);
            return;
        }
        PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback = this.bTk;
        if (pAGInterstitialAdInteractionCallback != null) {
            pAGInterstitialAdInteractionCallback.onAdShowFailed(new PAGErrorModel(99999, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(99999)));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    public void EW(String str, String str2) {
        EW EW = EW.EW(this.EW, this.NP, str, str2);
        this.lc = EW;
        EW.EW(true, new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.oA.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                oA.this.Zd.onError(ew.EW, ew.NP);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc
            public void EW() {
                oA.this.Zd.onAdLoaded(oA.this);
            }
        });
    }
}
