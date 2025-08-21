package com.bytedance.sdk.openadsdk.mediation.oIF.EW;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class lc extends PAGBannerAd {
    private static final String EW = NP.class.getSimpleName();
    private com.bytedance.sdk.openadsdk.mediation.NP AJB;
    private final PAGBannerSize NP;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW Zd;
    private PAGBannerAdLoadListener bTk;
    private PAGBannerAdInteractionListener dZO;
    private final PAGBannerRequest lc;
    private Context oA;
    private String oIF;
    private PAGBannerAdInteractionCallback seu;

    public lc(@NonNull PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        Context context;
        this.lc = pAGBannerRequest;
        if (pAGBannerRequest.getContext() == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        } else {
            context = pAGBannerRequest.getContext();
        }
        this.oA = context;
        this.NP = pAGBannerRequest.getAdSize();
        this.bTk = pAGBannerAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW ew = this.Zd;
        if (ew != null) {
            ew.seu();
        }
        this.oA = null;
        this.Zd = null;
        this.bTk = null;
        this.dZO = null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW ew = this.Zd;
        if (ew == null) {
            return new View(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
        }
        ew.EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.lc.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (lc.this.dZO != null) {
                    lc.this.dZO.onAdClicked();
                }
                if (lc.this.seu != null) {
                    lc.this.seu.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (lc.this.dZO != null) {
                    lc.this.dZO.onAdDismissed();
                }
                if (lc.this.seu != null) {
                    lc.this.seu.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (lc.this.AJB == null) {
                    lc lcVar = lc.this;
                    lcVar.AJB = new com.bytedance.sdk.openadsdk.mediation.NP(lcVar.Zd, "Banner");
                }
                if (lc.this.seu != null) {
                    lc.this.seu.onAdReturnRevenue(lc.this.AJB.EW(hashMap));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (lc.this.seu != null) {
                    lc.this.seu.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (lc.this.dZO != null) {
                    lc.this.dZO.onAdShowed();
                }
                if (lc.this.seu != null) {
                    lc.this.seu.onAdShowed();
                }
            }
        });
        View YB = this.Zd.YB();
        if (YB != null) {
            return YB;
        }
        return new View(this.oA);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW ew = this.Zd;
        if (ew != null) {
            return ew.dZO();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.AJB == null) {
            this.AJB = new com.bytedance.sdk.openadsdk.mediation.NP(this.Zd, "Banner");
        }
        return this.AJB;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW ew = this.Zd;
        if (ew != null && ew.AJB()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        this.seu = pAGBannerAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        this.dZO = pAGBannerAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void NP(String str, String str2) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW ew = this.Zd;
        if (ew != null) {
            ew.seu();
        }
        this.Zd = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.EW(this.oA, str);
        HashMap hashMap = new HashMap();
        Map<String, Object> extraInfo = this.lc.getExtraInfo();
        if (extraInfo != null) {
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        this.Zd.EW(new EW.C0175EW().EW(6).EW(this.NP.getWidth(), this.NP.getHeight()).EW(true).Zd(true).NP(true).NP(str2).EW("publisher_bundle", this.lc.getNetworkExtrasBundle()).NP(this.lc.getMuteStatus()).EW(hashMap).EW(), new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.lc.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew2) {
                lc.this.bTk.onError(ew2.EW, ew2.NP);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc
            public void EW() {
                lc.this.bTk.onAdLoaded(lc.this);
            }
        });
    }

    public void EW(String str, String str2) {
        this.oIF = str;
        NP(str, str2);
    }
}
