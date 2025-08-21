package com.bytedance.sdk.component.NP.EW.EW.EW;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class oA extends com.bytedance.sdk.component.NP.EW.Zd {
    private ExecutorService EW;
    private List<com.bytedance.sdk.component.NP.EW.NP> NP = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.NP.EW.NP> lc = new CopyOnWriteArrayList();
    private AtomicInteger Zd = new AtomicInteger(64);

    public oA() {
        if (this.EW == null) {
            this.EW = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.NP.EW.EW.EW.oA.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    return new Thread(runnable, "systemHttp Dispatcher");
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public void EW(int i) {
        this.Zd.set(i);
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public ExecutorService NP() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public List<com.bytedance.sdk.component.NP.EW.NP> Zd() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public List<com.bytedance.sdk.component.NP.EW.NP> lc() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Zd
    public int EW() {
        return this.Zd.get();
    }
}
