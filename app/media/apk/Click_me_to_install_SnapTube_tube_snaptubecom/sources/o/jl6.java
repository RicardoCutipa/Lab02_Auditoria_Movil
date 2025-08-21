package o;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
/* loaded from: classes2.dex */
public final class jl6 extends BufferedOutputStream {
    public boolean a;

    public jl6(OutputStream outputStream) {
        super(outputStream);
    }

    public void a(OutputStream outputStream) {
        ju.g(this.a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a = true;
        try {
            flush();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th != null) {
            ni8.H0(th);
        }
    }

    public jl6(OutputStream outputStream, int i) {
        super(outputStream, i);
    }
}
