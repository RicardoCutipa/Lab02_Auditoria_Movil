package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import o.ga4;
import o.h54;
import o.ju;
import o.n68;
import o.ni8;
/* loaded from: classes2.dex */
public final class Loader implements h54 {
    public static final c d = g(false, C.TIME_UNSET);
    public static final c e = g(true, C.TIME_UNSET);
    public static final c f = new c(2, C.TIME_UNSET);
    public static final c g = new c(3, C.TIME_UNSET);
    public final ExecutorService a;
    public d b;
    public IOException c;

    /* loaded from: classes2.dex */
    public static final class UnexpectedLoaderException extends IOException {
        public UnexpectedLoaderException(Throwable th) {
            super("Unexpected " + th.getClass().getSimpleName() + ": " + th.getMessage(), th);
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void b(e eVar, long j, long j2, boolean z);

        void e(e eVar, long j, long j2);

        c i(e eVar, long j, long j2, IOException iOException, int i);
    }

    /* loaded from: classes2.dex */
    public static final class c {
        public final int a;
        public final long b;

        public boolean c() {
            int i = this.a;
            if (i == 0 || i == 1) {
                return true;
            }
            return false;
        }

        public c(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    /* loaded from: classes2.dex */
    public final class d extends Handler implements Runnable {
        public final int a;
        public final e b;
        public final long c;
        public b d;
        public IOException e;
        public int f;
        public Thread g;
        public boolean h;
        public volatile boolean i;

        public d(Looper looper, e eVar, b bVar, int i, long j) {
            super(looper);
            this.b = eVar;
            this.d = bVar;
            this.a = i;
            this.c = j;
        }

        public void a(boolean z) {
            this.i = z;
            this.e = null;
            if (hasMessages(0)) {
                this.h = true;
                removeMessages(0);
                if (!z) {
                    sendEmptyMessage(1);
                }
            } else {
                synchronized (this) {
                    try {
                        this.h = true;
                        this.b.cancelLoad();
                        Thread thread = this.g;
                        if (thread != null) {
                            thread.interrupt();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (z) {
                c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ((b) ju.e(this.d)).b(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
                this.d = null;
            }
        }

        public final void b() {
            this.e = null;
            Loader.this.a.execute((Runnable) ju.e(Loader.this.b));
        }

        public final void c() {
            Loader.this.b = null;
        }

        public final long d() {
            return Math.min((this.f - 1) * 1000, 5000);
        }

        public void e(int i) {
            IOException iOException = this.e;
            if (iOException != null && this.f > i) {
                throw iOException;
            }
        }

        public void f(long j) {
            boolean z;
            if (Loader.this.b == null) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            Loader.this.b = this;
            if (j > 0) {
                sendEmptyMessageDelayed(0, j);
            } else {
                b();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            long d;
            if (this.i) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                b();
            } else if (i != 3) {
                c();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j = elapsedRealtime - this.c;
                b bVar = (b) ju.e(this.d);
                if (this.h) {
                    bVar.b(this.b, elapsedRealtime, j, false);
                    return;
                }
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        IOException iOException = (IOException) message.obj;
                        this.e = iOException;
                        int i3 = this.f + 1;
                        this.f = i3;
                        c i4 = bVar.i(this.b, elapsedRealtime, j, iOException, i3);
                        if (i4.a == 3) {
                            Loader.this.c = this.e;
                            return;
                        } else if (i4.a != 2) {
                            if (i4.a == 1) {
                                this.f = 1;
                            }
                            if (i4.b != C.TIME_UNSET) {
                                d = i4.b;
                            } else {
                                d = d();
                            }
                            f(d);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                try {
                    bVar.e(this.b, elapsedRealtime, j);
                } catch (RuntimeException e) {
                    ga4.d("LoadTask", "Unexpected exception handling load completed", e);
                    Loader.this.c = new UnexpectedLoaderException(e);
                }
            } else {
                throw ((Error) message.obj);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            try {
                synchronized (this) {
                    z = !this.h;
                    this.g = Thread.currentThread();
                }
                if (z) {
                    n68.a("load:" + this.b.getClass().getSimpleName());
                    try {
                        this.b.load();
                        n68.c();
                    } catch (Throwable th) {
                        n68.c();
                        throw th;
                    }
                }
                synchronized (this) {
                    this.g = null;
                    Thread.interrupted();
                }
                if (!this.i) {
                    sendEmptyMessage(1);
                }
            } catch (IOException e) {
                if (!this.i) {
                    obtainMessage(2, e).sendToTarget();
                }
            } catch (OutOfMemoryError e2) {
                ga4.d("LoadTask", "OutOfMemory error loading stream", e2);
                if (!this.i) {
                    obtainMessage(2, new UnexpectedLoaderException(e2)).sendToTarget();
                }
            } catch (Error e3) {
                ga4.d("LoadTask", "Unexpected error loading stream", e3);
                if (!this.i) {
                    obtainMessage(3, e3).sendToTarget();
                }
                throw e3;
            } catch (InterruptedException unused) {
                ju.g(this.h);
                if (!this.i) {
                    sendEmptyMessage(1);
                }
            } catch (Exception e4) {
                ga4.d("LoadTask", "Unexpected exception loading stream", e4);
                if (!this.i) {
                    obtainMessage(2, new UnexpectedLoaderException(e4)).sendToTarget();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface e {
        void cancelLoad();

        void load();
    }

    /* loaded from: classes2.dex */
    public interface f {
        void onLoaderReleased();
    }

    /* loaded from: classes2.dex */
    public static final class g implements Runnable {
        public final f a;

        public g(f fVar) {
            this.a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onLoaderReleased();
        }
    }

    public Loader(String str) {
        this.a = ni8.t0(str);
    }

    public static c g(boolean z, long j) {
        return new c(z ? 1 : 0, j);
    }

    public void e() {
        ((d) ju.i(this.b)).a(false);
    }

    public void f() {
        this.c = null;
    }

    public boolean h() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public void j(int i) {
        IOException iOException = this.c;
        if (iOException == null) {
            d dVar = this.b;
            if (dVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = dVar.a;
                }
                dVar.e(i);
                return;
            }
            return;
        }
        throw iOException;
    }

    public void k() {
        l(null);
    }

    public void l(f fVar) {
        d dVar = this.b;
        if (dVar != null) {
            dVar.a(true);
        }
        if (fVar != null) {
            this.a.execute(new g(fVar));
        }
        this.a.shutdown();
    }

    public long m(e eVar, b bVar, int i) {
        this.c = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new d((Looper) ju.i(Looper.myLooper()), eVar, bVar, i, elapsedRealtime).f(0L);
        return elapsedRealtime;
    }

    @Override // o.h54
    public void maybeThrowError() {
        j(Integer.MIN_VALUE);
    }
}
