package com.bytedance.adsdk.NP.lc.NP;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class Mw implements lc {
    private final String EW;
    private final List<lc> NP;
    private final boolean lc;

    public Mw(String str, List<lc> list, boolean z) {
        this.EW = str;
        this.NP = list;
        this.lc = z;
    }

    public String EW() {
        return this.EW;
    }

    public List<lc> NP() {
        return this.NP;
    }

    public boolean lc() {
        return this.lc;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.EW + "' Shapes: " + Arrays.toString(this.NP.toArray()) + '}';
    }

    @Override // com.bytedance.adsdk.NP.lc.NP.lc
    public com.bytedance.adsdk.NP.EW.EW.lc EW(com.bytedance.adsdk.NP.seu seuVar, com.bytedance.adsdk.NP.oIF oif, com.bytedance.adsdk.NP.lc.lc.EW ew) {
        return new com.bytedance.adsdk.NP.EW.EW.Zd(seuVar, ew, this, oif);
    }
}
