package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.NP.NP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
/* loaded from: classes.dex */
public class dZO extends NP {
    private com.bytedance.sdk.openadsdk.component.reward.view.EW Jjt;

    public dZO(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
    }

    private boolean nY() {
        return UtC.oA(this.NP);
    }

    public FrameLayout KW() {
        com.bytedance.sdk.openadsdk.component.reward.view.EW ew = this.Jjt;
        if (ew != null) {
            return ew.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public NP.EW Zd() {
        return new NP.EW() { // from class: com.bytedance.sdk.openadsdk.component.reward.NP.dZO.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP.EW
            public void EW(boolean z) {
                if (dZO.this.Jjt != null) {
                    dZO.this.Jjt.setIsMute(z);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean bTk() {
        return nY();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean oA() {
        return nY();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void oIF() {
        this.bTk.lc(8);
        this.bTk.NP(8);
        if (this.NP.Ps() == 2) {
            this.dZO.EW(false);
            this.dZO.lc(false);
            this.dZO.Zd(false);
            this.bTk.oA(8);
            return;
        }
        this.dZO.EW(this.NP.YG());
        this.dZO.lc(nY());
        this.dZO.Zd(nY());
        if (nY()) {
            this.bTk.oA(8);
            return;
        }
        this.dZO.bTk();
        this.bTk.oA(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.view.EW ew = new com.bytedance.sdk.openadsdk.component.reward.view.EW(this.EW.uZU, this.YB);
        this.Jjt = ew;
        ew.setDownloadListener(this.ypP);
        com.bytedance.sdk.openadsdk.component.reward.view.EW ew2 = this.Jjt;
        UtC utC = this.NP;
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew3 = this.EW;
        ew2.EW(utC, ew3.FEW, ew3.eZ, this.lc, this.Zd);
        frameLayout.addView(this.Jjt.getInteractionStyleRootView());
    }

    public static boolean EW(UtC utC) {
        return (utC.oO() || utC.sZ() == 100.0f) ? false : true;
    }
}
