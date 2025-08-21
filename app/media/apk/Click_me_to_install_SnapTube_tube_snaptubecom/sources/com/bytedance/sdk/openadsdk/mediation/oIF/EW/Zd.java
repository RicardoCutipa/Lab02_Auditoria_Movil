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
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class Zd extends PAGInterstitialAd {
    private static final String EW = "Zd";
    private final AtomicBoolean AJB = new AtomicBoolean(false);
    private final PAGInterstitialRequest NP;
    private Context Zd;
    private String bTk;
    private PAGInterstitialAdInteractionCallback dZO;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW lc;
    private PAGInterstitialAdLoadListener oA;
    private PAGInterstitialAdInteractionListener oIF;
    private com.bytedance.sdk.openadsdk.mediation.NP seu;

    public Zd(PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        Context context;
        this.NP = pAGInterstitialRequest;
        if (pAGInterstitialRequest.getContext() == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        } else {
            context = pAGInterstitialRequest.getContext();
        }
        this.Zd = context;
        this.oA = pAGInterstitialAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew = this.lc;
        if (ew != null) {
            return ew.dZO();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.seu == null) {
            this.seu = new com.bytedance.sdk.openadsdk.mediation.NP(this.lc, "Interstitial");
        }
        return this.seu;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW ew = this.lc;
        if (ew != null && ew.seu()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.dZO = pAGInterstitialAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.oIF = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(@Nullable Activity activity) {
        if (!this.AJB.compareAndSet(false, true)) {
            PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback = this.dZO;
            if (pAGInterstitialAdInteractionCallback != null) {
                pAGInterstitialAdInteractionCallback.onAdShowFailed(new PAGErrorModel(99999, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(99999)));
                return;
            }
            return;
        }
        this.lc.EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.Zd.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (Zd.this.oIF != null) {
                    Zd.this.oIF.onAdClicked();
                }
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (Zd.this.oIF != null) {
                    Zd.this.oIF.onAdDismissed();
                }
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (Zd.this.seu == null) {
                    Zd zd = Zd.this;
                    zd.seu = new com.bytedance.sdk.openadsdk.mediation.NP(zd.lc, "Interstitial");
                }
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdReturnRevenue(Zd.this.seu.EW(hashMap));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (Zd.this.oIF != null) {
                    Zd.this.oIF.onAdShowed();
                }
                if (Zd.this.dZO != null) {
                    Zd.this.dZO.onAdShowed();
                }
            }
        });
        this.lc.EW(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void NP(String str, String str2) {
        this.lc = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.EW(this.Zd, str);
        HashMap hashMap = new HashMap();
        Map<String, Object> extraInfo = this.NP.getExtraInfo();
        if (extraInfo != null) {
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        this.lc.EW(new Zd.EW().EW(0.5f).lc(true).lc(str2).EW("publisher_bundle", this.NP.getNetworkExtrasBundle()).lc(this.NP.getMuteStatus()).EW(hashMap).EW(), new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.Zd.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                Zd.this.oA.onError(ew.EW, ew.NP);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc
            public void EW() {
                Zd.this.oA.onAdLoaded(Zd.this);
            }
        });
    }

    public void EW(String str, String str2) {
        this.bTk = str;
        NP(str, str2);
    }
}
