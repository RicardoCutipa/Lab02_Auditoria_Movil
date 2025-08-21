package com.bytedance.sdk.openadsdk.rHn.EW;

import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    public static void EW(final UtC utC, final EW ew, final oA.EW ew2) {
        utC.Qz();
        MP.lc(new com.bytedance.sdk.component.dZO.dZO("mrc_report") { // from class: com.bytedance.sdk.openadsdk.rHn.EW.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                if (utC.YeO()) {
                    if (utC.PKB()) {
                        com.bytedance.sdk.openadsdk.core.dms.NP.lc.EW(utC.ltG(), new lc.NP("show_urls", utC));
                    } else {
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC);
                    }
                }
                String EW = WDI.EW(utC);
                JSONObject jSONObject = new JSONObject();
                EW ew3 = ew;
                if (ew3 != null) {
                    try {
                        jSONObject.put("root_view", EW.EW(ew3));
                        oA.EW ew4 = ew2;
                        if (ew4 != null) {
                            int i = ew4.EW;
                            if (i != -1) {
                                jSONObject.put("dynamic_show_type", i);
                            }
                            int i2 = ew2.NP;
                            if (i2 != -1) {
                                jSONObject.put("ad_show_order", i2 + 1);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, EW, "mrc_show", jSONObject);
            }
        });
    }
}
