package com.bytedance.adsdk.ugeno.Zd.EW;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class EW {
    private volatile Map<String, lc> EW = new HashMap();

    public lc EW(String str) {
        if (this.EW.containsKey(str) && this.EW.get(str) != null) {
            return this.EW.get(str);
        }
        NP np = new NP();
        this.EW.put(str, np);
        return np;
    }

    public void EW(String str, lc lcVar) {
        if (!this.EW.containsKey(str) || this.EW.get(str) == null) {
            this.EW.put(str, lcVar);
        }
    }
}
