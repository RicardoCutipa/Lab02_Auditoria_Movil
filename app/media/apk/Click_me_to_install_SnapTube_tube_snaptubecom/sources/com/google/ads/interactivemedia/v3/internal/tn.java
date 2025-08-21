package com.google.ads.interactivemedia.v3.internal;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.google.ads.interactivemedia.v3.internal.to;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"HandlerLeak"})
/* loaded from: classes2.dex */
public final class tn<T extends to> extends Handler implements Runnable {
    public final int a;
    private final T b;
    private final long c;
    private tl<T> d;
    private IOException e;
    private int f;
    private volatile Thread g;
    private volatile boolean h;
    private volatile boolean i;
    private final /* synthetic */ tj j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn(tj tjVar, Looper looper, T t, tl<T> tlVar, int i, long j) {
        super(looper);
        this.j = tjVar;
        this.b = t;
        this.d = tlVar;
        this.a = i;
        this.c = j;
    }

    private final void b() {
        this.j.e = null;
    }

    public final void a(int i) throws IOException {
        IOException iOException = this.e;
        if (iOException != null && this.f > i) {
            throw iOException;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i;
        int i2;
        int i3;
        long j;
        long min;
        if (this.i) {
            return;
        }
        int i4 = message.what;
        if (i4 == 0) {
            a();
        } else if (i4 != 4) {
            b();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = elapsedRealtime - this.c;
            if (this.h) {
                this.d.a(this.b, elapsedRealtime, j2, false);
                return;
            }
            int i5 = message.what;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        IOException iOException = (IOException) message.obj;
                        this.e = iOException;
                        int i6 = this.f + 1;
                        this.f = i6;
                        tm a = this.d.a(this.b, elapsedRealtime, j2, iOException, i6);
                        i = a.a;
                        if (i != 3) {
                            i2 = a.a;
                            if (i2 != 2) {
                                i3 = a.a;
                                if (i3 == 1) {
                                    this.f = 1;
                                }
                                j = a.b;
                                if (j != C.TIME_UNSET) {
                                    min = a.b;
                                } else {
                                    min = Math.min((this.f - 1) * 1000, 5000);
                                }
                                a(min);
                                return;
                            }
                            return;
                        }
                        this.j.f = this.e;
                        return;
                    }
                    return;
                }
                try {
                    this.d.a(this.b, elapsedRealtime, j2);
                    return;
                } catch (RuntimeException e) {
                    uk.b("LoadTask", "Unexpected exception handling load completed", e);
                    this.j.f = new tr(e);
                    return;
                }
            }
            this.d.a(this.b, elapsedRealtime, j2, false);
        } else {
            throw ((Error) message.obj);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        try {
            this.g = Thread.currentThread();
            if (!this.h) {
                String simpleName = this.b.getClass().getSimpleName();
                if (simpleName.length() != 0) {
                    str = "load:".concat(simpleName);
                } else {
                    str = new String("load:");
                }
                qi.b(str);
                try {
                    this.b.b();
                    qi.e();
                } catch (Throwable th) {
                    qi.e();
                    throw th;
                }
            }
            if (!this.i) {
                sendEmptyMessage(2);
            }
        } catch (IOException e) {
            if (!this.i) {
                obtainMessage(3, e).sendToTarget();
            }
        } catch (OutOfMemoryError e2) {
            uk.b("LoadTask", "OutOfMemory error loading stream", e2);
            if (!this.i) {
                obtainMessage(3, new tr(e2)).sendToTarget();
            }
        } catch (Error e3) {
            uk.b("LoadTask", "Unexpected error loading stream", e3);
            if (!this.i) {
                obtainMessage(4, e3).sendToTarget();
            }
            throw e3;
        } catch (InterruptedException unused) {
            qi.c(this.h);
            if (!this.i) {
                sendEmptyMessage(2);
            }
        } catch (Exception e4) {
            uk.b("LoadTask", "Unexpected exception loading stream", e4);
            if (!this.i) {
                obtainMessage(3, new tr(e4)).sendToTarget();
            }
        }
    }

    public final void a(long j) {
        tn tnVar;
        tnVar = this.j.e;
        qi.c(tnVar == null);
        this.j.e = this;
        if (j > 0) {
            sendEmptyMessageDelayed(0, j);
        } else {
            a();
        }
    }

    public final void a(boolean z) {
        this.i = z;
        this.e = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            this.h = true;
            this.b.a();
            if (this.g != null) {
                this.g.interrupt();
            }
        }
        if (z) {
            b();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.d.a(this.b, elapsedRealtime, elapsedRealtime - this.c, true);
            this.d = null;
        }
    }

    private final void a() {
        ExecutorService executorService;
        tn tnVar;
        this.e = null;
        executorService = this.j.d;
        tnVar = this.j.e;
        executorService.execute(tnVar);
    }
}
