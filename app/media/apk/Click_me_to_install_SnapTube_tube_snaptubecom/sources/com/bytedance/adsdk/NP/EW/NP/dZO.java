package com.bytedance.adsdk.NP.EW.NP;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class dZO {
    private final List<EW<com.bytedance.adsdk.NP.lc.NP.Wd, Path>> EW;
    private final List<EW<Integer, Integer>> NP;
    private final List<com.bytedance.adsdk.NP.lc.NP.dZO> lc;

    public dZO(List<com.bytedance.adsdk.NP.lc.NP.dZO> list) {
        this.lc = list;
        this.EW = new ArrayList(list.size());
        this.NP = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.EW.add(list.get(i).NP().EW());
            this.NP.add(list.get(i).lc().EW());
        }
    }

    public List<com.bytedance.adsdk.NP.lc.NP.dZO> EW() {
        return this.lc;
    }

    public List<EW<com.bytedance.adsdk.NP.lc.NP.Wd, Path>> NP() {
        return this.EW;
    }

    public List<EW<Integer, Integer>> lc() {
        return this.NP;
    }
}
