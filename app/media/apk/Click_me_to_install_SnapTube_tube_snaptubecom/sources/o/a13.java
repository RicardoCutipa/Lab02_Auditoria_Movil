package o;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
/* loaded from: classes5.dex */
public final class a13 implements bi7 {
    public byte a;
    public final nc6 b;
    public final Inflater c;
    public final wl3 d;
    public final CRC32 e;

    public a13(bi7 bi7Var) {
        cr3.f(bi7Var, "source");
        nc6 nc6Var = new nc6(bi7Var);
        this.b = nc6Var;
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new wl3((ud0) nc6Var, inflater);
        this.e = new CRC32();
    }

    public final void a(String str, int i, int i2) {
        if (i2 == i) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        cr3.e(format, "java.lang.String.format(this, *args)");
        throw new IOException(format);
    }

    public final void b() {
        boolean z;
        this.b.require(10L);
        byte m = this.b.b.m(3L);
        if (((m >> 1) & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            d(this.b.b, 0L, 10L);
        }
        a("ID1ID2", 8075, this.b.readShort());
        this.b.skip(8L);
        if (((m >> 2) & 1) == 1) {
            this.b.require(2L);
            if (z) {
                d(this.b.b, 0L, 2L);
            }
            long readShortLe = this.b.b.readShortLe();
            this.b.require(readShortLe);
            if (z) {
                d(this.b.b, 0L, readShortLe);
            }
            this.b.skip(readShortLe);
        }
        if (((m >> 3) & 1) == 1) {
            long indexOf = this.b.indexOf((byte) 0);
            if (indexOf != -1) {
                if (z) {
                    d(this.b.b, 0L, indexOf + 1);
                }
                this.b.skip(indexOf + 1);
            } else {
                throw new EOFException();
            }
        }
        if (((m >> 4) & 1) == 1) {
            long indexOf2 = this.b.indexOf((byte) 0);
            if (indexOf2 != -1) {
                if (z) {
                    d(this.b.b, 0L, indexOf2 + 1);
                }
                this.b.skip(indexOf2 + 1);
            } else {
                throw new EOFException();
            }
        }
        if (z) {
            a("FHCRC", this.b.readShortLe(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    public final void c() {
        a("CRC", this.b.readIntLe(), (int) this.e.getValue());
        a("ISIZE", this.b.readIntLe(), (int) this.c.getBytesWritten());
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.close();
    }

    public final void d(qd0 qd0Var, long j, long j2) {
        int i;
        k17 k17Var = qd0Var.a;
        cr3.c(k17Var);
        while (true) {
            int i2 = k17Var.c;
            int i3 = k17Var.b;
            if (j < i2 - i3) {
                break;
            }
            j -= i2 - i3;
            k17Var = k17Var.f;
            cr3.c(k17Var);
        }
        while (j2 > 0) {
            int min = (int) Math.min(k17Var.c - i, j2);
            this.e.update(k17Var.a, (int) (k17Var.b + j), min);
            j2 -= min;
            k17Var = k17Var.f;
            cr3.c(k17Var);
            j = 0;
        }
    }

    @Override // o.bi7
    public long read(qd0 qd0Var, long j) {
        boolean z;
        cr3.f(qd0Var, "sink");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i == 0) {
                return 0L;
            }
            if (this.a == 0) {
                b();
                this.a = (byte) 1;
            }
            if (this.a == 1) {
                long x = qd0Var.x();
                long read = this.d.read(qd0Var, j);
                if (read != -1) {
                    d(qd0Var, x, read);
                    return read;
                }
                this.a = (byte) 2;
            }
            if (this.a == 2) {
                c();
                this.a = (byte) 3;
                if (!this.b.exhausted()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.bi7
    public l38 timeout() {
        return this.b.timeout();
    }
}
