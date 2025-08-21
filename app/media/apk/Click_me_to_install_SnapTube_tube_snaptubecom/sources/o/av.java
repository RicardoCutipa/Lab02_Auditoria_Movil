package o;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes5.dex */
public class av extends l38 {
    public static final a i = new a(null);
    public static final long j;
    public static final long k;
    public static av l;
    public boolean f;
    public av g;
    public long h;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final av c() {
            av avVar = av.l;
            cr3.c(avVar);
            av avVar2 = avVar.g;
            if (avVar2 != null) {
                long w = avVar2.w(System.nanoTime());
                if (w <= 0) {
                    av avVar3 = av.l;
                    cr3.c(avVar3);
                    avVar3.g = avVar2.g;
                    avVar2.g = null;
                    return avVar2;
                }
                long j = w / 1000000;
                av.class.wait(j, (int) (w - (1000000 * j)));
                return null;
            }
            long nanoTime = System.nanoTime();
            av.class.wait(av.j);
            av avVar4 = av.l;
            cr3.c(avVar4);
            if (avVar4.g == null && System.nanoTime() - nanoTime >= av.k) {
                return av.l;
            }
            return null;
        }

        public final boolean d(av avVar) {
            synchronized (av.class) {
                if (avVar.f) {
                    avVar.f = false;
                    for (av avVar2 = av.l; avVar2 != null; avVar2 = avVar2.g) {
                        if (avVar2.g == avVar) {
                            avVar2.g = avVar.g;
                            avVar.g = null;
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
        }

        public final void e(av avVar, long j, boolean z) {
            synchronized (av.class) {
                try {
                    if (!avVar.f) {
                        avVar.f = true;
                        if (av.l == null) {
                            av.l = new av();
                            new b().start();
                        }
                        long nanoTime = System.nanoTime();
                        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i != 0 && z) {
                            avVar.h = Math.min(j, avVar.c() - nanoTime) + nanoTime;
                        } else if (i != 0) {
                            avVar.h = j + nanoTime;
                        } else if (z) {
                            avVar.h = avVar.c();
                        } else {
                            throw new AssertionError();
                        }
                        long w = avVar.w(nanoTime);
                        av avVar2 = av.l;
                        cr3.c(avVar2);
                        while (avVar2.g != null) {
                            av avVar3 = avVar2.g;
                            cr3.c(avVar3);
                            if (w < avVar3.w(nanoTime)) {
                                break;
                            }
                            avVar2 = avVar2.g;
                            cr3.c(avVar2);
                        }
                        avVar.g = avVar2.g;
                        avVar2.g = avVar;
                        if (avVar2 == av.l) {
                            av.class.notify();
                        }
                        dd8 dd8Var = dd8.a;
                    } else {
                        throw new IllegalStateException("Unbalanced enter/exit".toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            av c;
            while (true) {
                try {
                    synchronized (av.class) {
                        c = av.i.c();
                        if (c == av.l) {
                            av.l = null;
                            return;
                        }
                        dd8 dd8Var = dd8.a;
                    }
                    if (c != null) {
                        c.z();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements zc7 {
        public final /* synthetic */ zc7 b;

        public c(zc7 zc7Var) {
            this.b = zc7Var;
        }

        @Override // o.zc7
        /* renamed from: a */
        public av timeout() {
            return av.this;
        }

        @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            av avVar = av.this;
            zc7 zc7Var = this.b;
            avVar.t();
            try {
                zc7Var.close();
                dd8 dd8Var = dd8.a;
                if (!avVar.u()) {
                    return;
                }
                throw avVar.n(null);
            } catch (IOException e) {
                if (!avVar.u()) {
                    throw e;
                }
                throw avVar.n(e);
            } finally {
                avVar.u();
            }
        }

        @Override // o.zc7, java.io.Flushable
        public void flush() {
            av avVar = av.this;
            zc7 zc7Var = this.b;
            avVar.t();
            try {
                zc7Var.flush();
                dd8 dd8Var = dd8.a;
                if (!avVar.u()) {
                    return;
                }
                throw avVar.n(null);
            } catch (IOException e) {
                if (!avVar.u()) {
                    throw e;
                }
                throw avVar.n(e);
            } finally {
                avVar.u();
            }
        }

        @Override // o.zc7
        public void s(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "source");
            qe9.b(qd0Var.x(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j > 0) {
                    k17 k17Var = qd0Var.a;
                    cr3.c(k17Var);
                    while (true) {
                        if (j2 >= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                            break;
                        }
                        j2 += k17Var.c - k17Var.b;
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        } else {
                            k17Var = k17Var.f;
                            cr3.c(k17Var);
                        }
                    }
                    av avVar = av.this;
                    zc7 zc7Var = this.b;
                    avVar.t();
                    try {
                        zc7Var.s(qd0Var, j2);
                        dd8 dd8Var = dd8.a;
                        if (!avVar.u()) {
                            j -= j2;
                        } else {
                            throw avVar.n(null);
                        }
                    } catch (IOException e) {
                        if (!avVar.u()) {
                            throw e;
                        }
                        throw avVar.n(e);
                    } finally {
                        avVar.u();
                    }
                } else {
                    return;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.b + ')';
        }
    }

    /* loaded from: classes5.dex */
    public static final class d implements bi7 {
        public final /* synthetic */ bi7 b;

        public d(bi7 bi7Var) {
            this.b = bi7Var;
        }

        @Override // o.bi7
        /* renamed from: a */
        public av timeout() {
            return av.this;
        }

        @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            av avVar = av.this;
            bi7 bi7Var = this.b;
            avVar.t();
            try {
                bi7Var.close();
                dd8 dd8Var = dd8.a;
                if (!avVar.u()) {
                    return;
                }
                throw avVar.n(null);
            } catch (IOException e) {
                if (!avVar.u()) {
                    throw e;
                }
                throw avVar.n(e);
            } finally {
                avVar.u();
            }
        }

        @Override // o.bi7
        public long read(qd0 qd0Var, long j) {
            cr3.f(qd0Var, "sink");
            av avVar = av.this;
            bi7 bi7Var = this.b;
            avVar.t();
            try {
                long read = bi7Var.read(qd0Var, j);
                if (!avVar.u()) {
                    return read;
                }
                throw avVar.n(null);
            } catch (IOException e) {
                if (!avVar.u()) {
                    throw e;
                }
                throw avVar.n(e);
            } finally {
                avVar.u();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.b + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        j = millis;
        k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final IOException n(IOException iOException) {
        return v(iOException);
    }

    public final void t() {
        long h = h();
        boolean e = e();
        if (h != 0 || e) {
            i.e(this, h, e);
        }
    }

    public final boolean u() {
        return i.d(this);
    }

    public IOException v(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(PubnativeInsightCrashModel.ERROR_TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final long w(long j2) {
        return this.h - j2;
    }

    public final zc7 x(zc7 zc7Var) {
        cr3.f(zc7Var, "sink");
        return new c(zc7Var);
    }

    public final bi7 y(bi7 bi7Var) {
        cr3.f(bi7Var, "source");
        return new d(bi7Var);
    }

    public void z() {
    }
}
