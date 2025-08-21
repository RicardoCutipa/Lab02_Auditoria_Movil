package com.bytedance.sdk.component.oA.EW;

import com.bytedance.sdk.component.oA.seu;
import com.bytedance.sdk.component.oA.ypP;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public class NP {
    public static ypP EW() {
        return new ypP() { // from class: com.bytedance.sdk.component.oA.EW.NP.1
            private WeakHashMap<String, String> EW = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.oA.ypP
            public String EW(seu seuVar) {
                return EW(seuVar.EW() + "#width=" + seuVar.NP() + "#height=" + seuVar.lc() + "#scaletype=" + seuVar.Zd() + "#bitmapConfig=" + seuVar.bTk());
            }

            @Override // com.bytedance.sdk.component.oA.ypP
            public String NP(seu seuVar) {
                return EW(seuVar.EW());
            }

            private String EW(String str) {
                String str2 = this.EW.get(str);
                if (str2 == null) {
                    String EW = com.bytedance.sdk.component.oA.lc.lc.lc.EW(str);
                    this.EW.put(str, EW);
                    return EW;
                }
                return str2;
            }
        };
    }
}
