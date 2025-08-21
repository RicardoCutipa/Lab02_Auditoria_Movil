package com.bytedance.sdk.component.dZO.EW;

import com.bytedance.sdk.component.dZO.EW.lc;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes.dex */
public class Zd<T extends lc> {
    private int EW;
    private BlockingQueue<T> NP = new LinkedBlockingQueue();

    private Zd(int i) {
        this.EW = i;
    }

    public static Zd EW(int i) {
        return new Zd(i);
    }

    public T EW() {
        return this.NP.poll();
    }

    public boolean EW(T t) {
        if (t == null) {
            return false;
        }
        t.EW();
        if (this.NP.size() >= this.EW) {
            return false;
        }
        return this.NP.offer(t);
    }
}
