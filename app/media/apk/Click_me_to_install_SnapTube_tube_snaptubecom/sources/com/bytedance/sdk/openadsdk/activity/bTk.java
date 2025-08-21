package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.NP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public abstract class bTk {
    public boolean AJB;
    private final NP EW;
    protected IListenerManager YB;
    protected final UtC dZO;
    public int seu;
    protected com.bytedance.sdk.openadsdk.ypP.oA ypP = new com.bytedance.sdk.openadsdk.ypP.oA() { // from class: com.bytedance.sdk.openadsdk.activity.bTk.1
        @Override // com.bytedance.sdk.openadsdk.ypP.oA
        public void EW() {
            bTk.this.Wd();
        }
    };

    public bTk(NP np, UtC utC, int i) {
        this.EW = np;
        this.dZO = utC;
        this.seu = i;
    }

    public abstract View EW();

    public void EW(Activity activity) {
    }

    public void Jjt() {
    }

    public final void KW() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdVideoBarClick");
        } else {
            this.EW.YB();
        }
    }

    public void MsH() {
        if (this.EW.Mw()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdShow");
        } else {
            this.EW.dms();
        }
        this.EW.PS();
    }

    public void NP(Activity activity) {
    }

    public abstract void NP(boolean z);

    public void PS() {
    }

    public void PVN() {
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onAdClose");
        } else {
            this.EW.ypP();
        }
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.EW.EW Ps();

    public void Wd() {
    }

    public void XiW() {
        if (this.dZO != null) {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("videoForceBreak", this.dZO);
        }
        this.EW.EW(this);
    }

    public void Zd(Activity activity) {
    }

    public abstract boolean a_();

    public abstract String b_();

    public abstract boolean du();

    public NP fH() {
        return this.EW;
    }

    public abstract String fg();

    public void lc(Activity activity) {
    }

    public void oA(Activity activity) {
    }

    public Activity rkJ() {
        return this.EW.lc();
    }

    private void NP(final String str) {
        MP.lc(new dZO("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.bTk.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bTk.this.lc(1).executeFullVideoCallback(bTk.this.fg(), str);
                } catch (Throwable th) {
                    ypP.EW("Scene", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void EW(Activity activity, Bundle bundle) {
    }

    public final IListenerManager lc(int i) {
        if (this.YB == null) {
            this.YB = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.EW.EW().EW(i));
        }
        return this.YB;
    }

    public void EW(Activity activity, NP.oA oAVar) {
    }

    public void EW(bTk btk, bTk btk2, NP.oA oAVar) {
    }

    public void EW(boolean z, boolean z2, boolean z3, int i) {
        this.EW.EW(this, z, z2, z3, i);
    }

    public void EW(String str) {
        if (a_()) {
            EW(str, false, 0, "", 0, "");
        } else {
            NP(str);
        }
    }

    private void EW(final String str, final boolean z, final int i, final String str2, final int i2, final String str3) {
        MP.lc(new dZO("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.bTk.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bTk.this.lc(0).executeRewardVideoCallback(bTk.this.fg(), str, z, i, str2, i2, str3);
                } catch (Throwable th) {
                    ypP.EW("Scene", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public final void EW(boolean z, int i, String str, int i2, String str2) {
        if (this.EW.Wd()) {
            return;
        }
        if (com.bytedance.sdk.openadsdk.multipro.NP.lc()) {
            EW("onRewardVerify", z, i, str, i2, str2);
            this.EW.Jjt();
            return;
        }
        this.EW.EW(this, z, i, str, i2, str2);
    }
}
