package com.bytedance.sdk.openadsdk.du;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class NP {
    private dZO NP;
    private int Zd;
    private EW oA;
    private ScheduledExecutorService EW = null;
    private long lc = 0;

    /* loaded from: classes.dex */
    public interface EW {
    }

    public NP(dZO dzo, int i) {
        this.NP = dzo;
        this.Zd = i;
    }

    public void EW(long j) {
        this.lc = j;
    }

    public boolean NP() {
        ScheduledExecutorService scheduledExecutorService = this.EW;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void EW(int i) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.EW = newScheduledThreadPool;
        newScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.NP.1
            @Override // java.lang.Runnable
            public void run() {
                long unused = NP.this.lc;
                if (System.currentTimeMillis() - NP.this.lc > NP.this.Zd) {
                    NP.this.EW.shutdown();
                    if (NP.this.NP != null) {
                        NP.this.NP.NP(0, "Automatic detection of stuck");
                    }
                    if (NP.this.oA != null) {
                        EW unused2 = NP.this.oA;
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void EW() {
        ScheduledExecutorService scheduledExecutorService = this.EW;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
