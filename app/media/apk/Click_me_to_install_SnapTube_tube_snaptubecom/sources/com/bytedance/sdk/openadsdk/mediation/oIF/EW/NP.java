package com.bytedance.sdk.openadsdk.mediation.oIF.EW;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class NP extends PAGAppOpenAd {
    private static final String EW = "NP";
    private final PAGAppOpenRequest NP;
    private final Context Zd;
    private final PAGAppOpenAdLoadListener bTk;
    private PAGAppOpenAdInteractionCallback dZO;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.EW lc;
    private int oA;
    private PAGAppOpenAdInteractionListener oIF;
    private com.bytedance.sdk.openadsdk.mediation.NP seu;

    public NP(@NonNull PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
        Context context;
        this.oA = 3500;
        this.NP = pAGAppOpenRequest;
        if (pAGAppOpenRequest.getContext() == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        } else {
            context = pAGAppOpenRequest.getContext();
        }
        this.Zd = context;
        this.oA = pAGAppOpenRequest.getTimeout();
        this.bTk = pAGAppOpenAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.EW ew = this.lc;
        if (ew != null) {
            return ew.dZO();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.seu == null) {
            this.seu = new com.bytedance.sdk.openadsdk.mediation.NP(this.lc, "AppOpenAd");
        }
        return this.seu;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.EW ew = this.lc;
        if (ew != null && ew.seu()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionCallback(PAGAppOpenAdInteractionCallback pAGAppOpenAdInteractionCallback) {
        this.dZO = pAGAppOpenAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void setAdInteractionListener(PAGAppOpenAdInteractionListener pAGAppOpenAdInteractionListener) {
        this.oIF = pAGAppOpenAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAd
    public void show(@Nullable Activity activity) {
        this.lc.EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.NP.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (NP.this.oIF != null) {
                    NP.this.oIF.onAdClicked();
                }
                if (NP.this.dZO != null) {
                    NP.this.dZO.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (NP.this.oIF != null) {
                    NP.this.oIF.onAdDismissed();
                }
                if (NP.this.dZO != null) {
                    NP.this.dZO.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (NP.this.seu == null) {
                    NP np = NP.this;
                    np.seu = new com.bytedance.sdk.openadsdk.mediation.NP(np.lc, "Banner");
                }
                if (NP.this.dZO != null) {
                    NP.this.dZO.onAdReturnRevenue(NP.this.seu.EW(hashMap));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (NP.this.dZO != null) {
                    NP.this.dZO.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (NP.this.oIF != null) {
                    NP.this.oIF.onAdShowed();
                }
                if (NP.this.dZO != null) {
                    NP.this.dZO.onAdShowed();
                }
            }
        });
        this.lc.EW(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    public void EW(String str, String str2) {
        this.lc = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.EW(this.Zd, str);
        HashMap hashMap = new HashMap();
        Map<String, Object> extraInfo = this.NP.getExtraInfo();
        if (extraInfo != null) {
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        this.lc.EW(new seu.EW().EW(com.bytedance.sdk.openadsdk.mediation.NP.oIF.NP(this.Zd), com.bytedance.sdk.openadsdk.mediation.NP.oIF.lc(this.Zd)).lc(this.oA).Zd(true).EW(true).EW("publisher_bundle", this.NP.getNetworkExtrasBundle()).NP(str2).Zd(this.NP.getMuteStatus()).EW(hashMap).EW(), null, new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.NP.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                NP.this.bTk.onError(ew.EW, ew.NP);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc
            public void EW() {
                NP.this.bTk.onAdLoaded(NP.this);
            }
        });
    }
}
