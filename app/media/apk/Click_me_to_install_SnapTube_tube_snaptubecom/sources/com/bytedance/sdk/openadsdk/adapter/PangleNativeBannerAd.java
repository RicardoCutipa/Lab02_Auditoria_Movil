package com.bytedance.sdk.openadsdk.adapter;

import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdBannerView;
import com.bytedance.sdk.openadsdk.oA.EW;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public class PangleNativeBannerAd extends PAGMBannerAd {
    private final PAGMBannerAdConfiguration EW;
    private final PAGMAdLoadCallback<PAGMBannerAd> NP;
    private PAGMNativeAdBannerView.PAGMNativeAdInfo Zd;
    private PAGNativeAd lc;
    private PAGMBannerSize oA;

    public PangleNativeBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.EW = pAGMBannerAdConfiguration;
        this.NP = pAGMAdLoadCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        this.Zd.isCloseViewVisible(true);
        PAGMNativeAdBannerView pAGMNativeAdBannerView = new PAGMNativeAdBannerView(this.Zd, this.EW.getContext());
        ArrayList arrayList = new ArrayList();
        arrayList.add(pAGMNativeAdBannerView.getTitleTextView());
        arrayList.add(pAGMNativeAdBannerView.getDescriptionTextView());
        arrayList.add(pAGMNativeAdBannerView.getCallToActionButtonView());
        arrayList.add(pAGMNativeAdBannerView.getIconImageView());
        arrayList.add(pAGMNativeAdBannerView.getMediaContentViewGroup());
        this.lc.registerViewForInteraction(new PAGViewBinder.Builder(pAGMNativeAdBannerView).dislikeView(pAGMNativeAdBannerView.getDislikeView()).build(), arrayList, new PAGNativeAdInteractionCallback() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleNativeBannerAd.2
            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdClicked() {
                PAGMBannerAdCallback pAGMBannerAdCallback = PangleNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdDismissed() {
                PAGMBannerAdCallback pAGMBannerAdCallback = PangleNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback, com.bytedance.sdk.openadsdk.api.PAGAdListener
            public void onAdShowed() {
                PAGMBannerAdCallback pAGMBannerAdCallback = PangleNativeBannerAd.this.pagmBannerAdCallback;
                if (pAGMBannerAdCallback != null) {
                    pAGMBannerAdCallback.onAdShowed();
                    PangleNativeBannerAd.this.pagmBannerAdCallback.onAdReturnRevenue(null);
                }
            }
        });
        return pAGMNativeAdBannerView;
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
        PAGMBannerSize mappingSize = PAGMBannerUtils.mappingSize(serverParameters, this.EW.getPagBannerSize(), PangleBannerAd.getBannerSizeCollection());
        this.oA = mappingSize;
        if (mappingSize == null) {
            this.NP.onFailure(new PAGMErrorModel(101, "Invalid banner size."));
            return;
        }
        PAGNativeRequest pAGNativeRequest = new PAGNativeRequest();
        pAGNativeRequest.setAdString(bidResponse);
        PangleMediationAdapter.addExtra(pAGNativeRequest, serverParameters);
        ew.createNativeAdLoader().loadAd(string, pAGNativeRequest, new PAGNativeAdLoadListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleNativeBannerAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: EW */
            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                PangleNativeBannerAd.this.EW(pAGNativeAd);
                PangleNativeBannerAd pangleNativeBannerAd = PangleNativeBannerAd.this;
                PangleAdapterUtil.setCpmAfterAdLoaded(pAGNativeAd, pangleNativeBannerAd, pangleNativeBannerAd.EW);
                PangleNativeBannerAd.this.NP.onSuccess(PangleNativeBannerAd.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
            public void onError(int i, String str) {
                PangleNativeBannerAd.this.NP.onFailure(new PAGMErrorModel(i, str));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(PAGNativeAd pAGNativeAd) {
        this.lc = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        this.Zd = new PAGMNativeAdBannerView.PAGMNativeAdInfo().setBannerAdSize(this.oA).setTitle(nativeAdData.getTitle()).setAdDescription(nativeAdData.getDescription()).setActionText(nativeAdData.getButtonText()).setIconUrl(nativeAdData.getIcon() != null ? nativeAdData.getIcon().getImageUrl() : "").setMediaView(nativeAdData.getMediaView()).setAdLogoView(nativeAdData.getAdLogoView()).setAdChoicesView(nativeAdData.getAdChoicesView());
    }
}
