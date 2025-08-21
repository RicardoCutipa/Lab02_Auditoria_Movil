package com.bytedance.sdk.component.dZO;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class seu implements ThreadFactory {
    public static final String THREAD_GROUP_NAME_PRE = "csj_g_";
    public static final String THREAD_NAME_PRE = "csj_";
    protected final ThreadGroup EW;
    protected final String NP;
    private final AtomicInteger Zd;
    protected int lc;

    public seu(String str) {
        this(5, str);
    }

    public Thread EW(ThreadGroup threadGroup, Runnable runnable, String str) {
        return new Thread(threadGroup, runnable, str);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.EW;
        Thread EW = EW(threadGroup, runnable, this.NP + this.Zd.getAndIncrement());
        EW.isDaemon();
        int i = this.lc;
        if (i > 10 || i <= 0) {
            this.lc = 5;
        }
        return EW;
    }

    public seu(int i, String str) {
        this.Zd = new AtomicInteger(1);
        this.lc = i;
        this.EW = new ThreadGroup(THREAD_GROUP_NAME_PRE.concat(String.valueOf(str)));
        this.NP = THREAD_NAME_PRE.concat(String.valueOf(str));
    }
}
