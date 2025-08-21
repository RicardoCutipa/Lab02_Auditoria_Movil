package o;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import o.b63;
import okhttp3.internal.http2.ErrorCode;
/* loaded from: classes5.dex */
public final class p63 implements Closeable {
    public static final a g = new a(null);
    public static final Logger h = Logger.getLogger(k63.class.getName());
    public final td0 a;
    public final boolean b;
    public final qd0 c;
    public int d;
    public boolean e;
    public final b63.b f;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public p63(td0 td0Var, boolean z) {
        cr3.f(td0Var, "sink");
        this.a = td0Var;
        this.b = z;
        qd0 qd0Var = new qd0();
        this.c = qd0Var;
        this.d = 16384;
        this.f = new b63.b(0, false, qd0Var, 3, null);
    }

    public final synchronized void a(p57 p57Var) {
        try {
            cr3.f(p57Var, "peerSettings");
            if (!this.e) {
                this.d = p57Var.e(this.d);
                if (p57Var.b() != -1) {
                    this.f.e(p57Var.b());
                }
                f(0, 0, 4, 1);
                this.a.flush();
            } else {
                throw new IOException(MetricTracker.Action.CLOSED);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            if (!this.e) {
                if (!this.b) {
                    return;
                }
                Logger logger = h;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(si8.t(cr3.o(">> CONNECTION ", k63.b.hex()), new Object[0]));
                }
                this.a.p0(k63.b);
                this.a.flush();
                return;
            }
            throw new IOException(MetricTracker.Action.CLOSED);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(boolean z, int i, qd0 qd0Var, int i2) {
        if (!this.e) {
            d(i, z ? 1 : 0, qd0Var, i2);
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.e = true;
        this.a.close();
    }

    public final void d(int i, int i2, qd0 qd0Var, int i3) {
        f(i, i3, 0, i2);
        if (i3 > 0) {
            td0 td0Var = this.a;
            cr3.c(qd0Var);
            td0Var.s(qd0Var, i3);
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        Logger logger = h;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(k63.a.c(false, i, i2, i3, i4));
        }
        if (i2 <= this.d) {
            if ((Integer.MIN_VALUE & i) == 0) {
                si8.c0(this.a, i2);
                this.a.writeByte(i3 & 255);
                this.a.writeByte(i4 & 255);
                this.a.writeInt(i & Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException(cr3.o("reserved bit set: ", Integer.valueOf(i)).toString());
        }
        throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.d + ": " + i2).toString());
    }

    public final synchronized void flush() {
        if (!this.e) {
            this.a.flush();
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    public final synchronized void g(int i, ErrorCode errorCode, byte[] bArr) {
        try {
            cr3.f(errorCode, "errorCode");
            cr3.f(bArr, "debugData");
            if (!this.e) {
                if (errorCode.getHttpCode() != -1) {
                    boolean z = false;
                    f(0, bArr.length + 8, 7, 0);
                    this.a.writeInt(i);
                    this.a.writeInt(errorCode.getHttpCode());
                    if (bArr.length == 0) {
                        z = true;
                    }
                    if (!z) {
                        this.a.write(bArr);
                    }
                    this.a.flush();
                } else {
                    throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
                }
            } else {
                throw new IOException(MetricTracker.Action.CLOSED);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(boolean z, int i, List list) {
        int i2;
        cr3.f(list, "headerBlock");
        if (!this.e) {
            this.f.g(list);
            long x = this.c.x();
            long min = Math.min(this.d, x);
            int i3 = (x > min ? 1 : (x == min ? 0 : -1));
            if (i3 == 0) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            if (z) {
                i2 |= 1;
            }
            f(i, (int) min, 1, i2);
            this.a.s(this.c, min);
            if (i3 > 0) {
                v(i, x - min);
            }
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    public final int l() {
        return this.d;
    }

    public final synchronized void m(boolean z, int i, int i2) {
        if (!this.e) {
            f(0, 8, 6, z ? 1 : 0);
            this.a.writeInt(i);
            this.a.writeInt(i2);
            this.a.flush();
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    public final synchronized void o(int i, int i2, List list) {
        int i3;
        cr3.f(list, "requestHeaders");
        if (!this.e) {
            this.f.g(list);
            long x = this.c.x();
            int min = (int) Math.min(this.d - 4, x);
            int i4 = min + 4;
            long j = min;
            int i5 = (x > j ? 1 : (x == j ? 0 : -1));
            if (i5 == 0) {
                i3 = 4;
            } else {
                i3 = 0;
            }
            f(i, i4, 5, i3);
            this.a.writeInt(i2 & Integer.MAX_VALUE);
            this.a.s(this.c, j);
            if (i5 > 0) {
                v(i, x - j);
            }
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    public final synchronized void r(int i, ErrorCode errorCode) {
        cr3.f(errorCode, "errorCode");
        if (!this.e) {
            if (errorCode.getHttpCode() != -1) {
                f(i, 4, 3, 0);
                this.a.writeInt(errorCode.getHttpCode());
                this.a.flush();
            } else {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    public final synchronized void t(p57 p57Var) {
        int i;
        try {
            cr3.f(p57Var, "settings");
            if (!this.e) {
                int i2 = 0;
                f(0, p57Var.i() * 6, 4, 0);
                while (i2 < 10) {
                    int i3 = i2 + 1;
                    if (p57Var.f(i2)) {
                        if (i2 != 4) {
                            if (i2 != 7) {
                                i = i2;
                            } else {
                                i = 4;
                            }
                        } else {
                            i = 3;
                        }
                        this.a.writeShort(i);
                        this.a.writeInt(p57Var.a(i2));
                    }
                    i2 = i3;
                }
                this.a.flush();
            } else {
                throw new IOException(MetricTracker.Action.CLOSED);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void u(int i, long j) {
        if (!this.e) {
            if (j != 0 && j <= 2147483647L) {
                f(i, 4, 8, 0);
                this.a.writeInt((int) j);
                this.a.flush();
            } else {
                throw new IllegalArgumentException(cr3.o("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: ", Long.valueOf(j)).toString());
            }
        } else {
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    public final void v(int i, long j) {
        int i2;
        while (j > 0) {
            long min = Math.min(this.d, j);
            j -= min;
            int i3 = (int) min;
            if (j == 0) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            f(i, i3, 9, i2);
            this.a.s(this.c, min);
        }
    }
}
