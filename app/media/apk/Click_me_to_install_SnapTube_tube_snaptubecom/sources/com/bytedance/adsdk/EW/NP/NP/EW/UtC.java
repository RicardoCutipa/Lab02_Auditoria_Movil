package com.bytedance.adsdk.EW.NP.NP.EW;

import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class UtC extends PS {
    private static final ThreadLocal<StringBuilder> Zd = new ThreadLocal<StringBuilder>() { // from class: com.bytedance.adsdk.EW.NP.NP.EW.UtC.1
        @Override // java.lang.ThreadLocal
        /* renamed from: EW */
        public StringBuilder initialValue() {
            return new StringBuilder();
        }
    };

    public UtC() {
        super(com.bytedance.adsdk.EW.NP.Zd.lc.PLUS);
    }

    @Override // com.bytedance.adsdk.EW.NP.NP.EW
    public Object EW(Map<String, JSONObject> map) {
        Object EW;
        Object EW2 = this.EW.EW(map);
        if (EW2 == null || (EW = this.NP.EW(map)) == null) {
            return null;
        }
        if (!(EW2 instanceof String) && !(EW instanceof String)) {
            return com.bytedance.adsdk.EW.NP.oA.EW.dZO.EW((Number) EW2, (Number) EW);
        }
        StringBuilder sb = Zd.get();
        sb.append(EW2);
        sb.append(EW);
        String sb2 = sb.toString();
        sb.setLength(0);
        return sb2;
    }
}
