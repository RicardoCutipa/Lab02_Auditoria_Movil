package o;

import java.util.zip.Deflater;
/* loaded from: classes5.dex */
public final class vi1 implements zc7 {
    public final td0 a;
    public final Deflater b;
    public boolean c;

    public vi1(td0 td0Var, Deflater deflater) {
        cr3.f(td0Var, "sink");
        cr3.f(deflater, "deflater");
        this.a = td0Var;
        this.b = deflater;
    }

    public final void a(boolean z) {
        k17 Y;
        int deflate;
        qd0 A = this.a.A();
        while (true) {
            Y = A.Y(1);
            if (z) {
                Deflater deflater = this.b;
                byte[] bArr = Y.a;
                int i = Y.c;
                deflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.b;
                byte[] bArr2 = Y.a;
                int i2 = Y.c;
                deflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (deflate > 0) {
                Y.c += deflate;
                A.w(A.x() + deflate);
                this.a.emitCompleteSegments();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (Y.b == Y.c) {
            A.a = Y.b();
            p17.b(Y);
        }
    }

    public final void b() {
        this.b.finish();
        a(false);
    }

    @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        try {
            b();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.c = true;
        if (th == null) {
            return;
        }
        throw th;
    }

    @Override // o.zc7, java.io.Flushable
    public void flush() {
        a(true);
        this.a.flush();
    }

    @Override // o.zc7
    public void s(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "source");
        qe9.b(qd0Var.x(), 0L, j);
        while (j > 0) {
            k17 k17Var = qd0Var.a;
            cr3.c(k17Var);
            int min = (int) Math.min(j, k17Var.c - k17Var.b);
            this.b.setInput(k17Var.a, k17Var.b, min);
            a(false);
            long j2 = min;
            qd0Var.w(qd0Var.x() - j2);
            int i = k17Var.b + min;
            k17Var.b = i;
            if (i == k17Var.c) {
                qd0Var.a = k17Var.b();
                p17.b(k17Var);
            }
            j -= j2;
        }
    }

    @Override // o.zc7
    public l38 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public vi1(zc7 zc7Var, Deflater deflater) {
        this(se5.c(zc7Var), deflater);
        cr3.f(zc7Var, "sink");
        cr3.f(deflater, "deflater");
    }
}
