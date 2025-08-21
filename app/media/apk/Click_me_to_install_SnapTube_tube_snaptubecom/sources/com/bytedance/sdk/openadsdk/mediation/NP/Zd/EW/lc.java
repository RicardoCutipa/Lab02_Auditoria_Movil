package com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.dZO;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk;
import com.bytedance.sdk.openadsdk.mediation.NP.lc;
/* loaded from: classes.dex */
public abstract class lc implements com.bytedance.sdk.openadsdk.mediation.NP.EW.EW {
    private final lc.EW EW = new lc.EW();

    private void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.NP np) {
        if (np != null) {
            this.EW.EW(np.bTk());
            this.EW.NP(np.oA());
            this.EW.oA(np.YB());
            if (np instanceof seu) {
                this.EW.EW(np.EW(((seu) np).Zd()));
            } else {
                this.EW.EW(np.EW(false));
            }
            this.EW.EW(np.dms());
            this.EW.NP(np.ypP());
            this.EW.Zd(true);
            this.EW.EW(np.Wd());
        }
    }

    public com.bytedance.sdk.openadsdk.mediation.NP.lc bTk() {
        return this.EW.EW();
    }

    public String oIF() {
        return "";
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.EW ew, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.EW.lc lcVar) {
        if (ew != null) {
            EW(ew);
            this.EW.EW(ew.EW(), ew.NP());
            this.EW.lc(ew.lc());
        }
    }

    public void EW(Zd zd, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc.lc lcVar) {
        if (zd != null) {
            EW(zd);
            this.EW.Zd(zd.EW());
            this.EW.bTk(zd.NP());
            this.EW.NP(zd.lc());
            this.EW.oA(zd.Zd());
            this.EW.seu(zd.Jjt());
            this.EW.bTk(zd.Mw());
        }
    }

    public void EW(oIF oif, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd.lc lcVar) {
        if (oif != null) {
            EW(oif);
            this.EW.EW(oif.EW(), oif.lc());
            this.EW.Zd(oif.Zd());
            this.EW.dZO(oif.Jjt());
            this.EW.Zd(oif.NP());
        }
    }

    public void EW(dZO dzo, @NonNull com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.oA.lc lcVar) {
        if (dzo != null) {
            EW(dzo);
            this.EW.NP(dzo.EW());
            this.EW.oA(dzo.NP());
            this.EW.Zd(dzo.lc());
            this.EW.bTk(dzo.Zd());
        }
    }

    public void EW(seu seuVar, bTk btk, com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.lc lcVar) {
        if (seuVar != null) {
            EW(seuVar);
            this.EW.EW(seuVar.EW(), seuVar.NP());
            this.EW.Zd(seuVar.lc());
            this.EW.EW(seuVar.Mw());
            this.EW.oA(seuVar.PS());
            this.EW.EW(seuVar.UtC());
        }
    }
}
