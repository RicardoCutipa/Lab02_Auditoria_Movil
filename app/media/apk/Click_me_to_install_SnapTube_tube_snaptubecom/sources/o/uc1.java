package o;

import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.InputStream;
/* loaded from: classes2.dex */
public final class uc1 extends InputStream {
    public final com.google.android.exoplayer2.upstream.a a;
    public final DataSpec b;
    public long f;
    public boolean d = false;
    public boolean e = false;
    public final byte[] c = new byte[1];

    public uc1(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec) {
        this.a = aVar;
        this.b = dataSpec;
    }

    public final void a() {
        if (!this.d) {
            this.a.a(this.b);
            this.d = true;
        }
    }

    public void b() {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.e) {
            this.a.close();
            this.e = true;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.c) == -1) {
            return -1;
        }
        return this.c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        ju.g(!this.e);
        a();
        int read = this.a.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        this.f += read;
        return read;
    }
}
