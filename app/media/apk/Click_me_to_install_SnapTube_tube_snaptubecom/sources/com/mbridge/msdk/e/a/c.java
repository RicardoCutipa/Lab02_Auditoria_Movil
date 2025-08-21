package com.mbridge.msdk.e.a;

import android.os.Process;
import com.mbridge.msdk.e.a.b;
import java.util.concurrent.BlockingQueue;
/* loaded from: classes2.dex */
public final class c extends Thread {
    private final BlockingQueue<p<?>> a;
    private final BlockingQueue<p<?>> b;
    private final b c;
    private final t d;
    private volatile boolean e = false;
    private final ab f;

    public c(BlockingQueue<p<?>> blockingQueue, BlockingQueue<p<?>> blockingQueue2, b bVar, t tVar) {
        this.a = blockingQueue;
        this.b = blockingQueue2;
        this.c = bVar;
        this.d = tVar;
        this.f = new ab(this, blockingQueue2, tVar);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        this.c.a();
        while (true) {
            try {
                final p<?> take = this.a.take();
                take.b(1);
                if (take.m()) {
                    take.c("cache-discard-canceled");
                } else {
                    b.a a = this.c.a(take.j());
                    if (a == null) {
                        if (!this.f.b(take)) {
                            this.b.put(take);
                        }
                    } else {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (a.a(currentTimeMillis)) {
                            take.a(a);
                            if (!this.f.b(take)) {
                                this.b.put(take);
                            }
                        } else {
                            r<?> a2 = take.a(new m(200, a.a, false, 0L, a.h));
                            s k = take.k();
                            if (k != null && !k.a(a2, take)) {
                                this.c.a(take.j(), true);
                                take.a((b.a) null);
                                if (!this.f.b(take)) {
                                    this.b.put(take);
                                }
                            }
                            if (!a2.a()) {
                                this.c.a(take.j(), true);
                                take.a((b.a) null);
                                if (!this.f.b(take)) {
                                    this.b.put(take);
                                }
                            } else if (a.f < currentTimeMillis) {
                                take.a(a);
                                a2.d = true;
                                if (!this.f.b(take)) {
                                    this.d.a(take, a2, new Runnable() { // from class: com.mbridge.msdk.e.a.c.1
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            try {
                                                c.this.b.put(take);
                                            } catch (InterruptedException unused) {
                                                Thread.currentThread().interrupt();
                                            }
                                        }
                                    });
                                } else {
                                    this.d.a(take, a2);
                                }
                            } else {
                                this.d.a(take, a2);
                            }
                        }
                    }
                }
                take.b(2);
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                aa.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void a() {
        this.e = true;
        interrupt();
    }
}
