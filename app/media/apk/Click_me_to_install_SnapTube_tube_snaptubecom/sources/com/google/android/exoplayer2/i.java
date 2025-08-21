package com.google.android.exoplayer2;

import android.os.Handler;
import java.util.concurrent.TimeoutException;
import o.ju;
import o.ut0;
/* loaded from: classes2.dex */
public final class i {
    public final b a;
    public final a b;
    public final k c;
    public int d;
    public Object e;
    public Handler f;
    public int g;
    public long h = com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET;
    public boolean i = true;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ut0 n;

    /* loaded from: classes2.dex */
    public interface a {
        void c(i iVar);
    }

    /* loaded from: classes2.dex */
    public interface b {
        void handleMessage(int i, Object obj);
    }

    public i(a aVar, b bVar, k kVar, int i, Handler handler) {
        this.b = aVar;
        this.a = bVar;
        this.c = kVar;
        this.f = handler;
        this.g = i;
    }

    public synchronized boolean a(long j) {
        boolean z;
        boolean z2;
        try {
            ju.g(this.j);
            if (this.f.getLooper().getThread() != Thread.currentThread()) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            long elapsedRealtime = this.n.elapsedRealtime() + j;
            while (true) {
                z2 = this.l;
                if (z2 || j <= 0) {
                    break;
                }
                wait(j);
                j = elapsedRealtime - this.n.elapsedRealtime();
            }
            if (z2) {
            } else {
                throw new TimeoutException("Message delivery timed out.");
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.k;
    }

    public boolean b() {
        return this.i;
    }

    public Handler c() {
        return this.f;
    }

    public Object d() {
        return this.e;
    }

    public long e() {
        return this.h;
    }

    public b f() {
        return this.a;
    }

    public k g() {
        return this.c;
    }

    public int h() {
        return this.d;
    }

    public int i() {
        return this.g;
    }

    public synchronized boolean j() {
        return this.m;
    }

    public synchronized void k(boolean z) {
        this.k = z | this.k;
        this.l = true;
        notifyAll();
    }

    public i l() {
        ju.g(!this.j);
        if (this.h == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) {
            ju.a(this.i);
        }
        this.j = true;
        this.b.c(this);
        return this;
    }

    public i m(ut0 ut0Var) {
        this.n = ut0Var;
        return this;
    }

    public i n(Object obj) {
        ju.g(!this.j);
        this.e = obj;
        return this;
    }

    public i o(int i) {
        ju.g(!this.j);
        this.d = i;
        return this;
    }
}
