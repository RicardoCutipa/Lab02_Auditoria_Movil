package com.bytedance.sdk.openadsdk.mediation.oIF.EW;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGViewBinder;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.feed.PAGMViewBinder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class bTk extends PAGNativeAd {
    private final PAGNativeRequest EW;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.oA NP;
    private PAGNativeAdLoadListener Zd;
    private int bTk;
    private com.bytedance.sdk.openadsdk.mediation.NP dZO;
    private Context lc;
    private String oA;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW oIF;

    public bTk(PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        Context context;
        this.EW = pAGNativeRequest;
        if (pAGNativeRequest.getContext() == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        } else {
            context = pAGNativeRequest.getContext();
        }
        this.lc = context;
        this.Zd = pAGNativeAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew = this.oIF;
        if (ew != null) {
            return ew.ypP();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new com.bytedance.sdk.openadsdk.mediation.oIF.NP(this.lc, this.oIF);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.dZO == null) {
            this.dZO = new com.bytedance.sdk.openadsdk.mediation.NP(this.NP, "Native", this.oIF);
        }
        return this.dZO;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew = this.oIF;
        if (ew != null && ew.EW()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void unregisterView() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW ew = this.oIF;
        if (ew != null) {
            ew.Wd();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void NP(String str, String str2, int i) {
        this.NP = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.oA(this.lc, str);
        new FrameLayout.LayoutParams(com.bytedance.sdk.openadsdk.mediation.NP.oIF.EW(this.lc.getApplicationContext(), 40.0f), com.bytedance.sdk.openadsdk.mediation.NP.oIF.EW(this.lc.getApplicationContext(), 13.0f), 53);
        HashMap hashMap = new HashMap();
        Map<String, Object> extraInfo = this.EW.getExtraInfo();
        if (extraInfo != null) {
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        this.NP.EW(new oIF.EW().EW((int) com.bytedance.sdk.openadsdk.mediation.NP.oIF.oA(this.lc.getApplicationContext()), 340).EW(i).lc(true).NP(str2).EW("publisher_bundle", this.EW.getNetworkExtrasBundle()).lc(this.EW.getMuteStatus()).EW(hashMap).EW(), new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.bTk.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc
            public void EW(@NonNull List<com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.EW> list) {
                if (!list.isEmpty()) {
                    bTk.this.oIF = list.get(0);
                }
                bTk.this.Zd.onAdLoaded(bTk.this);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                bTk.this.Zd.onError(ew.EW, ew.NP);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull PAGViewBinder pAGViewBinder, @NonNull List<View> list, final PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        this.oIF.EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.bTk.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (bTk.this.dZO == null) {
                    bTk btk = bTk.this;
                    btk.dZO = new com.bytedance.sdk.openadsdk.mediation.NP(btk.NP, "Native");
                }
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdReturnRevenue(bTk.this.dZO.EW(hashMap));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback2 = pAGNativeAdInteractionCallback;
                if (pAGNativeAdInteractionCallback2 != null) {
                    pAGNativeAdInteractionCallback2.onAdShowed();
                }
            }
        });
        this.oIF.EW(this.lc, pAGViewBinder.containerViewGroup, list, list, EW(pAGViewBinder));
    }

    public void EW(String str, String str2, int i) {
        this.oA = str;
        this.bTk = i;
        NP(str, str2, i);
    }

    private static PAGMViewBinder EW(PAGViewBinder pAGViewBinder) {
        if (pAGViewBinder != null) {
            PAGMViewBinder.Builder builder = new PAGMViewBinder.Builder(pAGViewBinder.containerViewGroup);
            builder.titleId(pAGViewBinder.titleTextView).callToActionId(pAGViewBinder.callToActionButtonView).descriptionTextId(pAGViewBinder.descriptionTextView).mediaViewIdId(pAGViewBinder.mediaContentViewGroup).iconImageId(pAGViewBinder.iconImageView).logoLayoutId(pAGViewBinder.logoViewGroup).dislikeViewId(pAGViewBinder.dislikeView).addExtras(pAGViewBinder.extras);
            return builder.build();
        }
        return null;
    }
}
