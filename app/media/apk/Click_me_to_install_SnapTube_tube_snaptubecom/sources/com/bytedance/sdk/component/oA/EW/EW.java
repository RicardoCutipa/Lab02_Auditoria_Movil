package com.bytedance.sdk.component.oA.EW;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class EW implements ThreadFactory {
    private final ThreadGroup EW;
    private final AtomicInteger NP = new AtomicInteger(1);

    public EW(String str) {
        this.EW = new ThreadGroup("tt_img_".concat(String.valueOf(str)));
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        ThreadGroup threadGroup = this.EW;
        return new Thread(threadGroup, runnable, "tt_img_" + this.NP.getAndIncrement());
    }
}
