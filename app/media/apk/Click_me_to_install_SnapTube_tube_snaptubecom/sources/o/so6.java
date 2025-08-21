package o;

import java.io.InputStream;
/* loaded from: classes2.dex */
public final class so6 extends InputStream {
    public final wa3 a;

    public so6(String str) {
        cr3.f(str, "file");
        this.a = a46.b(str);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        this.a.close();
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) != -1) {
            return bArr[0];
        }
        return -1;
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        this.a.seek(j);
        return j;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr != null ? bArr.length : 0);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return -1;
        }
        return this.a.read(bArr, i, i2);
    }
}
