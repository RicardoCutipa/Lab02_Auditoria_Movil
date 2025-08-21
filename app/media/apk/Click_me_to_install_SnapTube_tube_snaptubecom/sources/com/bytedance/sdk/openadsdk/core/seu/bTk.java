package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.MP;
/* loaded from: classes.dex */
public class bTk extends com.bytedance.sdk.component.adexpress.dynamic.EW.EW {
    private final com.bytedance.sdk.component.adexpress.NP.dms EW;
    private com.bytedance.sdk.component.adexpress.NP.oIF NP;
    private final Runnable Zd;
    private final com.bytedance.sdk.component.dZO.dZO lc;

    public bTk(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.oA.dZO dzo, com.bytedance.sdk.component.adexpress.NP.dms dmsVar, com.bytedance.sdk.component.adexpress.dynamic.bTk.EW ew) {
        super(context, themeStatusBroadcastReceiver, z, dzo, dmsVar, ew);
        this.lc = new com.bytedance.sdk.component.dZO.dZO("dynamic_render_template") { // from class: com.bytedance.sdk.openadsdk.core.seu.bTk.1
            @Override // java.lang.Runnable
            public void run() {
                bTk.this.EW.lc();
                com.bytedance.sdk.openadsdk.core.Wd.lc().post(bTk.this.Zd);
            }
        };
        this.Zd = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.seu.bTk.2
            @Override // java.lang.Runnable
            public void run() {
                if (bTk.this.NP != null) {
                    bTk btk = bTk.this;
                    bTk.super.EW(btk.NP);
                }
            }
        };
        this.EW = dmsVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EW.EW
    public void NP() {
        super.NP();
        com.bytedance.sdk.openadsdk.core.Wd.lc().removeCallbacks(this.Zd);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.EW.EW, com.bytedance.sdk.component.adexpress.NP.Zd
    public void EW(com.bytedance.sdk.component.adexpress.NP.oIF oif) {
        this.NP = oif;
        MP.NP(this.lc);
    }
}
