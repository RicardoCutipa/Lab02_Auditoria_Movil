package com.bytedance.sdk.openadsdk.mediation.Zd.oIF;

import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public class dms {
    private final boolean EW;
    private oA NP;
    private final ArrayList<oA> Zd = new ArrayList<>();
    private oA lc;
    private final String oA;

    public dms(String str, boolean z) {
        this.oA = str;
        this.EW = z;
    }

    private void lc() {
        double EW = com.bytedance.sdk.openadsdk.mediation.Zd.EW.YB.EW().EW(this.oA, this.NP.Yx(), this.NP.ktR());
        oA oAVar = this.NP;
        if (oAVar != null && EW != -1.0d) {
            int vx = oAVar.vx();
            int Zw = this.NP.Zw();
            if (vx != -1 && Zw != -1 && EW <= vx && EW > Zw) {
                this.NP.lc(EW);
                return;
            } else {
                EW(EW);
                return;
            }
        }
        this.NP = this.lc;
    }

    public void EW(oA oAVar) {
        this.Zd.add(oAVar);
    }

    public void NP(oA oAVar) {
        this.NP = oAVar;
        this.lc = oAVar;
    }

    public void EW() {
        if (this.EW) {
            lc();
        }
    }

    public oA NP() {
        return this.NP;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, String str) {
        if (this.EW) {
            com.bytedance.sdk.openadsdk.mediation.Zd.EW.YB.EW().EW(lcVar, str, this.lc.Yx());
            lc();
        }
    }

    private void EW(double d) {
        oA oAVar;
        Iterator<oA> it2 = this.Zd.iterator();
        while (true) {
            if (!it2.hasNext()) {
                oAVar = null;
                break;
            }
            oAVar = it2.next();
            int vx = oAVar.vx();
            int Zw = oAVar.Zw();
            if (vx != -1 && Zw != -1 && d <= vx && d > Zw) {
                oAVar.lc(d);
                break;
            }
        }
        if (oAVar == null) {
            this.NP = this.lc;
        } else {
            this.NP = oAVar;
        }
    }
}
