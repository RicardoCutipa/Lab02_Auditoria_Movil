package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.rkJ;
import com.bytedance.sdk.openadsdk.component.reward.EW.PS;
import com.bytedance.sdk.openadsdk.component.reward.EW.Wd;
import com.bytedance.sdk.openadsdk.component.reward.view.AJB;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
/* loaded from: classes.dex */
public class EW {
    protected rkJ AJB;
    protected com.bytedance.sdk.openadsdk.component.reward.EW.EW EW;
    protected UtC NP;
    protected int Zd;
    protected final AJB bTk;
    protected final Wd dZO;
    protected int lc;
    protected final PS oA;
    protected final com.bytedance.sdk.openadsdk.component.reward.EW.UtC oIF;
    protected com.bytedance.sdk.openadsdk.core.Wd.Zd.NP seu;

    public EW(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        this.EW = ew;
        this.NP = ew.NP;
        this.lc = ew.Jd;
        this.Zd = ew.ltG;
        this.oA = ew.rHn;
        this.bTk = ew.Uo;
        this.oIF = ew.MP;
        this.dZO = ew.WDI;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.Wd.Zd.NP np, rkJ rkj) {
        this.seu = np;
        this.AJB = rkj;
    }

    public boolean NP() {
        if (Mw.NP(this.EW.NP) && this.EW.du.get()) {
            FrameLayout bTk = this.EW.Uo.bTk();
            bTk.setVisibility(4);
            bTk.setVisibility(0);
            return false;
        } else if (this.EW.AJB.get() || this.EW.YB.get() || rHn.UtC(this.EW.NP)) {
            return false;
        } else {
            return true;
        }
    }

    public void lc() {
        if (rHn.NP(this.EW.NP) && DeviceUtils.oIF() == 0) {
            this.EW.oKp = true;
        }
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
        ew.WDI.NP(ew.oKp);
    }

    public boolean EW() {
        return this.EW.NP.ZdT() || this.EW.NP.Gx() == 15 || this.EW.NP.Gx() == 5 || this.EW.NP.Gx() == 50;
    }

    public void EW(boolean z) {
        if (this.EW.AJB.get()) {
            return;
        }
        UtC utC = this.NP;
        if (utC != null && utC.PKB()) {
            this.dZO.lc(false);
            this.dZO.EW(true);
            this.EW.Uo.NP(8);
            this.EW.Uo.lc(8);
            return;
        }
        if (!z) {
            this.dZO.lc(false);
            this.dZO.EW(false);
            this.dZO.Zd(false);
            this.EW.Uo.oA(8);
        } else {
            this.dZO.EW(this.EW.NP.YG());
            if (rHn.UtC(this.EW.NP) || EW()) {
                this.dZO.lc(true);
            }
            if (!EW() && (!(this instanceof oIF) || !this.EW.NP.EW())) {
                this.dZO.bTk();
                this.EW.Uo.oA(0);
            } else {
                this.dZO.Zd(true);
            }
        }
        if (z) {
            com.bytedance.sdk.openadsdk.component.reward.EW.EW ew = this.EW;
            if (ew.FEW != com.bytedance.sdk.openadsdk.component.reward.view.NP.EW) {
                ew.Uo.NP(8);
                this.EW.Uo.lc(8);
                return;
            }
            ew.Uo.NP(0);
            this.EW.Uo.lc(0);
            return;
        }
        this.EW.Uo.NP(4);
        this.EW.Uo.lc(8);
    }
}
