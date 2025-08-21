package com.bytedance.sdk.component.oA.Zd;

import com.bytedance.sdk.component.oA.Mw;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class dms<T> extends EW {
    private T EW;
    private com.bytedance.sdk.component.oA.bTk NP;
    private boolean lc;

    public dms(T t, com.bytedance.sdk.component.oA.bTk btk, boolean z) {
        this.EW = t;
        this.NP = btk;
        this.lc = z;
    }

    private Map<String, String> NP() {
        com.bytedance.sdk.component.oA.bTk btk = this.NP;
        if (btk != null) {
            return btk.oA();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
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

    private void NP(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        Mw seu = lcVar.seu();
        if (seu != null) {
            seu.EW(new com.bytedance.sdk.component.oA.lc.Zd().EW(lcVar, this.EW, NP(), this.lc));
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "success";
    }
}
