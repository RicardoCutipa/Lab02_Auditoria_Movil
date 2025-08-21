package com.pgl.ssdk;

import com.pgl.ssdk.y0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes3.dex */
public class z0<T extends y0> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    private z0(int i) {
        this.a = i;
    }

    public static z0 a(int i) {
        return new z0(i);
    }

    public T a() {
        return this.b.poll();
    }
}
