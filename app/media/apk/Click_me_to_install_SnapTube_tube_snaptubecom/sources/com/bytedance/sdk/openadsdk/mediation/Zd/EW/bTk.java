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
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class bTk extends com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd implements com.bytedance.sdk.openadsdk.mediation.EW.NP.NP {
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc XN;
    private com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP XS;
    private AtomicBoolean yh;

    public bTk(Context context, String str) {
        super(context, str);
        this.yh = new AtomicBoolean(false);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void Zd() {
        super.Zd();
        this.XS = null;
        this.XN = null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void oA() {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar = this.XN;
        if (lcVar != null) {
            lcVar.EW();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdClicked() {
        String str;
        String str2;
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP np;
        String str3 = null;
        if (ypP.EW()) {
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar = this.XDO;
            if (lcVar != null && "pangle".equals(lcVar.du())) {
                if (!ypP.NP(Thread.currentThread().getStackTrace())) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 5, 1, 0, Wd.EW(Thread.currentThread().getStackTrace()));
                    return;
                } else if (ypP.bTk()) {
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
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP np2 = this.XS;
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
                if (!ypP.NP(Thread.currentThread().getStackTrace())) {
                    com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 2, 1, 0, Wd.EW(Thread.currentThread().getStackTrace()));
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(this.XDO, this.dZO, 2, 0, 0, (String) null);
            }
            if (!lc()) {
                pi();
                com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP np = this.XS;
                if (np != null) {
                    np.onAdDismissed();
                }
            }
        } else {
            pi();
            com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP np2 = this.XS;
            if (np2 != null) {
                np2.onAdDismissed();
            }
        }
        EW.NP(this.XDO);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    public void onAdReturnRevenue(HashMap<String, String> hashMap) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP np = this.XS;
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
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAdShowed() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Zd.EW.bTk.onAdShowed():void");
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd zd, @NonNull com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar2) {
        if (oIF()) {
            this.XN = lcVar2;
            this.dZO = lcVar;
            if (lcVar != null) {
                lcVar.Zd(8);
                this.dZO.lc(1);
            }
            this.pi = this;
            this.XiW = zd;
            dZO();
        }
    }

    @MainThread
    public void EW(Activity activity) {
        super.EW(activity, new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.bTk.1
            @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.Zd.EW
            public void EW() {
                bTk.this.EW(new PAGMErrorModel(40052, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40052)));
            }
        });
        if (this.XS == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "Note: if GMFullVideoAdListener is not set, you will not receive callback information such as ad play/click/close");
        }
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.NP np) {
        this.XS = np;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew) {
        com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar = this.XN;
        if (lcVar != null) {
            lcVar.EW(ew);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(@NonNull final PAGMErrorModel pAGMErrorModel) {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.bTk.2
            @Override // java.lang.Runnable
            public void run() {
                if (bTk.this.XS != null) {
                    bTk.this.XS.onAdShowFailed(pAGMErrorModel);
                }
            }
        });
    }
}
