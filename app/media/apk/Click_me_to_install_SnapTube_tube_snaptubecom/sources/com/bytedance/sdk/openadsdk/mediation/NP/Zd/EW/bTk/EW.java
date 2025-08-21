package com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.NP.seu;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.dZO;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.oA;
import com.bytedance.sdk.openadsdk.mediation.Zd.EW.AJB;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc {
    private AJB EW;

    public EW(Context context, String str) {
        this.EW = new AJB(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public Zd NP() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.bTk();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String Zd() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.PVN();
        }
        return "";
    }

    public Map<String, Object> dZO() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.gJT();
        }
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String lc() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.XiW();
        }
        return "undefined";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public String oA() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.MsH();
        }
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc
    public String oIF() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.fH();
        }
        return "";
    }

    public boolean seu() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.NP();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.EW.EW
    public Zd EW() {
        AJB ajb = this.EW;
        if (ajb != null) {
            return ajb.rkJ();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.lc
    public void EW(final seu seuVar, final bTk btk, final lc lcVar) {
        super.EW(seuVar, btk, lcVar);
        if (btk == null) {
            if (this.EW != null) {
                if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(this.EW.fH(), 3) && lcVar != null) {
                    lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40031, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40031)));
                    return;
                } else if (!com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().du()) {
                    if (lcVar != null) {
                        lcVar.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(40034, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40034)));
                        return;
                    }
                    return;
                } else {
                    this.EW.EW(seuVar.Jjt());
                    if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().xW()) {
                        oA.EW(new dZO() { // from class: com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.EW.1
                            @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.dZO
                            public void EW() {
                                EW.this.EW.EW(EW.this.bTk(), seuVar, btk, lcVar);
                            }
                        });
                        return;
                    } else {
                        this.EW.EW(bTk(), seuVar, btk, lcVar);
                        return;
                    }
                }
            }
            return;
        }
        throw null;
    }

    public void EW(NP np) {
        AJB ajb = this.EW;
        if (ajb != null) {
            ajb.EW(np);
        }
    }

    public void EW(final Activity activity) {
        AJB ajb = this.EW;
        if (ajb != null) {
            ajb.NP((com.bytedance.sdk.openadsdk.mediation.lc.lc) null);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.NP.Zd.EW.bTk.EW.2
                @Override // java.lang.Runnable
                public void run() {
                    if (EW.this.EW != null) {
                        EW.this.EW.EW(activity);
                    }
                }
            });
        }
    }
}
