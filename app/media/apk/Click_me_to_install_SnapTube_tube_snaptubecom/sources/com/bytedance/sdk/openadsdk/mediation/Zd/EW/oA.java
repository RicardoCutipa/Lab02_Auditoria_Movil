package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.content.Context;
import android.os.SystemClock;
import org.json.JSONArray;
/* loaded from: classes.dex */
public abstract class oA extends com.bytedance.sdk.openadsdk.mediation.Zd.oA.bTk {
    public oA(Context context, String str) {
        super(context, str);
    }

    private com.bytedance.sdk.openadsdk.mediation.NP.EW kso() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar;
        String str;
        String str2 = null;
        if (!this.ktR || (lcVar = this.dZO) == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.NP.lc EW = com.bytedance.sdk.openadsdk.mediation.Zd.oIF.NP.EW(lcVar);
        EW.dZO(com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.lc());
        EW.EW(this.Zd);
        com.bytedance.sdk.openadsdk.mediation.NP.NP.EW ew = new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(40047, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40047));
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null) {
            str = oAVar.jio();
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(EW, str, true, rHn(), 40047);
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar2 = this.Zd;
        if (oAVar2 != null) {
            str2 = oAVar2.jio();
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(EW, (com.bytedance.sdk.openadsdk.mediation.NP.EW) ew, str2, rHn(), SystemClock.elapsedRealtime() - this.WDI, true);
        return ew;
    }

    private com.bytedance.sdk.openadsdk.mediation.NP.EW lc() {
        com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar;
        String str;
        String str2 = null;
        if (!this.Yx || (lcVar = this.dZO) == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.mediation.NP.lc EW = com.bytedance.sdk.openadsdk.mediation.Zd.oIF.NP.EW(lcVar);
        EW.dZO(com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.lc());
        EW.EW(this.Zd);
        com.bytedance.sdk.openadsdk.mediation.NP.NP.EW ew = new com.bytedance.sdk.openadsdk.mediation.NP.NP.EW(40048, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(40048));
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar = this.Zd;
        if (oAVar != null) {
            str = oAVar.jio();
        } else {
            str = null;
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(EW, str, true, rHn(), 40048);
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar2 = this.Zd;
        if (oAVar2 != null) {
            str2 = oAVar2.jio();
        }
        com.bytedance.sdk.openadsdk.mediation.dZO.bTk.EW(EW, (com.bytedance.sdk.openadsdk.mediation.NP.EW) ew, str2, rHn(), SystemClock.elapsedRealtime() - this.WDI, true);
        return ew;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pi() {
        super.dZO();
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void dZO() {
        JSONArray NP = com.bytedance.sdk.openadsdk.mediation.NP.Zd.oA.NP();
        if (NP != null && NP.length() != 0 && !com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().oKp()) {
            com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(new com.bytedance.sdk.openadsdk.mediation.NP.Zd.seu() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.oA.2
                @Override // com.bytedance.sdk.openadsdk.mediation.NP.Zd.seu
                public void EW() {
                    oA.this.pi();
                }
            });
        } else {
            pi();
        }
    }

    public boolean oIF() {
        if (this.dZO == null) {
            return true;
        }
        final com.bytedance.sdk.openadsdk.mediation.NP.EW lc = lc();
        if (lc == null && (lc = kso()) == null) {
            return true;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.NP(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.oA.1
            @Override // java.lang.Runnable
            public void run() {
                oA.this.EW(lc);
            }
        });
        return false;
    }
}
