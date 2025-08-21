package com.bytedance.sdk.openadsdk.mediation.oIF.EW;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.model.PAGRevenueInfo;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.dZO;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class oIF extends PAGRewardedAd {
    private static final String EW = "oIF";
    private final PAGRewardedRequest NP;
    private Context Zd;
    private String bTk;
    private PAGRewardedAdInteractionCallback dZO;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.EW lc;
    private PAGRewardedAdLoadListener oA;
    private PAGRewardedAdInteractionListener oIF;
    private com.bytedance.sdk.openadsdk.mediation.NP seu;

    public oIF(PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        Context context;
        this.NP = pAGRewardedRequest;
        if (pAGRewardedRequest.getContext() == null) {
            context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
        } else {
            context = pAGRewardedRequest.getContext();
        }
        this.Zd = context;
        this.oA = pAGRewardedAdLoadListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.EW ew = this.lc;
        if (ew != null) {
            return ew.dZO();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public PAGRevenueInfo getPAGRevenueInfo() {
        if (this.seu == null) {
            this.seu = new com.bytedance.sdk.openadsdk.mediation.NP(this.lc, "Rewarded");
        }
        return this.seu;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public boolean isReady() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.EW ew = this.lc;
        if (ew != null && ew.seu()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.dZO = pAGRewardedAdInteractionCallback;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.oIF = pAGRewardedAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity) {
        this.lc.EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.oIF.2
            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdClicked() {
                if (oIF.this.oIF != null) {
                    oIF.this.oIF.onAdClicked();
                }
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onAdClicked();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdDismissed() {
                if (oIF.this.oIF != null) {
                    oIF.this.oIF.onAdDismissed();
                }
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onAdDismissed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdReturnRevenue(HashMap<String, String> hashMap) {
                if (oIF.this.seu == null) {
                    oIF oif = oIF.this;
                    oif.seu = new com.bytedance.sdk.openadsdk.mediation.NP(oif.lc, "Rewarded");
                }
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onAdReturnRevenue(oIF.this.seu.EW(hashMap));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onAdShowFailed(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
            public void onAdShowed() {
                if (oIF.this.oIF != null) {
                    oIF.this.oIF.onAdShowed();
                }
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onAdShowed();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
            public void onUserEarnedReward(@NonNull PAGMRewardItem pAGMRewardItem) {
                if (oIF.this.oIF != null) {
                    oIF.this.oIF.onUserEarnedReward(new PAGRewardItem(pAGMRewardItem.getRewardAmount(), pAGMRewardItem.getRewardName()));
                }
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onUserEarnedReward(new PAGRewardItem(pAGMRewardItem.getRewardAmount(), pAGMRewardItem.getRewardName()));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
            public void onUserEarnedRewardFail(@NonNull PAGMErrorModel pAGMErrorModel) {
                if (oIF.this.oIF != null) {
                    oIF.this.oIF.onUserEarnedRewardFail(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage());
                }
                if (oIF.this.dZO != null) {
                    oIF.this.dZO.onUserEarnedRewardFail(new PAGErrorModel(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                }
            }
        });
        this.lc.EW(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
    }

    private void NP(String str, String str2) {
        this.lc = new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.EW(this.Zd, str);
        HashMap hashMap = new HashMap();
        Map<String, Object> extraInfo = this.NP.getExtraInfo();
        if (extraInfo != null) {
            for (Map.Entry<String, Object> entry : extraInfo.entrySet()) {
                hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        this.lc.EW(new dZO.EW().EW(true).EW(0.0f).EW(hashMap).NP(false).lc(true).EW("publisher_bundle", this.NP.getNetworkExtrasBundle()).lc(str2).lc(this.NP.getMuteStatus()).EW(), new com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc() { // from class: com.bytedance.sdk.openadsdk.mediation.oIF.EW.oIF.1
            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc
            public void EW(@NonNull com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
                oIF.this.oA.onError(ew.EW, ew.NP);
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc
            public void EW() {
                oIF.this.oA.onAdLoaded(oIF.this);
            }
        });
    }

    public void EW(String str, String str2) {
        this.bTk = str;
        NP(str, str2);
    }
}
