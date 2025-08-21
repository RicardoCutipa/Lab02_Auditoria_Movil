package com.bytedance.sdk.openadsdk.mediation.adapter.vungle;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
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
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleInterstitialRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleNativeBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.ad.VungleRewardAd;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class VungleMediationAdapter extends PAGMAdapter {
    private static final AtomicBoolean initialized = new AtomicBoolean();

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getAdapterVersion() {
        return BuildConfig.ADAPTER_VERSION;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void getBiddingToken(PAGMRtbConfiguration pAGMRtbConfiguration, PAGMRtbCallback pAGMRtbCallback) {
        if (!VungleAds.isInitialized()) {
            pAGMRtbCallback.onFailure(VungleAdapterUtils.getAdapterError(111));
            return;
        }
        String biddingToken = VungleAds.getBiddingToken(pAGMRtbConfiguration.getContext());
        if (TextUtils.isEmpty(biddingToken)) {
            pAGMRtbCallback.onFailure(VungleAdapterUtils.getAdapterError(110));
        } else {
            pAGMRtbCallback.onSuccess(biddingToken);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getSDKVersionInfo() {
        return com.vungle.ads.BuildConfig.VERSION_NAME;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void initialize(@NonNull PAGMInitConfiguration pAGMInitConfiguration, @NonNull final PAGMInitializationCompleteCallback pAGMInitializationCompleteCallback) {
        if (initialized.compareAndSet(false, true)) {
            String string = pAGMInitConfiguration.getServerParameters().getString("app_id");
            Context context = pAGMInitConfiguration.getContext();
            if (TextUtils.isEmpty(string)) {
                pAGMInitializationCompleteCallback.onInitializationFailed(VungleAdapterUtils.getAdapterError(101));
            } else if (context == null) {
                pAGMInitializationCompleteCallback.onInitializationFailed(VungleAdapterUtils.getAdapterError(106));
            } else {
                VungleAdapterUtils.updatePrivacyStatus(context, pAGMInitConfiguration.getDoNotSell(), pAGMInitConfiguration.getChildDirected(), pAGMInitConfiguration.getGdprConsent());
                VungleAds.setIntegrationName(VungleAds.WrapperFramework.vunglehbs, "36");
                VungleAds.init(context, string, new InitializationListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter.1
                    @Override // com.vungle.ads.InitializationListener
                    public void onError(@NonNull VungleError vungleError) {
                        pAGMInitializationCompleteCallback.onInitializationFailed(VungleAdapterUtils.getAdnError(vungleError));
                    }

                    @Override // com.vungle.ads.InitializationListener
                    public void onSuccess() {
                        pAGMInitializationCompleteCallback.onInitializationSucceeded();
                    }
                });
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadBannerAd(@NonNull PAGMBannerAdConfiguration pAGMBannerAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        if (pAGMBannerAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, 3) == 4) {
            new VungleNativeBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new VungleBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadInterstitialAd(@NonNull PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        if (pAGMInterstitialAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, 16) == 17) {
            new VungleInterstitialRewardAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        } else {
            new VungleInterstitialAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadNativeAd(@NonNull PAGMNativeAdConfiguration pAGMNativeAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) {
        new VungleNativeAd(pAGMNativeAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadRewardAd(@NonNull PAGMRewardAdConfiguration pAGMRewardAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        new VungleRewardAd(pAGMRewardAdConfiguration, pAGMAdLoadCallback).loadAd();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    @Nullable
    public PAGMBannerUtils.PAGMBannerCollection supportBannerSizeCollection(@NonNull Context context) {
        return VungleAdapterUtils.getBannerSizeCollection();
    }
}
