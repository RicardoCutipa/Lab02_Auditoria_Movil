package com.bytedance.sdk.openadsdk.adapter;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import com.bytedance.sdk.openadsdk.oA.EW;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class PangleNativeAd extends PAGMNativeAd {
    private final PAGMNativeAdConfiguration EW;
    private final PAGMAdLoadCallback<PAGMNativeAd> NP;
    private PAGNativeAd lc;

    public PangleNativeAd(PAGMNativeAdConfiguration pAGMNativeAdConfiguration, PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) {
        this.EW = pAGMNativeAdConfiguration;
        this.NP = pAGMAdLoadCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        PAGNativeAd pAGNativeAd = this.lc;
        if (pAGNativeAd != null) {
            return pAGNativeAd.getMediaExtraInfo();
        }
        return super.getMediaExtraInfo();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        Map<String, Object> mediaExtraInfo;
        try {
            PAGNativeAd pAGNativeAd = this.lc;
            if (pAGNativeAd != null && (mediaExtraInfo = pAGNativeAd.getMediaExtraInfo()) != null && mediaExtraInfo.containsKey("request_id")) {
                return (String) mediaExtraInfo.get("request_id");
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public void loadAd() {
        EW ew = new EW();
        Bundle serverParameters = this.EW.getServerParameters();
        String string = serverParameters.getString("adn_slot_id");
        String bidResponse = this.EW.getBidResponse();
        PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
        pAGNativeRequest.setAdString(bidResponse);
        PangleMediationAdapter.addExtra(pAGNativeRequest, serverParameters);
        ew.createNativeAdLoader().loadAd(string, pAGNativeRequest, new PAGNativeAdLoadListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleNativeAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: EW */
            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                PangleNativeAd.this.EW(pAGNativeAd);
                PangleNativeAd pangleNativeAd = PangleNativeAd.this;
                PangleAdapterUtil.setCpmAfterAdLoaded(pAGNativeAd, pangleNativeAd, pangleNativeAd.EW);
                PangleNativeAd.this.NP.onSuccess(PangleNativeAd.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
            public void onError(int i, String str) {
                PangleNativeAd.this.NP.onFailure(new PAGMErrorModel(i, str));
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd
    public void registerViewForInteraction(@NonNull PAGMViewBinder pAGMViewBinder, @NonNull List<View> list) {
        this.lc.registerViewForInteraction(new PAGViewBinder.Builder(pAGMViewBinder.getContainerViewGroup()).dislikeView(pAGMViewBinder.getDislikeView()).build(), list, new PAGNativeAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleNativeAd.2
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                PAGMNativeAdCallback pAGMNativeAdCallback = PangleNativeAd.this.pagmNativeAdCallback;
                if (pAGMNativeAdCallback != null) {
                    pAGMNativeAdCallback.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                PAGMNativeAdCallback pAGMNativeAdCallback = PangleNativeAd.this.pagmNativeAdCallback;
                if (pAGMNativeAdCallback != null) {
                    pAGMNativeAdCallback.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGMNativeAdCallback pAGMNativeAdCallback = PangleNativeAd.this.pagmNativeAdCallback;
                if (pAGMNativeAdCallback != null) {
                    pAGMNativeAdCallback.onAdShowed();
                    PangleNativeAd.this.pagmNativeAdCallback.onAdReturnRevenue(null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(PAGNativeAd pAGNativeAd) {
        this.lc = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        setTitle(nativeAdData.getTitle());
        setAdDescription(nativeAdData.getDescription());
        setActionText(nativeAdData.getButtonText());
        setIconUrl(nativeAdData.getIcon() != null ? nativeAdData.getIcon().getImageUrl() : "");
        setMediaView(nativeAdData.getMediaView());
        setAdLogoView(nativeAdData.getAdLogoView());
        setMediaTypeIsVideo(nativeAdData.getMediaType() == PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo);
    }
}
