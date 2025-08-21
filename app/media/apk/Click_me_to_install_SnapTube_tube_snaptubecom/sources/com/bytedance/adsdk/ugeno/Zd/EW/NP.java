package com.bytedance.adsdk.ugeno.Zd.EW;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class NP implements lc {
    private List<Zd> EW = new CopyOnWriteArrayList();

    @Override // com.bytedance.adsdk.ugeno.Zd.EW.lc
    public void EW(Zd zd) {
        this.EW.add(zd);
    }

    @Override // com.bytedance.adsdk.ugeno.Zd.EW.lc
    public void EW(String str) {
        if (this.EW.isEmpty()) {
            return;
        }
        for (Zd zd : this.EW) {
            zd.EW(str);
        }
    }
}
