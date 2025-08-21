package com.bytedance.adsdk.NP.lc.EW;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
abstract class Wd<V, O> implements dms<V, O> {
    final List<com.bytedance.adsdk.NP.oIF.EW<V>> EW;

    public Wd(List<com.bytedance.adsdk.NP.oIF.EW<V>> list) {
        this.EW = list;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public boolean NP() {
        if (this.EW.isEmpty() || (this.EW.size() == 1 && this.EW.get(0).oA())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.adsdk.NP.lc.EW.dms
    public List<com.bytedance.adsdk.NP.oIF.EW<V>> lc() {
        return this.EW;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.EW.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.EW.toArray()));
        }
        return sb.toString();
    }
}
