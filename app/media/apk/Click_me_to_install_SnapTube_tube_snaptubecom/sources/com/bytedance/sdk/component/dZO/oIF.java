package com.bytedance.sdk.component.dZO;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
/* loaded from: classes.dex */
public class oIF<V> extends FutureTask<V> implements Comparable<oIF<V>> {
    private int EW;
    private int NP;

    public oIF(Callable<V> callable, int i, int i2) {
        super(callable);
        this.EW = i == -1 ? 5 : i;
        this.NP = i2;
    }

    @Override // java.lang.Comparable
    /* renamed from: EW */
    public int compareTo(oIF oif) {
        if (EW() < oif.EW()) {
            return 1;
        }
        return EW() > oif.EW() ? -1 : 0;
    }

    public int EW() {
        return this.EW;
    }

    public oIF(Runnable runnable, V v, int i, int i2) {
        super(runnable, v);
        this.EW = i == -1 ? 5 : i;
        this.NP = i2;
    }
}
