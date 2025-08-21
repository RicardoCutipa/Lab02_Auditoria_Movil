package com.bytedance.sdk.openadsdk.mediation.NP;

import java.util.HashMap;
import java.util.Map;
@Deprecated
/* loaded from: classes.dex */
public class oA {
    protected Map<String, Object> EW;

    public oA() {
        this.EW = null;
        this.EW = new HashMap();
    }

    public Map<String, Object> EW() {
        Map<String, Object> map = this.EW;
        if (map == null) {
            HashMap hashMap = new HashMap();
            this.EW = hashMap;
            return hashMap;
        }
        return map;
    }
}
