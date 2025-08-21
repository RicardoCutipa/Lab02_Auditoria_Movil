package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
public final class cg {
    private final ci a;
    private final ch b;
    private final cq c;
    private int d;
    private Object e;
    private Handler f;
    private int g;
    private long h = C.TIME_UNSET;
    private boolean i = true;
    private boolean j;
    private boolean k;
    private boolean l;

    public cg(ch chVar, ci ciVar, cq cqVar, int i, Handler handler) {
        this.b = chVar;
        this.a = ciVar;
        this.c = cqVar;
        this.f = handler;
        this.g = i;
    }

    public final cq a() {
        return this.c;
    }

    public final ci b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final Object d() {
        return this.e;
    }

    public final Handler e() {
        return this.f;
    }

    public final long f() {
        return this.h;
    }

    public final int g() {
        return this.g;
    }

    public final boolean h() {
        return this.i;
    }

    public final cg i() {
        qi.c(!this.j);
        if (this.h == C.TIME_UNSET) {
            qi.b(this.i);
        }
        this.j = true;
        this.b.a(this);
        return this;
    }

    public final synchronized boolean j() {
        return false;
    }

    public final synchronized boolean k() throws InterruptedException {
        boolean z;
        try {
            qi.c(this.j);
            if (this.f.getLooper().getThread() != Thread.currentThread()) {
                z = true;
            } else {
                z = false;
            }
            qi.c(z);
            while (!this.l) {
                wait();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.k;
    }

    public final cg a(int i) {
        qi.c(!this.j);
        this.d = i;
        return this;
    }

    public final cg a(Object obj) {
        qi.c(!this.j);
        this.e = obj;
        return this;
    }

    public final synchronized void a(boolean z) {
        this.k = z | this.k;
        this.l = true;
        notifyAll();
    }
}
