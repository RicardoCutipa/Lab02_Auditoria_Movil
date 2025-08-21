package com.bytedance.adsdk.NP.EW.EW;

import android.graphics.Path;
import com.bytedance.adsdk.NP.EW.NP.EW;
import com.bytedance.adsdk.NP.lc.NP.du;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class UtC implements dms, EW.InterfaceC0083EW {
    private final String NP;
    private final com.bytedance.adsdk.NP.seu Zd;
    private boolean bTk;
    private final boolean lc;
    private final com.bytedance.adsdk.NP.EW.NP.dms oA;
    private final Path EW = new Path();
    private final NP oIF = new NP();

    public UtC(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.lc.lc.EW ew, com.bytedance.adsdk.NP.lc.NP.PS ps) {
        this.NP = ps.EW();
        this.lc = ps.lc();
        this.Zd = seuVar;
        com.bytedance.adsdk.NP.EW.NP.dms EW = ps.NP().EW();
        this.oA = EW;
        ew.EW(EW);
        EW.EW(this);
    }

    private void NP() {
        this.bTk = false;
        this.Zd.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.NP.EW.NP.EW.InterfaceC0083EW
    public void EW() {
        NP();
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.dms
    public Path Zd() {
        if (this.bTk) {
            return this.EW;
        }
        this.EW.reset();
        if (this.lc) {
            this.bTk = true;
            return this.EW;
        }
        Path oIF = this.oA.oIF();
        if (oIF == null) {
            return this.EW;
        }
        this.EW.set(oIF);
        this.EW.setFillType(Path.FillType.EVEN_ODD);
        this.oIF.EW(this.EW);
        this.bTk = true;
        return this.EW;
    }

    @Override // com.bytedance.adsdk.NP.EW.EW.lc
    public void EW(List<lc> list, List<lc> list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            lc lcVar = list.get(i);
            if (lcVar instanceof phC) {
                phC phc = (phC) lcVar;
                if (phc.NP() == du.EW.SIMULTANEOUSLY) {
                    this.oIF.EW(phc);
                    phc.EW(this);
                }
            }
            if (lcVar instanceof du) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((du) lcVar);
            }
        }
        this.oA.EW((List<du>) arrayList);
    }
}
