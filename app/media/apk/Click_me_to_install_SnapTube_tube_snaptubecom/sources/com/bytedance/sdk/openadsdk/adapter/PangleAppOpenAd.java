package com.bytedance.sdk.openadsdk.adapter;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdConfiguration;
import com.bytedance.sdk.openadsdk.oA.EW;
import java.util.Map;
/* loaded from: classes.dex */
public class PangleAppOpenAd extends PAGMAppOpenAd {
    private final PAGMAppOpenAdConfiguration EW;
    private final PAGMAdLoadCallback<PAGMAppOpenAd> NP;
    private PAGAppOpenAd lc;

    public PangleAppOpenAd(PAGMAppOpenAdConfiguration pAGMAppOpenAdConfiguration, PAGMAdLoadCallback<PAGMAppOpenAd> pAGMAdLoadCallback) {
        this.EW = pAGMAppOpenAdConfiguration;
        this.NP = pAGMAdLoadCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        PAGAppOpenAd pAGAppOpenAd = this.lc;
        if (pAGAppOpenAd != null) {
            return pAGAppOpenAd.getMediaExtraInfo();
        }
        return super.getMediaExtraInfo();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        Map<String, Object> mediaExtraInfo;
        try {
            PAGAppOpenAd pAGAppOpenAd = this.lc;
            if (pAGAppOpenAd != null && (mediaExtraInfo = pAGAppOpenAd.getMediaExtraInfo()) != null && mediaExtraInfo.containsKey("request_id")) {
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
            PAGAppOpenAd pAGAppOpenAd = this.lc;
            if (pAGAppOpenAd != null && (mediaExtraInfo = pAGAppOpenAd.getMediaExtraInfo()) != null && mediaExtraInfo.containsKey("is_cache")) {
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
        int i = serverParameters.getInt("max_timeout");
        String bidResponse = this.EW.getBidResponse();
        PAGAppOpenRequest pAGAppOpenRequest = new PAGAppOpenRequest();
        pAGAppOpenRequest.setAdString(bidResponse);
        pAGAppOpenRequest.setTimeout(i);
        PangleMediationAdapter.addExtra(pAGAppOpenRequest, serverParameters);
        ew.createOpenAdLoader().loadAd(string, pAGAppOpenRequest, new PAGAppOpenAdLoadListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleAppOpenAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: EW */
            public void onAdLoaded(PAGAppOpenAd pAGAppOpenAd) {
                PangleAppOpenAd.this.lc = pAGAppOpenAd;
                PangleAppOpenAd pangleAppOpenAd = PangleAppOpenAd.this;
                PangleAdapterUtil.setCpmAfterAdLoaded(pAGAppOpenAd, pangleAppOpenAd, pangleAppOpenAd.EW);
                PangleAppOpenAd.this.NP.onSuccess(PangleAppOpenAd.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
            public void onError(int i2, String str) {
                PangleAppOpenAd.this.NP.onFailure(new PAGMErrorModel(i2, str));
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd
    public void showAd(Activity activity) {
        this.lc.setAdInteractionListener(new PAGAppOpenAdInteractionListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleAppOpenAd.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                PAGMAppOpenAdCallback pAGMAppOpenAdCallback = PangleAppOpenAd.this.pagmAppOpenAdCallback;
                if (pAGMAppOpenAdCallback != null) {
                    pAGMAppOpenAdCallback.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                PAGMAppOpenAdCallback pAGMAppOpenAdCallback = PangleAppOpenAd.this.pagmAppOpenAdCallback;
                if (pAGMAppOpenAdCallback != null) {
                    pAGMAppOpenAdCallback.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGMAppOpenAdCallback pAGMAppOpenAdCallback = PangleAppOpenAd.this.pagmAppOpenAdCallback;
                if (pAGMAppOpenAdCallback != null) {
                    pAGMAppOpenAdCallback.onAdShowed();
                    PangleAppOpenAd.this.pagmAppOpenAdCallback.onAdReturnRevenue(null);
                }
            }
        });
        this.lc.show(activity);
    }
}
