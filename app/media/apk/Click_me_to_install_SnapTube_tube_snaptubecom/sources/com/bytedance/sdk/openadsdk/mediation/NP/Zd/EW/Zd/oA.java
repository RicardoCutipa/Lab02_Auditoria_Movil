package com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.Zd;

import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.Zd.EW.oIF;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc {
    private static final String EW = "oA";
    private oIF NP;

    public oA(Context context, String str) {
        this.NP = new oIF(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd EW() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public com.bytedance.sdk.openadsdk.mediation.NP.Zd NP() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String Zd() {
        oIF oif = this.NP;
        if (oif != null) {
            return oif.PVN();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String lc() {
        oIF oif = this.NP;
        if (oif != null) {
            return oif.XiW();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String oA() {
        oIF oif = this.NP;
        if (oif != null) {
            return oif.MsH();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc
    public String oIF() {
        oIF oif = this.NP;
        if (oif != null) {
            return oif.fH();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc
    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.oIF oif, lc lcVar) {
        super.EW(oif, lcVar);
        if (this.NP != null) {
            if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(this.NP.fH(), 5) && lcVar != null) {
                lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40031, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40031)));
                return;
            }
            if (oif != null) {
                if (oif.Jjt() == 1) {
                    if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().fg()) {
                        if (lcVar != null) {
                            lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40035, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40035)));
                            return;
                        }
                        return;
                    }
                } else if (oif.Jjt() == 2 && !com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().rHn()) {
                    if (lcVar != null) {
                        lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40038, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40038)));
                        return;
                    }
                    return;
                }
            }
            this.NP.EW(bTk(), oif, lcVar);
        }
    }
}
