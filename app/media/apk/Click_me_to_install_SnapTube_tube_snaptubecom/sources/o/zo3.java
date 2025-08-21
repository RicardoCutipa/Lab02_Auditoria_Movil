package o;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes2.dex */
public final class zo3 extends InputStream {
    public final InputStream a;
    public final q35 b;
    public final Timer c;
    public long e;
    public long d = -1;
    public long f = -1;

    public zo3(InputStream inputStream, q35 q35Var, Timer timer) {
        this.c = timer;
        this.a = inputStream;
        this.b = q35Var;
        this.e = q35Var.e();
    }

    @Override // java.io.InputStream
    public int available() {
        try {
            return this.a.available();
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long c = this.c.c();
        if (this.f == -1) {
            this.f = c;
        }
        try {
            this.a.close();
            long j = this.d;
            if (j != -1) {
                this.b.B(j);
            }
            long j2 = this.e;
            if (j2 != -1) {
                this.b.E(j2);
            }
            this.b.D(this.f);
            this.b.b();
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        this.a.mark(i);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            int read = this.a.read();
            long c = this.c.c();
            if (this.e == -1) {
                this.e = c;
            }
            if (read == -1 && this.f == -1) {
                this.f = c;
                this.b.D(c);
                this.b.b();
            } else {
                long j = this.d + 1;
                this.d = j;
                this.b.B(j);
            }
            return read;
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public void reset() {
        try {
            this.a.reset();
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        try {
            long skip = this.a.skip(j);
            long c = this.c.c();
            if (this.e == -1) {
                this.e = c;
            }
            if (skip == -1 && this.f == -1) {
                this.f = c;
                this.b.D(c);
            } else {
                long j2 = this.d + skip;
                this.d = j2;
                this.b.B(j2);
            }
            return skip;
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            int read = this.a.read(bArr, i, i2);
            long c = this.c.c();
            if (this.e == -1) {
                this.e = c;
            }
            if (read == -1 && this.f == -1) {
                this.f = c;
                this.b.D(c);
                this.b.b();
            } else {
                long j = this.d + read;
                this.d = j;
                this.b.B(j);
            }
            return read;
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            int read = this.a.read(bArr);
            long c = this.c.c();
            if (this.e == -1) {
                this.e = c;
            }
            if (read == -1 && this.f == -1) {
                this.f = c;
                this.b.D(c);
                this.b.b();
            } else {
                long j = this.d + read;
                this.d = j;
                this.b.B(j);
            }
            return read;
        } catch (IOException e) {
            this.b.D(this.c.c());
            r35.d(this.b);
            throw e;
        }
    }
}
