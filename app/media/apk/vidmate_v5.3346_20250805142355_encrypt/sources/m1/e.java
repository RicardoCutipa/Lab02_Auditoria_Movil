package m1;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class e extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public long f2471a;

    /* renamed from: b  reason: collision with root package name */
    public long f2472b;

    public e(InputStream inputStream) {
        super(inputStream);
        this.f2472b = -1L;
        inputStream.getClass();
        this.f2471a = 1048577L;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        return (int) Math.min(((FilterInputStream) this).in.available(), this.f2471a);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i6) {
        ((FilterInputStream) this).in.mark(i6);
        this.f2472b = this.f2471a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (this.f2471a == 0) {
            return -1;
        }
        int read = ((FilterInputStream) this).in.read();
        if (read != -1) {
            this.f2471a--;
        }
        return read;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        if (((FilterInputStream) this).in.markSupported()) {
            if (this.f2472b != -1) {
                ((FilterInputStream) this).in.reset();
                this.f2471a = this.f2472b;
            } else {
                throw new IOException("Mark not set");
            }
        } else {
            throw new IOException("Mark not supported");
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j6) {
        long skip = ((FilterInputStream) this).in.skip(Math.min(j6, this.f2471a));
        this.f2471a -= skip;
        return skip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i6, int i7) {
        long j6 = this.f2471a;
        if (j6 == 0) {
            return -1;
        }
        int read = ((FilterInputStream) this).in.read(bArr, i6, (int) Math.min(i7, j6));
        if (read != -1) {
            this.f2471a -= read;
        }
        return read;
    }
}
