package o;

import java.util.zip.CRC32;
import java.util.zip.Deflater;
/* loaded from: classes5.dex */
public final class z03 implements zc7 {
    public final mc6 a;
    public final Deflater b;
    public final vi1 c;
    public boolean d;
    public final CRC32 e;

    public z03(zc7 zc7Var) {
        cr3.f(zc7Var, "sink");
        mc6 mc6Var = new mc6(zc7Var);
        this.a = mc6Var;
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        this.c = new vi1((td0) mc6Var, deflater);
        this.e = new CRC32();
        qd0 qd0Var = mc6Var.b;
        qd0Var.writeShort(8075);
        qd0Var.writeByte(8);
        qd0Var.writeByte(0);
        qd0Var.writeInt(0);
        qd0Var.writeByte(0);
        qd0Var.writeByte(0);
    }

    public final void a(qd0 qd0Var, long j) {
        k17 k17Var = qd0Var.a;
        cr3.c(k17Var);
        while (j > 0) {
            int min = (int) Math.min(j, k17Var.c - k17Var.b);
            this.e.update(k17Var.a, k17Var.b, min);
            j -= min;
            k17Var = k17Var.f;
            cr3.c(k17Var);
        }
    }

    public final void b() {
        this.a.writeIntLe((int) this.e.getValue());
        this.a.writeIntLe((int) this.b.getBytesRead());
    }

    @Override // o.zc7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        try {
            this.c.b();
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
        this.d = true;
        if (th == null) {
            return;
        }
        throw th;
    }

    @Override // o.zc7, java.io.Flushable
    public void flush() {
        this.c.flush();
    }

    @Override // o.zc7
    public void s(qd0 qd0Var, long j) {
        boolean z;
        cr3.f(qd0Var, "source");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i == 0) {
                return;
            }
            a(qd0Var, j);
            this.c.s(qd0Var, j);
            return;
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.zc7
    public l38 timeout() {
        return this.a.timeout();
    }
}
