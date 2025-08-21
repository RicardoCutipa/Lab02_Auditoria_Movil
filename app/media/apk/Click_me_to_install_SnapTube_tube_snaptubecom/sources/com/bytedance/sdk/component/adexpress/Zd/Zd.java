package com.bytedance.sdk.component.adexpress.Zd;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class Zd {
    public static void EW(com.bytedance.sdk.component.dZO.dZO dzo, int i) {
        if (dzo == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
        ExecutorService Wd = lc != null ? lc.Wd() : null;
        if (Wd != null) {
            dzo.setPriority(i);
            Wd.execute(dzo);
            return;
        }
        com.bytedance.sdk.component.dZO.bTk.EW(dzo, i);
    }

    public static void NP(com.bytedance.sdk.component.dZO.dZO dzo, int i) {
        ExecutorService executorService;
        if (dzo == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
        if (lc != null) {
            executorService = lc.dms();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            dzo.setPriority(i);
            executorService.execute(dzo);
            return;
        }
        com.bytedance.sdk.component.dZO.bTk.EW(dzo);
    }

    public static ScheduledFuture EW(Runnable runnable, long j, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.dZO.bTk.bTk().schedule(runnable, j, timeUnit);
    }
}
