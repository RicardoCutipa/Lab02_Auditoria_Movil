package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.Wd;
import com.bytedance.sdk.openadsdk.mediation.YB.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardItem;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class seu extends com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd implements com.bytedance.sdk.openadsdk.mediation.EW.NP.lc {
    private final lc Gx;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc XN;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP XS;
    private AtomicBoolean chG;
    private final lc yh;

    public seu(Context context, String str) {
        super(context, str);
        this.yh = new lc(this.bTk);
        this.Gx = new lc(this.bTk);
        this.chG = new AtomicBoolean(false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void Zd() {
        super.Zd();
        this.yh.NP();
        this.Gx.NP();
        this.XN = null;
        this.XS = null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void oA() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc lcVar = this.XN;
        if (lcVar != null) {
            lcVar.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdClicked() {
        String str;
        String str2;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np;
        String str3 = null;
        if (ypP.EW()) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null && "pangle".equals(lcVar.du())) {
                if (!ypP.EW(Thread.currentThread().getStackTrace())) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 5, 1, 0, Wd.EW(Thread.currentThread().getStackTrace()));
                    return;
                } else if (ypP.lc()) {
                    str2 = Wd.EW(Thread.currentThread().getStackTrace());
                    if (!lc() && (np = this.XS) != null) {
                        np.onAdClicked();
                    }
                    str = str2;
                }
            }
            str2 = null;
            if (!lc()) {
                np.onAdClicked();
            }
            str = str2;
        } else {
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np2 = this.XS;
            if (np2 != null) {
                np2.onAdClicked();
            }
            str = null;
        }
        if (Wd.EW(this.XDO)) {
            str3 = Wd.NP(Thread.currentThread().getStackTrace());
        }
        com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = this.XDO;
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.NP(lcVar2, this.dZO, 0, str3, str, lcVar2.Zd());
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdDismissed() {
        if (ypP.EW()) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null && "pangle".equals(lcVar.du())) {
                if (!ypP.EW(Thread.currentThread().getStackTrace())) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 2, 1, 0, Wd.EW(Thread.currentThread().getStackTrace()));
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 2, 0, 0, (String) null);
            }
            if (!lc()) {
                pi();
                com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np = this.XS;
                if (np != null) {
                    np.onAdDismissed();
                }
            }
        } else {
            pi();
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np2 = this.XS;
            if (np2 != null) {
                np2.onAdDismissed();
            }
        }
        EW.NP(this.XDO);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> hashMap) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np = this.XS;
        if (np != null) {
            np.onAdReturnRevenue(hashMap);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdShowFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
        String str;
        if (Wd.EW(this.XDO)) {
            str = Wd.NP(Thread.currentThread().getStackTrace());
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()), 1, 0, str);
        EW(pAGMErrorModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011f  */
    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAdShowed() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Zd.EW.seu.onAdShowed():void");
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
    public void onUserEarnedReward(@NonNull PAGMRewardItem pAGMRewardItem) {
        String str;
        if (ypP.EW()) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null && "pangle".equals(lcVar.du())) {
                if (!ypP.EW(Thread.currentThread().getStackTrace())) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 4, 1, 0, Wd.EW(Thread.currentThread().getStackTrace()));
                    return;
                }
                if (ypP.Zd()) {
                    str = Wd.EW(Thread.currentThread().getStackTrace());
                } else {
                    str = null;
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 4, 0, 0, str);
            }
            if (!lc()) {
                if (this.yh.EW()) {
                    this.yh.lc();
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np = this.XS;
                if (np != null) {
                    np.onUserEarnedReward(pAGMRewardItem);
                    EW((com.bytedance.sdk.openadsdk.mediation.NP.lc.EW) null, 0);
                }
            }
        } else if (this.yh.EW()) {
            this.yh.lc();
        } else {
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np2 = this.XS;
            if (np2 != null) {
                np2.onUserEarnedReward(pAGMRewardItem);
                EW((com.bytedance.sdk.openadsdk.mediation.NP.lc.EW) null, 0);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.reward.PAGMRewardAdCallback
    public void onUserEarnedRewardFail(@NonNull PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np = this.XS;
        if (np != null) {
            np.onUserEarnedRewardFail(pAGMErrorModel);
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.dZO dzo, @NonNull com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc lcVar2) {
        if (oIF()) {
            this.XN = lcVar2;
            this.dZO = lcVar;
            if (lcVar != null) {
                lcVar.Zd(7);
                this.dZO.lc(1);
            }
            this.pi = this;
            this.XiW = dzo;
            dZO();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc.EW ew, int i) {
        String str;
        int i2;
        int i3;
        Map<String, Object> Zd;
        String NP = Wd.EW(this.XDO) ? Wd.NP(Thread.currentThread().getStackTrace()) : null;
        if (ew != null && (Zd = ew.Zd()) != null) {
            Integer num = (Integer) Zd.get("reason");
            int intValue = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) Zd.get("errorCode");
            int intValue2 = num2 != null ? num2.intValue() : 0;
            str = (String) Zd.get("errorMsg");
            i3 = intValue2;
            i2 = intValue;
        } else {
            str = "";
            i2 = 0;
            i3 = 0;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, i, NP, i2, i3, str);
    }

    @MainThread
    public void EW(Activity activity) {
        super.EW(activity, new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.seu.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd.EW
            public void EW() {
                seu.this.EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
            }
        });
        if (this.XS == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "Note: If GMRewardedAdListener is not set, callback information such as ad play/click/close will not be received");
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np) {
        this.XS = np;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc lcVar = this.XN;
        if (lcVar != null) {
            lcVar.EW(ew);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(@NonNull final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.seu.2
            @Override // java.lang.Runnable
            public void run() {
                if (seu.this.XS != null) {
                    seu.this.XS.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc.EW ew, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.NP np) {
        if (ew.EW()) {
            if (np != null) {
                np.onUserEarnedReward(new PAGMRewardItem((int) ew.NP(), ew.lc()));
                return;
            }
            return;
        }
        Map<String, Object> Zd = ew.Zd();
        int i = 0;
        String str = "";
        if (Zd != null) {
            try {
                i = Integer.parseInt(String.valueOf(Zd.get("errorCode")));
                str = String.valueOf(Zd.get("errorMsg"));
            } catch (Exception unused) {
            }
        }
        if (np != null) {
            np.onUserEarnedRewardFail(new PAGMErrorModel(i, str));
        }
    }
}
