package com.bytedance.sdk.openadsdk.adapter;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.k;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerSize;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.oA.EW;
import java.util.ArrayList;
import java.util.Map;
/* loaded from: classes.dex */
public class PangleBannerAd extends PAGMBannerAd implements PAGBannerAdInteractionListener {
    private final PAGMBannerAdConfiguration EW;
    private final PAGMAdLoadCallback<PAGMBannerAd> NP;
    private PAGBannerAd Zd;
    private FrameLayout lc;

    public PangleBannerAd(PAGMBannerAdConfiguration pAGMBannerAdConfiguration, PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        this.EW = pAGMBannerAdConfiguration;
        this.NP = pAGMAdLoadCallback;
    }

    public static PAGMBannerUtils.PAGMBannerCollection getBannerSizeCollection() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PAGMBannerSize(320, 50));
        arrayList.add(new PAGMBannerSize(300, (int) k.e.DEFAULT_SWIPE_ANIMATION_DURATION));
        arrayList.add(new PAGMBannerSize(728, 90));
        return new PAGMBannerUtils.PAGMBannerCollection(arrayList, true);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public View getBannerView() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public Map<String, Object> getMediaExtraInfo() {
        PAGBannerAd pAGBannerAd = this.Zd;
        if (pAGBannerAd != null) {
            return pAGBannerAd.getMediaExtraInfo();
        }
        return super.getMediaExtraInfo();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd
    public String getReqId() {
        Map<String, Object> mediaExtraInfo;
        try {
            PAGBannerAd pAGBannerAd = this.Zd;
            if (pAGBannerAd != null && (mediaExtraInfo = pAGBannerAd.getMediaExtraInfo()) != null && mediaExtraInfo.containsKey("request_id")) {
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
        this.lc = new FrameLayout(this.EW.getContext());
        PAGMBannerSize mappingSize = PAGMBannerUtils.mappingSize(serverParameters, this.EW.getPagBannerSize(), getBannerSizeCollection());
        if (mappingSize == null) {
            this.NP.onFailure(new PAGMErrorModel(101, "Invalid banner size."));
            return;
        }
        PAGBannerRequest pAGBannerRequest = new PAGBannerRequest(new PAGBannerSize(mappingSize.getWidth(), mappingSize.getHeight()));
        pAGBannerRequest.setAdString(bidResponse);
        PangleMediationAdapter.addExtra(pAGBannerRequest, serverParameters);
        ew.createBannerAdLoader().loadAd(string, pAGBannerRequest, new PAGBannerAdLoadListener() { // from class: com.bytedance.sdk.openadsdk.adapter.PangleBannerAd.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* renamed from: EW */
            public void onAdLoaded(PAGBannerAd pAGBannerAd) {
                PangleBannerAd.this.Zd = pAGBannerAd;
                pAGBannerAd.setAdInteractionListener(PangleBannerAd.this);
                PangleBannerAd.this.lc.addView(pAGBannerAd.getBannerView());
                PangleBannerAd pangleBannerAd = PangleBannerAd.this;
                PangleAdapterUtil.setCpmAfterAdLoaded(pAGBannerAd, pangleBannerAd, pangleBannerAd.EW);
                PangleBannerAd.this.NP.onSuccess(PangleBannerAd.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.bTk
            public void onError(int i, String str) {
                PangleBannerAd.this.NP.onFailure(new PAGMErrorModel(i, str));
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdClicked() {
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdDismissed() {
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdListener
    public void onAdShowed() {
        PAGMBannerAdCallback pAGMBannerAdCallback = this.pagmBannerAdCallback;
        if (pAGMBannerAdCallback != null) {
            pAGMBannerAdCallback.onAdShowed();
            this.pagmBannerAdCallback.onAdReturnRevenue(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd
    public void onDestroy() {
        PAGBannerAd pAGBannerAd = this.Zd;
        if (pAGBannerAd != null) {
            pAGBannerAd.destroy();
        }
    }
}
