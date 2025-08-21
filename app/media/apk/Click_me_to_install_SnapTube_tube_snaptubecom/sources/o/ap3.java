package o;

import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.OutputStream;
/* loaded from: classes2.dex */
public final class ap3 extends OutputStream {
    public final OutputStream a;
    public final Timer b;
    public q35 c;
    public long d = -1;

    public ap3(OutputStream outputStream, q35 q35Var, Timer timer) {
        this.a = outputStream;
        this.c = q35Var;
        this.b = timer;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.d;
        if (j != -1) {
            this.c.s(j);
        }
        this.c.C(this.b.c());
        try {
            this.a.close();
        } catch (IOException e) {
            this.c.D(this.b.c());
            r35.d(this.c);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        try {
            this.a.flush();
        } catch (IOException e) {
            this.c.D(this.b.c());
            r35.d(this.c);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        try {
            this.a.write(i);
            long j = this.d + 1;
            this.d = j;
            this.c.s(j);
        } catch (IOException e) {
            this.c.D(this.b.c());
            r35.d(this.c);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        try {
            this.a.write(bArr);
            long length = this.d + bArr.length;
            this.d = length;
            this.c.s(length);
        } catch (IOException e) {
            this.c.D(this.b.c());
            r35.d(this.c);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        try {
            this.a.write(bArr, i, i2);
            long j = this.d + i2;
            this.d = j;
            this.c.s(j);
        } catch (IOException e) {
            this.c.D(this.b.c());
            r35.d(this.c);
            throw e;
        }
    }
}
