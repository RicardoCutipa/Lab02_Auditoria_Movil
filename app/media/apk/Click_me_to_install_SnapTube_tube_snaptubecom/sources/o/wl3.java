package o;

import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
/* loaded from: classes5.dex */
public final class wl3 implements bi7 {
    public final ud0 a;
    public final Inflater b;
    public int c;
    public boolean d;

    public wl3(ud0 ud0Var, Inflater inflater) {
        cr3.f(ud0Var, "source");
        cr3.f(inflater, "inflater");
        this.a = ud0Var;
        this.b = inflater;
    }

    public final long a(qd0 qd0Var, long j) {
        boolean z;
        cr3.f(qd0Var, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!this.d) {
                if (i == 0) {
                    return 0L;
                }
                try {
                    k17 Y = qd0Var.Y(1);
                    int min = (int) Math.min(j, 8192 - Y.c);
                    b();
                    int inflate = this.b.inflate(Y.a, Y.c, min);
                    c();
                    if (inflate > 0) {
                        Y.c += inflate;
                        long j2 = inflate;
                        qd0Var.w(qd0Var.x() + j2);
                        return j2;
                    }
                    if (Y.b == Y.c) {
                        qd0Var.a = Y.b();
                        p17.b(Y);
                    }
                    return 0L;
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    public final boolean b() {
        if (!this.b.needsInput()) {
            return false;
        }
        if (this.a.exhausted()) {
            return true;
        }
        k17 k17Var = this.a.A().a;
        cr3.c(k17Var);
        int i = k17Var.c;
        int i2 = k17Var.b;
        int i3 = i - i2;
        this.c = i3;
        this.b.setInput(k17Var.a, i2, i3);
        return false;
    }

    public final void c() {
        int i = this.c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.b.getRemaining();
        this.c -= remaining;
        this.a.skip(remaining);
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // o.bi7
    public long read(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        do {
            long a = a(qd0Var, j);
            if (a > 0) {
                return a;
            }
            if (this.b.finished() || this.b.needsDictionary()) {
                return -1L;
            }
        } while (!this.a.exhausted());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // o.bi7
    public l38 timeout() {
        return this.a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public wl3(bi7 bi7Var, Inflater inflater) {
        this(se5.d(bi7Var), inflater);
        cr3.f(bi7Var, "source");
        cr3.f(inflater, "inflater");
    }
}
