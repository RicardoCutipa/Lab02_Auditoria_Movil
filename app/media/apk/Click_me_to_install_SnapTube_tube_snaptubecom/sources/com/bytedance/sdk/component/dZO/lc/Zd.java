package com.bytedance.sdk.component.dZO.lc;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class Zd implements ThreadFactory {
    protected final ThreadGroup EW;
    protected final String NP;
    private final AtomicInteger lc = new AtomicInteger(1);

    public Zd(String str) {
        this.EW = new ThreadGroup("pag_g_".concat(String.valueOf(str)));
        this.NP = EW(str);
    }

    public Thread EW(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.EW;
        Thread EW = EW(threadGroup, runnable, this.NP + "_" + this.lc.getAndIncrement());
        EW.isDaemon();
        return EW;
    }

    public static String EW(String str) {
        return "pag_".concat(String.valueOf(str));
    }
}
