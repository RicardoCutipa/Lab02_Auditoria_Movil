package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import java.util.LinkedList;
import java.util.Queue;
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;
    private long NP;
    private final Queue<Long> Zd = new LinkedList();
    private long lc;

    private EW() {
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public boolean NP() {
        synchronized (EW.class) {
            try {
                if (this.NP > 0 && this.lc > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (this.Zd.size() >= this.NP) {
                        while (this.Zd.size() > this.NP) {
                            this.Zd.poll();
                        }
                        if (Math.abs(currentTimeMillis - this.Zd.peek().longValue()) <= this.lc) {
                            return true;
                        }
                        this.Zd.poll();
                        this.Zd.offer(Long.valueOf(currentTimeMillis));
                    } else {
                        this.Zd.offer(Long.valueOf(currentTimeMillis));
                    }
                    return false;
                }
                return false;
            } finally {
            }
        }
    }

    public void EW(long j, long j2) {
        synchronized (EW.class) {
            try {
                if (this.NP == j) {
                    if (this.lc != j2) {
                    }
                }
                this.NP = j;
                this.lc = j2;
                this.Zd.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
