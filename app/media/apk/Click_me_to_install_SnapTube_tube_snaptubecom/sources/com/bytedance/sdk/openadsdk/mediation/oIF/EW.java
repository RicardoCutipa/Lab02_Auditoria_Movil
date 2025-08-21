package com.bytedance.sdk.openadsdk.mediation.oIF;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA;
import com.bytedance.sdk.openadsdk.mediation.oIF.EW.Zd;
import com.bytedance.sdk.openadsdk.mediation.oIF.EW.bTk;
import com.bytedance.sdk.openadsdk.mediation.oIF.EW.lc;
import com.bytedance.sdk.openadsdk.mediation.oIF.EW.oIF;
/* loaded from: classes.dex */
public class EW implements IADTypeLoaderFactory {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean NP(PAGRequest pAGRequest, PAGLoadListener pAGLoadListener) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().XDO()) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(41007, "Pangle Mediation can't serve ad requests from current region");
            }
            return true;
        } else if (!com.bytedance.sdk.openadsdk.mediation.seu.NP.EW) {
            if (pAGLoadListener != null) {
                pAGLoadListener.onError(10000, "Please exec TTAdSdk.init before load ad");
            }
            return true;
        } else {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                String str2;
                if (EW.NP(pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
                    String[] split = str.split("&");
                    if (split.length == 2) {
                        str = split[0];
                        str2 = split[1];
                        new lc(pAGBannerRequest, pAGBannerAdLoadListener).EW(str, str2);
                    }
                }
                str2 = "";
                new lc(pAGBannerRequest, pAGBannerAdLoadListener).EW(str, str2);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, final PAGInterstitialRequest pAGInterstitialRequest, final PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                String str2;
                if (EW.NP(pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
                    String[] split = str.split("&");
                    if (split.length == 2) {
                        str = split[0];
                        str2 = split[1];
                        final String str3 = str;
                        final String str4 = str2;
                        com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(new seu() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.5.1
                            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.seu
                            public void EW() {
                                oA EW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(str3);
                                if (EW != null && EW.uZU() == 1) {
                                    new com.bytedance.sdk.openadsdk.mediation.oIF.EW.oA(pAGInterstitialRequest, pAGInterstitialAdLoadListener).EW(str3, str4);
                                } else {
                                    new Zd(pAGInterstitialRequest, pAGInterstitialAdLoadListener).EW(str3, str4);
                                }
                            }
                        });
                    }
                }
                str2 = "";
                final String str32 = str;
                final String str42 = str2;
                com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(new seu() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.5.1
                    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.seu
                    public void EW() {
                        oA EW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(str32);
                        if (EW != null && EW.uZU() == 1) {
                            new com.bytedance.sdk.openadsdk.mediation.oIF.EW.oA(pAGInterstitialRequest, pAGInterstitialAdLoadListener).EW(str32, str42);
                        } else {
                            new Zd(pAGInterstitialRequest, pAGInterstitialAdLoadListener).EW(str32, str42);
                        }
                    }
                });
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                String str2;
                if (EW.NP(pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
                    String[] split = str.split("&");
                    if (split.length == 2) {
                        str = split[0];
                        str2 = split[1];
                        new bTk(pAGNativeRequest, pAGNativeAdLoadListener).EW(str, str2, 1);
                    }
                }
                str2 = "";
                new bTk(pAGNativeRequest, pAGNativeAdLoadListener).EW(str, str2, 1);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.1
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                String str2;
                if (EW.NP(pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
                    String[] split = str.split("&");
                    if (split.length == 2) {
                        str = split[0];
                        str2 = split[1];
                        new com.bytedance.sdk.openadsdk.mediation.oIF.EW.NP(pAGAppOpenRequest, pAGAppOpenAdLoadListener).EW(str, str2);
                    }
                }
                str2 = "";
                new com.bytedance.sdk.openadsdk.mediation.oIF.EW.NP(pAGAppOpenRequest, pAGAppOpenAdLoadListener).EW(str, str2);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                String str2;
                if (EW.NP(pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                if (!TextUtils.isEmpty(str) && str.contains("pagm_test_slot_")) {
                    String[] split = str.split("&");
                    if (split.length == 2) {
                        str = split[0];
                        str2 = split[1];
                        new oIF(pAGRewardedRequest, pAGRewardedAdLoadListener).EW(str, str2);
                    }
                }
                str2 = "";
                new oIF(pAGRewardedRequest, pAGRewardedAdLoadListener).EW(str, str2);
            }
        };
    }
}
