package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.vungle.ads.internal.protos.Sdk;
/* loaded from: classes.dex */
public class seu extends NP {
    public seu(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(FrameLayout frameLayout) {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void PS() {
        if (rHn.dZO(this.NP) && this.EW.MP.vWG() && !this.EW.MP.kso()) {
            UtC();
        }
        if (rHn.oIF(this.EW.NP)) {
            if (DeviceUtils.oIF() == 0) {
                this.EW.oKp = true;
            }
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.oKp) {
                ew.WDI.NP(true);
                this.EW.DF.EW(true);
            }
        }
        this.EW.XS.EW();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean bTk() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void du() {
        if (this.EW.rkJ.dZO(com.bytedance.sdk.openadsdk.component.reward.EW.dZO.lc) && rHn.UtC(this.EW.NP)) {
            this.EW.rkJ.lc("return_foreground");
            com.bytedance.sdk.openadsdk.core.widget.NP np = this.dms;
            if ((np == null || !np.isShowing()) && this.EW.rkJ.NP() >= 0.0f) {
                this.EW.rkJ.oA(0);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void fg() {
        super.fg();
        if (rHn.UtC(this.EW.NP)) {
            this.AJB.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
            this.EW.rkJ.lc("go_background");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean oA() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void oIF() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void phC() {
        super.phC();
        if (rHn.UtC(this.EW.NP)) {
            this.AJB.removeMessages(Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
            this.EW.rkJ.lc("go_background");
        }
    }

    public static boolean EW(UtC utC) {
        return rHn.oIF(utC) || rHn.UtC(utC);
    }
}
