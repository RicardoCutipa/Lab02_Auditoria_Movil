package com.bytedance.sdk.openadsdk.adapter;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.oA.EW;
import java.util.Map;
/* loaded from: classes.dex */
public class PangleInterstitialAd extends PAGMInterstitialAd {
    private final PAGMInterstitialAdConfiguration EW;
    private final PAGMAdLoadCallback<PAGMInterstitialAd> NP;
    private PAGInterstitialAd lc;

    public PangleInterstitialAd(PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        this.EW = pAGMInterstitialAdConfiguration;
        this.NP = pAGMAdLoadCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        PAGInterstitialAd pAGInterstitialAd = this.lc;
        if (pAGInterstitialAd != null) {
            return pAGInterstitialAd.getMediaExtraInfo();
        }
        return super.getMediaExtraInfo();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        Map<String, Object> mediaExtraInfo;
        try {
            PAGInterstitialAd pAGInterstitialAd = this.lc;
            if (pAGInterstitialAd != null && (mediaExtraInfo = pAGInterstitialAd.getMediaExtraInfo()) != null && mediaExtraInfo.containsKey("request_id")) {
                return (String) mediaExtraInfo.get("request_id");
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public boolean isAdnPreload() {
        Map<String, Object> mediaExtraInfo;
        try {
            PAGInterstitialAd pAGInterstitialAd = this.lc;
            if (pAGInterstitialAd != null && (mediaExtraInfo = pAGInterstitialAd.getMediaExtraInfo()) != null && mediaExtraInfo.containsKey("is_cache")) {
                return ((Boolean) mediaExtraInfo.get("is_cache")).booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void loadAd() {
        EW ew = new EW();
        Bundle serverParameters = this.EW.getServerParameters();
        String string = serverParameters.getString("adn_slot_id");
        String bidResponse = this.EW.getBidResponse();
        PAGInterstitialRequest pAGInterstitialRequest = new PAGInterstitialRequest();
        pAGInterstitialRequest.setAdString(bidResponse);
        PangleMediationAdapter.addExtra(pAGInterstitialRequest, serverParameters);
        ew.createInterstitialAdLoader().loadAd(string, pAGInterstitialRequest, new PAGInterstitialAdLoadListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleInterstitialAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: EW */
            public void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
                PangleInterstitialAd.this.lc = pAGInterstitialAd;
                PangleInterstitialAd pangleInterstitialAd = PangleInterstitialAd.this;
                PangleAdapterUtil.setCpmAfterAdLoaded(pAGInterstitialAd, pangleInterstitialAd, pangleInterstitialAd.EW);
                PangleInterstitialAd.this.NP.onSuccess(PangleInterstitialAd.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
            public void onError(int i, String str) {
                PangleInterstitialAd.this.NP.onFailure(new PAGMErrorModel(i, str));
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd
    public void showAd(Activity activity) {
        this.lc.setAdInteractionListener(new PAGInterstitialAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleInterstitialAd.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                PAGMInterstitialAdCallback pAGMInterstitialAdCallback = PangleInterstitialAd.this.pagmInterstitialAdCallback;
                if (pAGMInterstitialAdCallback != null) {
                    pAGMInterstitialAdCallback.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                PAGMInterstitialAdCallback pAGMInterstitialAdCallback = PangleInterstitialAd.this.pagmInterstitialAdCallback;
                if (pAGMInterstitialAdCallback != null) {
                    pAGMInterstitialAdCallback.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGMInterstitialAdCallback pAGMInterstitialAdCallback = PangleInterstitialAd.this.pagmInterstitialAdCallback;
                if (pAGMInterstitialAdCallback != null) {
                    pAGMInterstitialAdCallback.onAdShowed();
                    PangleInterstitialAd.this.pagmInterstitialAdCallback.onAdReturnRevenue(null);
                }
            }
        });
        this.lc.show(activity);
    }
}
