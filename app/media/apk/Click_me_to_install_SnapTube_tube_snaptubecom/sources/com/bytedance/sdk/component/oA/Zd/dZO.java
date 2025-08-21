package com.bytedance.sdk.component.oA.Zd;

import com.bytedance.sdk.component.oA.Mw;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class dZO extends EW {
    private Throwable EW;
    private int NP;
    private String lc;

    public dZO(int i, String str, Throwable th) {
        this.NP = i;
        this.lc = str;
        this.EW = th;
    }

    private void NP(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        Mw seu = lcVar.seu();
        if (seu != null) {
            seu.EW(this.NP, this.lc, this.EW);
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        lcVar.EW(new com.bytedance.sdk.component.oA.lc.EW(this.NP, this.lc, this.EW));
        String rHn = lcVar.rHn();
        Map<String, List<com.bytedance.sdk.component.oA.lc.lc>> oIF = lcVar.du().oIF();
        List<com.bytedance.sdk.component.oA.lc.lc> list = oIF.get(rHn);
        if (list == null) {
            NP(lcVar);
            return;
        }
        synchronized (list) {
            try {
                for (com.bytedance.sdk.component.oA.lc.lc lcVar2 : list) {
                    NP(lcVar2);
                }
                list.clear();
                oIF.remove(rHn);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return MetricTracker.Action.FAILED;
    }
}
