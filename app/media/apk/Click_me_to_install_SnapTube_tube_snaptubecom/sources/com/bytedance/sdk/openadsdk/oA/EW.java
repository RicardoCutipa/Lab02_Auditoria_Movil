package com.bytedance.sdk.openadsdk.oA;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.fH;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EW.NP.oA;
import com.bytedance.sdk.openadsdk.EW.oA.NP;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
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
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.seu.oIF;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.lang.reflect.Method;
/* loaded from: classes.dex */
public class EW implements IADTypeLoaderFactory {
    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.oA.EW.2
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.EW.EW.EW(str, pAGBannerRequest, pAGBannerAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                com.bytedance.sdk.openadsdk.EW.EW.EW(codeId, pAGBannerRequest);
                if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                    codeId.withBid(pAGBannerRequest.getAdString());
                }
                PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                if (adSize != null) {
                    codeId.setExpressViewAcceptedSize(adSize.getWidth(), adSize.getHeight());
                }
                final AdSlot build = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                final com.bytedance.sdk.openadsdk.EW.EW.EW ew = new com.bytedance.sdk.openadsdk.EW.EW.EW(pAGBannerAdLoadListener);
                com.bytedance.sdk.openadsdk.EW.EW.EW(new dZO("loadBannerExpressAd") { // from class: com.bytedance.sdk.openadsdk.oA.EW.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!PS.Zd().Mw() && WDI.du()) {
                            ew.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.EW.EW.EW(ew)) {
                        } else {
                            AdSlot adSlot = build;
                            if (adSlot == null) {
                                ew.onError(-4, "adslot is null");
                                return;
                            }
                            adSlot.setNativeAdType(1);
                            build.setDurationSlotType(1);
                            oIF.EW(PS.EW()).EW(build, 1, ew, 5000);
                        }
                    }
                }, ew, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.oA.EW.5
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.EW.EW.EW(str, pAGInterstitialRequest, pAGInterstitialAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                com.bytedance.sdk.openadsdk.EW.EW.EW(codeId, pAGInterstitialRequest);
                if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                    codeId.withBid(pAGInterstitialRequest.getAdString());
                }
                final AdSlot build = codeId.build();
                final com.bytedance.sdk.openadsdk.EW.lc.EW ew = new com.bytedance.sdk.openadsdk.EW.lc.EW(pAGInterstitialAdLoadListener);
                com.bytedance.sdk.openadsdk.EW.EW.EW(new dZO("loadInterstitialAd") { // from class: com.bytedance.sdk.openadsdk.oA.EW.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!PS.Zd().Mw() && WDI.du()) {
                            ew.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.EW.EW.EW(ew)) {
                        } else {
                            if (build == null) {
                                ew.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                Method EW = fH.EW("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadFull", Context.class, AdSlot.class, PAGInterstitialAdLoadListener.class);
                                if (EW != null) {
                                    EW.invoke(null, PS.EW(), build, ew);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, ew, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.oA.EW.3
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                String str2;
                if (com.bytedance.sdk.openadsdk.EW.EW.EW(str, pAGNativeRequest, pAGNativeAdLoadListener)) {
                    return;
                }
                final oA oAVar = new oA(pAGNativeAdLoadListener);
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (pAGNativeRequest != null) {
                    str2 = pAGNativeRequest.getAdString();
                } else {
                    str2 = null;
                }
                AdSlot.Builder withBid = codeId.withBid(str2);
                com.bytedance.sdk.openadsdk.EW.EW.EW(withBid, pAGNativeRequest);
                final AdSlot build = withBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                com.bytedance.sdk.openadsdk.EW.EW.EW(new dZO("loadFeedAd") { // from class: com.bytedance.sdk.openadsdk.oA.EW.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!PS.Zd().Mw() && WDI.du()) {
                            oAVar.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.EW.EW.EW(oAVar)) {
                        } else {
                            if (build == null) {
                                oAVar.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                Method EW = fH.EW("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadFeed", Context.class, AdSlot.class, PAGNativeAdLoadListener.class);
                                if (EW != null) {
                                    EW.invoke(null, PS.EW(), build, oAVar);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, oAVar, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.oA.EW.1
            private int NP;

            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.EW.EW.EW(str, pAGAppOpenRequest, pAGAppOpenAdLoadListener)) {
                    return;
                }
                AdSlot.Builder builder = new AdSlot.Builder();
                com.bytedance.sdk.openadsdk.EW.EW.EW(builder, pAGAppOpenRequest);
                if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                    builder.withBid(pAGAppOpenRequest.getAdString());
                }
                final AdSlot build = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                this.NP = pAGAppOpenRequest.getTimeout();
                final com.bytedance.sdk.openadsdk.EW.Zd.EW ew = new com.bytedance.sdk.openadsdk.EW.Zd.EW(pAGAppOpenAdLoadListener);
                com.bytedance.sdk.openadsdk.EW.EW.EW(new dZO("loadSplashAd") { // from class: com.bytedance.sdk.openadsdk.oA.EW.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (!PS.Zd().Mw() && WDI.du()) {
                                ew.onError(-18, "Blind mode does not allow requesting ads");
                            } else if (com.bytedance.sdk.openadsdk.EW.EW.EW(ew)) {
                            } else {
                                if (build == null) {
                                    ew.onError(-4, "adslot is null");
                                    return;
                                }
                                Method EW = fH.EW("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, PAGAppOpenAdLoadListener.class, Integer.TYPE);
                                if (EW != null) {
                                    EW.invoke(null, PS.EW(), build, ew, Integer.valueOf(AnonymousClass1.this.NP));
                                }
                            }
                        } catch (Throwable th) {
                            ypP.EW("ADNFactory", "open component maybe not exist, please check", th);
                        }
                    }
                }, ew, build);
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory
    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() { // from class: com.bytedance.sdk.openadsdk.oA.EW.4
            @Override // com.bytedance.sdk.openadsdk.api.factory.IADLoader
            /* renamed from: EW */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (com.bytedance.sdk.openadsdk.EW.EW.EW(str, pAGRewardedRequest, pAGRewardedAdLoadListener)) {
                    return;
                }
                AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                    codeId.withBid(pAGRewardedRequest.getAdString());
                }
                com.bytedance.sdk.openadsdk.EW.EW.EW(codeId, pAGRewardedRequest);
                final AdSlot build = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                final NP np = new NP(pAGRewardedAdLoadListener);
                com.bytedance.sdk.openadsdk.EW.EW.EW(new dZO("loadRewardVideoAd") { // from class: com.bytedance.sdk.openadsdk.oA.EW.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!PS.Zd().Mw() && WDI.du()) {
                            np.onError(-18, "Blind mode does not allow requesting ads");
                        } else if (com.bytedance.sdk.openadsdk.EW.EW.EW(np)) {
                        } else {
                            if (build == null) {
                                np.onError(-4, "adslot is null");
                                return;
                            }
                            try {
                                Method EW = fH.EW("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadReward", Context.class, AdSlot.class, PAGRewardedAdLoadListener.class);
                                if (EW != null) {
                                    EW.invoke(null, PS.EW(), build, np);
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }, np, build);
            }
        };
    }
}
