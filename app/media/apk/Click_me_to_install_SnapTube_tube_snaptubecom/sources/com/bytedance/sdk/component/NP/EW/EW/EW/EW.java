package com.bytedance.sdk.component.NP.EW.EW.EW;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.component.NP.EW.Zd {
    public static volatile seu EW;
    private ExecutorService Zd;
    private List<com.bytedance.sdk.component.NP.EW.NP> NP = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.NP.EW.NP> lc = new CopyOnWriteArrayList();

    public EW(ExecutorService executorService) {
        this.Zd = executorService;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public int EW() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public ExecutorService NP() {
        ExecutorService executorService;
        if (EW != null) {
            executorService = EW.EW();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            return executorService;
        }
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public List<com.bytedance.sdk.component.NP.EW.NP> Zd() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public List<com.bytedance.sdk.component.NP.EW.NP> lc() {
        return this.NP;
    }

    public boolean oA() {
        if (EW != null && EW.EW() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public void EW(int i) {
    }

    public static void EW(seu seuVar) {
        EW = seuVar;
    }
}
