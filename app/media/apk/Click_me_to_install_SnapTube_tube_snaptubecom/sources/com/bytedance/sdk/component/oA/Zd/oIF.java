package com.bytedance.sdk.component.oA.Zd;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class oIF extends EW {
    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public void EW(com.bytedance.sdk.component.oA.lc.lc lcVar) {
        List<com.bytedance.sdk.component.oA.lc.lc> list;
        String rHn = lcVar.rHn();
        Map<String, List<com.bytedance.sdk.component.oA.lc.lc>> oIF = lcVar.du().oIF();
        synchronized (oIF) {
            try {
                list = oIF.get(rHn);
                if (list == null) {
                    list = new LinkedList<>();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (list) {
            try {
                list.add(lcVar);
                oIF.put(rHn, list);
                if (list.size() <= 1) {
                    lcVar.EW(new Zd());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bytedance.sdk.component.oA.Zd.seu
    public String EW() {
        return "check_duplicate";
    }
}
