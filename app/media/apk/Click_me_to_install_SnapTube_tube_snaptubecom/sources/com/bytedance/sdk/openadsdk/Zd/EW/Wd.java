package com.bytedance.sdk.openadsdk.Zd.EW;

import com.bytedance.sdk.openadsdk.utils.MP;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Wd implements com.bytedance.sdk.openadsdk.Wd.lc.NP {
    public static final Wd EW = new Wd();

    private Wd() {
    }

    @Override // com.bytedance.sdk.openadsdk.Wd.lc.NP
    public void EW(com.bytedance.sdk.openadsdk.Wd.NP np) {
        EW(np, false);
    }

    @Override // com.bytedance.sdk.openadsdk.Wd.lc.NP
    public void EW(final com.bytedance.sdk.openadsdk.Wd.NP np, final boolean z) {
        EW(new com.bytedance.sdk.component.dZO.dZO("uploadLogEvent") { // from class: com.bytedance.sdk.openadsdk.Zd.EW.Wd.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.bytedance.sdk.openadsdk.Wd.EW.lc logStats = np.getLogStats();
                    if (logStats == null) {
                        return;
                    }
                    Zd.EW(logStats.EW(), z);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void EW(com.bytedance.sdk.component.dZO.dZO dzo) {
        if (dzo == null) {
            return;
        }
        if (!MP.bTk()) {
            MP.NP(dzo, 5);
        } else {
            dzo.run();
        }
    }
}
