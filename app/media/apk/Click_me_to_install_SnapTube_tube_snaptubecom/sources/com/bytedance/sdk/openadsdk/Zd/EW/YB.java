package com.bytedance.sdk.openadsdk.Zd.EW;

import android.content.Context;
import com.bytedance.sdk.component.bTk.EW.EW;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.utils.rHn;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB {
    public static final AtomicBoolean EW = new AtomicBoolean(false);

    public static void EW(Context context, boolean z) {
        if (EW.compareAndSet(false, true)) {
            com.bytedance.sdk.component.bTk.EW.NP.EW(new EW.C0113EW().EW(new ypP()).lc(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW.lc()).Zd(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW.oA()).NP(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW.Zd()).EW(com.bytedance.sdk.component.bTk.EW.Zd.NP.EW.EW(20, 20, 172800000L)).EW(z).EW(new dms()).EW(seu.EW).NP(PS.Zd().Wd()).EW(PS.Zd().Jjt()).EW(PS.Zd().XS()).EW(), context);
            EW();
        }
    }

    public static void NP() {
        try {
            com.bytedance.sdk.component.bTk.EW.NP.Zd();
            com.bytedance.sdk.component.bTk.EW.NP.oA();
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("OldAdLogSwitchUtilsForAdn", th.getMessage());
        }
    }

    public static void EW(com.bytedance.sdk.openadsdk.Zd.EW ew) {
        if (com.bytedance.sdk.component.bTk.EW.NP.NP()) {
            EW(PS.EW(), com.bytedance.sdk.openadsdk.multipro.NP.lc());
        }
        com.bytedance.sdk.component.bTk.EW.Zd.EW.EW ew2 = new com.bytedance.sdk.component.bTk.EW.Zd.EW.EW(ew.Zd(), ew);
        ew2.NP(ew.oA() ? (byte) 1 : (byte) 2);
        ew2.EW((byte) 0);
        com.bytedance.sdk.component.bTk.EW.NP.EW(ew2);
    }

    public static void EW(final List<String> list, final int i, final String str) {
        if (list == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.Zd.lc.EW(new com.bytedance.sdk.component.dZO.dZO("track") { // from class: com.bytedance.sdk.openadsdk.Zd.EW.YB.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.bTk.EW.NP.NP()) {
                    YB.EW(PS.EW(), com.bytedance.sdk.openadsdk.multipro.NP.lc());
                }
                com.bytedance.sdk.component.bTk.EW.NP.EW(com.bytedance.sdk.openadsdk.core.ypP.EW(PS.EW()), list, true, i, str);
            }
        });
    }

    public static void EW(String str, boolean z) {
        if (com.bytedance.sdk.component.bTk.EW.NP.NP()) {
            EW(PS.EW(), com.bytedance.sdk.openadsdk.multipro.NP.lc());
        }
        com.bytedance.sdk.component.bTk.EW.NP.EW(str, z);
    }

    public static void EW() {
        com.bytedance.sdk.component.bTk.EW.NP.lc();
    }

    public static void EW(JSONObject jSONObject, boolean z) {
        if (com.bytedance.sdk.component.bTk.EW.NP.NP()) {
            EW(PS.EW(), com.bytedance.sdk.openadsdk.multipro.NP.lc());
        }
        com.bytedance.sdk.component.bTk.EW.Zd.EW.EW ew = new com.bytedance.sdk.component.bTk.EW.Zd.EW.EW(rHn.EW(), jSONObject);
        ew.lc((byte) 0);
        ew.NP(z ? (byte) 2 : (byte) 3);
        ew.EW((byte) 1);
        com.bytedance.sdk.component.bTk.EW.NP.EW(ew);
    }
}
