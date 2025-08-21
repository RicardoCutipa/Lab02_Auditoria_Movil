package com.bytedance.sdk.openadsdk.mediation.adapter.mintegral;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdLoadCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.banner.PAGMBannerUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMNativeAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.interstitial.PAGMInterstitialAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad.MintegralBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad.MintegralInterstitialAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad.MintegralInterstitialRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad.MintegralNativeAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad.MintegralNativeBannerAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.ad.MintegralRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAd;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMLog;
import com.bytedance.sdk.openadsdk.mediation.adapter.util.PAGMUtils;
import com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleAdapterUtils;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.same.net.Aa;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.newinterstitial.out.MBNewInterstitialHandler;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBRewardVideoHandler;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class MintegralMediationAdapter extends PAGMAdapter {
    private String appId;
    private String appKey;
    private static final AtomicBoolean initialized = new AtomicBoolean();
    public static final Map<String, MBRewardVideoHandler> S_REWARD_VIDEO_HANDLER_HASH_MAP = new HashMap();
    public static final Map<String, MBNewInterstitialHandler> S_INTERSTITIAL_VIDEO_HANDLER_HASH_MAP = new HashMap();

    private void privacySettingAfterInit(@NonNull Context context, @NonNull MBridgeSDK mBridgeSDK, int i) {
        if (i != -1) {
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            mBridgeSDK.setCoppaStatus(context, z);
        }
    }

    private void privacySettingBeforeInit(@NonNull Context context, @NonNull MBridgeSDK mBridgeSDK, int i, int i2) {
        int i3;
        boolean z = false;
        if (i2 != -1) {
            if (i2 == 1) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            mBridgeSDK.setConsentStatus(context, i3);
        }
        if (i != -1) {
            if (i == 1) {
                z = true;
            }
            mBridgeSDK.setDoNotTrackStatus(context, z);
        }
    }

    private String toMTGAdType(int i) {
        if (i != 1) {
            if (i != 5) {
                if (i != 7) {
                    if (i != 8) {
                        return "-1";
                    }
                    return BidConstants.BID_FILTER_VALUE_AD_TYPE_INTERSTITIAL_VIDEO;
                }
                return BidConstants.BID_FILTER_VALUE_AD_TYPE_REWARD_VIDEO;
            }
            return BidConstants.BID_FILTER_VALUE_AD_TYPE_NATIVE;
        }
        return BidConstants.BID_FILTER_VALUE_AD_TYPE_BANNER;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getAdapterVersion() {
        return BuildConfig.ADAPTER_VERSION;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void getBiddingToken(PAGMRtbConfiguration pAGMRtbConfiguration, PAGMRtbCallback pAGMRtbCallback) {
        Bundle serverParameters = pAGMRtbConfiguration.getServerParameters();
        String string = serverParameters.getString("adn_slot_id");
        String string2 = serverParameters.getString(MintegralAdapterUtils.KEY_PLACEMENT_ID);
        int i = serverParameters.getInt("ad_type", -1);
        HashMap hashMap = new HashMap();
        hashMap.put(BidConstants.BID_FILTER_KEY_AD_TYPE, toMTGAdType(i));
        hashMap.put(BidConstants.BID_FILTER_KEY_UNIT_ID, string);
        hashMap.put(BidConstants.BID_FILTER_KEY_PLACEMENT_ID, string2);
        String buyerUid = BidManager.getBuyerUid(pAGMRtbConfiguration.getContext(), hashMap);
        if (TextUtils.isEmpty(buyerUid)) {
            pAGMRtbCallback.onFailure(MintegralAdapterUtils.getAdapterError(107));
        } else {
            pAGMRtbCallback.onSuccess(buyerUid);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public String getSDKVersionInfo() {
        return MBConfiguration.SDK_VERSION;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void initialize(@NonNull PAGMInitConfiguration pAGMInitConfiguration, @NonNull final PAGMInitializationCompleteCallback pAGMInitializationCompleteCallback) {
        if (initialized.compareAndSet(false, true)) {
            try {
                Aa aa = new Aa();
                Method declaredMethod = Aa.class.getDeclaredMethod("b", String.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(aa, "Y+H6DFttYrPQYcIBf2KwJQKQYrN=");
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e2) {
                e2.printStackTrace();
            } catch (InvocationTargetException e3) {
                e3.printStackTrace();
            }
            Bundle serverParameters = pAGMInitConfiguration.getServerParameters();
            Context context = pAGMInitConfiguration.getContext();
            this.appKey = serverParameters.getString("app_key");
            this.appId = serverParameters.getString("app_id");
            if (TextUtils.isEmpty(this.appKey)) {
                pAGMInitializationCompleteCallback.onInitializationFailed(MintegralAdapterUtils.getAdapterError(101));
            } else if (TextUtils.isEmpty(this.appId)) {
                pAGMInitializationCompleteCallback.onInitializationFailed(MintegralAdapterUtils.getAdapterError(102));
            } else {
                try {
                    MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
                    privacySettingBeforeInit(context, mBridgeSDK, pAGMInitConfiguration.getDoNotSell(), pAGMInitConfiguration.getGdprConsent());
                    mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(this.appId, this.appKey), context, new SDKInitStatusListener() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter.1
                        @Override // com.mbridge.msdk.out.SDKInitStatusListener
                        public void onInitFail(String str) {
                            pAGMInitializationCompleteCallback.onInitializationFailed(MintegralAdapterUtils.getAdnError(str));
                            PAGMLog.e(MintegralAdapterUtils.TAG, "Mintegral onInitFail(), reason is: ", str);
                        }

                        @Override // com.mbridge.msdk.out.SDKInitStatusListener
                        public void onInitSuccess() {
                            pAGMInitializationCompleteCallback.onInitializationSucceeded();
                        }
                    });
                    privacySettingAfterInit(context, mBridgeSDK, pAGMInitConfiguration.getChildDirected());
                } catch (Throwable th) {
                    pAGMInitializationCompleteCallback.onInitializationFailed(new PAGMErrorModel(108, "Failed to init ADN, internal error: " + th.getMessage()));
                    PAGMLog.e(MintegralAdapterUtils.TAG, "init mintegral fail", th.getMessage());
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadBannerAd(@NonNull PAGMBannerAdConfiguration pAGMBannerAdConfiguration, @NonNull final PAGMAdLoadCallback<PAGMBannerAd> pAGMAdLoadCallback) {
        if (pAGMBannerAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, 3) == 4) {
            final MintegralNativeBannerAd mintegralNativeBannerAd = new MintegralNativeBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback);
            PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        mintegralNativeBannerAd.loadAd();
                    } catch (Throwable th) {
                        PAGMAdLoadCallback pAGMAdLoadCallback2 = pAGMAdLoadCallback;
                        pAGMAdLoadCallback2.onFailure(new PAGMErrorModel(108, "Failed to load ad from ADN, internal error: " + th.getMessage()));
                        PAGMLog.e(MintegralAdapterUtils.TAG, "loadBannerAd-1", th.getMessage());
                    }
                }
            });
            return;
        }
        try {
            new MintegralBannerAd(pAGMBannerAdConfiguration, pAGMAdLoadCallback).loadAd();
        } catch (Throwable th) {
            pAGMAdLoadCallback.onFailure(new PAGMErrorModel(108, "Failed to load ad from ADN, internal error: " + th.getMessage()));
            PAGMLog.e(MintegralAdapterUtils.TAG, "loadBannerAd-2", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadInterstitialAd(@NonNull PAGMInterstitialAdConfiguration pAGMInterstitialAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMInterstitialAd> pAGMAdLoadCallback) {
        if (pAGMInterstitialAdConfiguration.getServerParameters().getInt(VungleAdapterUtils.KEY_SUB_AD_TYPE, 16) == 17) {
            try {
                new MintegralInterstitialRewardAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
                return;
            } catch (Throwable th) {
                pAGMAdLoadCallback.onFailure(new PAGMErrorModel(108, "Failed to load ad from ADN, internal error: " + th.getMessage()));
                PAGMLog.e(MintegralAdapterUtils.TAG, "loadInterstitialAd", th.getMessage());
                return;
            }
        }
        try {
            new MintegralInterstitialAd(pAGMInterstitialAdConfiguration, pAGMAdLoadCallback).loadAd();
        } catch (Throwable th2) {
            pAGMAdLoadCallback.onFailure(new PAGMErrorModel(108, "Failed to load ad from ADN, internal error: " + th2.getMessage()));
            PAGMLog.e(MintegralAdapterUtils.TAG, "loadInterstitialAd", th2.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadNativeAd(@NonNull PAGMNativeAdConfiguration pAGMNativeAdConfiguration, @NonNull final PAGMAdLoadCallback<PAGMNativeAd> pAGMAdLoadCallback) {
        final MintegralNativeAd mintegralNativeAd = new MintegralNativeAd(pAGMNativeAdConfiguration, pAGMAdLoadCallback);
        PAGMUtils.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    mintegralNativeAd.loadAd();
                } catch (Throwable th) {
                    PAGMAdLoadCallback pAGMAdLoadCallback2 = pAGMAdLoadCallback;
                    pAGMAdLoadCallback2.onFailure(new PAGMErrorModel(108, "Failed to load ad from ADN, internal error: " + th.getMessage()));
                    PAGMLog.e(MintegralAdapterUtils.TAG, "loadNativeAd", th.getMessage());
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    public void loadRewardAd(@NonNull PAGMRewardAdConfiguration pAGMRewardAdConfiguration, @NonNull PAGMAdLoadCallback<PAGMRewardAd> pAGMAdLoadCallback) {
        try {
            new MintegralRewardAd(pAGMRewardAdConfiguration, pAGMAdLoadCallback).loadAd();
        } catch (Throwable th) {
            pAGMAdLoadCallback.onFailure(new PAGMErrorModel(108, "Failed to load ad from ADN, internal error: " + th.getMessage()));
            PAGMLog.e(MintegralAdapterUtils.TAG, "loadRewardAd", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter
    @Nullable
    public PAGMBannerUtils.PAGMBannerCollection supportBannerSizeCollection(@NonNull Context context) {
        return MintegralAdapterUtils.getBannerSizeCollection();
    }
}
