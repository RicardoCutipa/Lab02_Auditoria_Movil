package q5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
/* compiled from: AsyncTimeout.java */
/* loaded from: classes.dex */
public class c extends x {

    /* renamed from: h  reason: collision with root package name */
    public static final long f4133h;

    /* renamed from: i  reason: collision with root package name */
    public static final long f4134i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    public static c f4135j;
    public boolean e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public c f4136f;

    /* renamed from: g  reason: collision with root package name */
    public long f4137g;

    /* compiled from: AsyncTimeout.java */
    /* loaded from: classes.dex */
    public static final class a extends Thread {
        public a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
            r1.n();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<q5.c> r0 = q5.c.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                q5.c r1 = q5.c.h()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                q5.c r2 = q5.c.f4135j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                q5.c.f4135j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.n()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: q5.c.a.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f4133h = millis;
        f4134i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @Nullable
    public static c h() {
        c cVar = f4135j.f4136f;
        if (cVar == null) {
            long nanoTime = System.nanoTime();
            c.class.wait(f4133h);
            if (f4135j.f4136f != null || System.nanoTime() - nanoTime < f4134i) {
                return null;
            }
            return f4135j;
        }
        long nanoTime2 = cVar.f4137g - System.nanoTime();
        if (nanoTime2 > 0) {
            long j6 = nanoTime2 / 1000000;
            c.class.wait(j6, (int) (nanoTime2 - (1000000 * j6)));
            return null;
        }
        f4135j.f4136f = cVar.f4136f;
        cVar.f4136f = null;
        return cVar;
    }

    public final void i() {
        c cVar;
        if (!this.e) {
            long j6 = this.f4180c;
            boolean z5 = this.f4178a;
            int i6 = (j6 > 0L ? 1 : (j6 == 0L ? 0 : -1));
            if (i6 == 0 && !z5) {
                return;
            }
            this.e = true;
            synchronized (c.class) {
                if (f4135j == null) {
                    f4135j = new c();
                    new a().start();
                }
                long nanoTime = System.nanoTime();
                if (i6 != 0 && z5) {
                    this.f4137g = Math.min(j6, c() - nanoTime) + nanoTime;
                } else if (i6 != 0) {
                    this.f4137g = j6 + nanoTime;
                } else if (z5) {
                    this.f4137g = c();
                } else {
                    throw new AssertionError();
                }
                long j7 = this.f4137g - nanoTime;
                c cVar2 = f4135j;
                while (true) {
                    cVar = cVar2.f4136f;
                    if (cVar == null || j7 < cVar.f4137g - nanoTime) {
                        break;
                    }
                    cVar2 = cVar;
                }
                this.f4136f = cVar;
                cVar2.f4136f = this;
                if (cVar2 == f4135j) {
                    c.class.notify();
                }
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final IOException j(IOException iOException) {
        if (!l()) {
            return iOException;
        }
        return m(iOException);
    }

    public final void k(boolean z5) {
        if (l() && z5) {
            throw m(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        r2.f4136f = r4.f4136f;
        r4.f4136f = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l() {
        /*
            r4 = this;
            boolean r0 = r4.e
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r4.e = r1
            java.lang.Class<q5.c> r0 = q5.c.class
            monitor-enter(r0)
            q5.c r2 = q5.c.f4135j     // Catch: java.lang.Throwable -> L21
        Ld:
            if (r2 == 0) goto L1e
            q5.c r3 = r2.f4136f     // Catch: java.lang.Throwable -> L21
            if (r3 != r4) goto L1c
            q5.c r3 = r4.f4136f     // Catch: java.lang.Throwable -> L21
            r2.f4136f = r3     // Catch: java.lang.Throwable -> L21
            r2 = 0
            r4.f4136f = r2     // Catch: java.lang.Throwable -> L21
            monitor-exit(r0)
            goto L20
        L1c:
            r2 = r3
            goto Ld
        L1e:
            r1 = 1
            monitor-exit(r0)
        L20:
            return r1
        L21:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.c.l():boolean");
    }

    public IOException m(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void n() {
    }
}
