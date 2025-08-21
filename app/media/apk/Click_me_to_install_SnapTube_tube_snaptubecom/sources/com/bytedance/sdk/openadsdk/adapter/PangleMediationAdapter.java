package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.core.KW;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.appopenad.PAGMAppOpenAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleAdapterUtils;
import java.util.HashMap;
/* loaded from: classes.dex */
public class PangleMediationAdapter extends PAGMAdapter {
    public static PAGRequest addExtra(@NonNull PAGRequest pAGRequest, @NonNull Bundle bundle) {
        HashMap hashMap = new HashMap();
        hashMap.put(PAGMConst.KEY_MEDIATION_LINK_ID, bundle.getString(PAGMConst.KEY_MEDIATION_LINK_ID, ""));
        hashMap.put(PAGMConst.KEY_MEDIATION_REQ_ID, bundle.getString(PAGMConst.KEY_MEDIATION_REQ_ID, ""));
        hashMap.put(PAGMConst.KEY_MEDIATION_PRIME_RIT, bundle.getString(PAGMConst.KEY_MEDIATION_PRIME_RIT, ""));
        hashMap.put(PAGMConst.KEY_MEDIATION_WATERFALL_ID, Long.valueOf(bundle.getLong(PAGMConst.KEY_MEDIATION_WATERFALL_ID, 0L)));
        hashMap.put(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, bundle.getString(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, ""));
        hashMap.put(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS, bundle.getString(PAGMConst.KEY_MEDIATION_BIDDING_PARAMS, ""));
        pAGRequest.setExtraInfo(hashMap);
        return pAGRequest;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getAdapterVersion() {
        return "1.0.0";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void getBiddingToken(PAGMRtbConfiguration pAGMRtbConfiguration, PAGMRtbCallback pAGMRtbCallback) {
        pAGMRtbCallback.onSuccess(KW.EW().oA());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getSDKVersionInfo() {
        if (KW.EW() != null) {
            return KW.EW().Zd();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void initialize(@NonNull PAGMInitConfiguration pAGMInitConfiguration, @NonNull PAGMInitializationCompleteCallback pAGMInitializationCompleteCallback) {
        pAGMInitializationCompleteCallback.onInitializationSucceeded();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadAppOpenAd(@NonNull PAGMAppOpenAdConfiguration pAGMAppOpenAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMAppOpenAd> pAGMAdLoadCallback) {
        if (pAGMAppOpenAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE) == 15) {
            new PangleAppOpenInterstitialAd(pAGMAppOpenAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new PangleAppOpenAd(pAGMAppOpenAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadBannerAd(@NonNull PAGMBannerAdConfiguration pAGMBannerAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        if (pAGMBannerAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, 3) == 4) {
            new PangleNativeBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new PangleBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadInterstitialAd(@NonNull PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        if (pAGMInterstitialAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, 16) == 17) {
            new PangleInterstitialRewardAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new PangleInterstitialAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadNativeAd(@NonNull PAGMNativeAdConfiguration pAGMNativeAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) {
        new PangleNativeAd(pAGMNativeAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadRewardAd(@NonNull PAGMRewardAdConfiguration pAGMRewardAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        new PangleRewardAd(pAGMRewardAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    @Nullable
    public PAGMBannerUtils.PAGMBannerCollection supportBannerSizeCollection(@NonNull Context context) {
        return PangleBannerAd.getBannerSizeCollection();
    }
}
