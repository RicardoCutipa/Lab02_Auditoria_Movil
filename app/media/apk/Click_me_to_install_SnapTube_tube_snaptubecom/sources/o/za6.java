package o;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes2.dex */
public class za6 implements Closeable {
    public static final Logger g = Logger.getLogger(za6.class.getName());
    public final RandomAccessFile a;
    public int b;
    public int c;
    public b d;
    public b e;
    public final byte[] f = new byte[16];

    /* loaded from: classes2.dex */
    public class a implements d {
        public boolean a = true;
        public final /* synthetic */ StringBuilder b;

        public a(StringBuilder sb) {
            this.b = sb;
        }

        @Override // o.za6.d
        public void a(InputStream inputStream, int i) {
            if (this.a) {
                this.a = false;
            } else {
                this.b.append(", ");
            }
            this.b.append(i);
        }
    }

    /* loaded from: classes2.dex */
    public static class b {
        public static final b c = new b(0, 0);
        public final int a;
        public final int b;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.a + ", length = " + this.b + "]";
        }
    }

    /* loaded from: classes2.dex */
    public final class c extends InputStream {
        public int a;
        public int b;

        public /* synthetic */ c(za6 za6Var, b bVar, a aVar) {
            this(bVar);
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            za6.t(bArr, "buffer");
            if ((i | i2) >= 0 && i2 <= bArr.length - i) {
                int i3 = this.b;
                if (i3 > 0) {
                    if (i2 > i3) {
                        i2 = i3;
                    }
                    za6.this.Y(this.a, bArr, i, i2);
                    this.a = za6.this.g0(this.a + i2);
                    this.b -= i2;
                    return i2;
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException();
        }

        public c(b bVar) {
            this.a = za6.this.g0(bVar.a + 4);
            this.b = bVar.b;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.b == 0) {
                return -1;
            }
            za6.this.a.seek(this.a);
            int read = za6.this.a.read();
            this.a = za6.this.g0(this.a + 1);
            this.b--;
            return read;
        }
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a(InputStream inputStream, int i);
    }

    public za6(File file) {
        if (!file.exists()) {
            o(file);
        }
        this.a = u(file);
        w();
    }

    public static void n0(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static void o(File file) {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile u = u(file2);
        try {
            u.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            u.seek(0L);
            byte[] bArr = new byte[16];
            o0(bArr, 4096, 0, 0, 0);
            u.write(bArr);
            u.close();
            if (file2.renameTo(file)) {
                return;
            }
            throw new IOException("Rename failed!");
        } catch (Throwable th) {
            u.close();
            throw th;
        }
    }

    public static void o0(byte[] bArr, int... iArr) {
        int i = 0;
        for (int i2 : iArr) {
            n0(bArr, i, i2);
            i += 4;
        }
    }

    public static Object t(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static RandomAccessFile u(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    public static int x(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public synchronized void U() {
        try {
            if (!r()) {
                if (this.c == 1) {
                    k();
                } else {
                    b bVar = this.d;
                    int g0 = g0(bVar.a + 4 + bVar.b);
                    Y(g0, this.f, 0, 4);
                    int x = x(this.f, 0);
                    l0(this.b, this.c - 1, g0, this.e.a);
                    this.c--;
                    this.d = new b(g0, x);
                }
            } else {
                throw new NoSuchElementException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void Y(int i, byte[] bArr, int i2, int i3) {
        int g0 = g0(i);
        int i4 = g0 + i3;
        int i5 = this.b;
        if (i4 <= i5) {
            this.a.seek(g0);
            this.a.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - g0;
        this.a.seek(g0);
        this.a.readFully(bArr, i2, i6);
        this.a.seek(16L);
        this.a.readFully(bArr, i2 + i6, i3 - i6);
    }

    public final void Z(int i, byte[] bArr, int i2, int i3) {
        int g0 = g0(i);
        int i4 = g0 + i3;
        int i5 = this.b;
        if (i4 <= i5) {
            this.a.seek(g0);
            this.a.write(bArr, i2, i3);
            return;
        }
        int i6 = i5 - g0;
        this.a.seek(g0);
        this.a.write(bArr, i2, i6);
        this.a.seek(16L);
        this.a.write(bArr, i2 + i6, i3 - i6);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.a.close();
    }

    public final void d0(int i) {
        this.a.setLength(i);
        this.a.getChannel().force(true);
    }

    public int e0() {
        if (this.c == 0) {
            return 16;
        }
        b bVar = this.e;
        int i = bVar.a;
        int i2 = this.d.a;
        if (i >= i2) {
            return (i - i2) + 4 + bVar.b + 16;
        }
        return (((i + 4) + bVar.b) + this.b) - i2;
    }

    public void f(byte[] bArr) {
        g(bArr, 0, bArr.length);
    }

    public synchronized void g(byte[] bArr, int i, int i2) {
        int g0;
        int i3;
        try {
            t(bArr, "buffer");
            if ((i | i2) >= 0 && i2 <= bArr.length - i) {
                l(i2);
                boolean r = r();
                if (r) {
                    g0 = 16;
                } else {
                    b bVar = this.e;
                    g0 = g0(bVar.a + 4 + bVar.b);
                }
                b bVar2 = new b(g0, i2);
                n0(this.f, 0, i2);
                Z(bVar2.a, this.f, 0, 4);
                Z(bVar2.a + 4, bArr, i, i2);
                if (r) {
                    i3 = bVar2.a;
                } else {
                    i3 = this.d.a;
                }
                l0(this.b, this.c + 1, i3, bVar2.a);
                this.e = bVar2;
                this.c++;
                if (r) {
                    this.d = bVar2;
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final int g0(int i) {
        int i2 = this.b;
        if (i >= i2) {
            return (i + 16) - i2;
        }
        return i;
    }

    public synchronized void k() {
        try {
            l0(4096, 0, 0, 0);
            this.c = 0;
            b bVar = b.c;
            this.d = bVar;
            this.e = bVar;
            if (this.b > 4096) {
                d0(4096);
            }
            this.b = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void l(int i) {
        int i2 = i + 4;
        int y = y();
        if (y >= i2) {
            return;
        }
        int i3 = this.b;
        do {
            y += i3;
            i3 <<= 1;
        } while (y < i2);
        d0(i3);
        b bVar = this.e;
        int g0 = g0(bVar.a + 4 + bVar.b);
        if (g0 < this.d.a) {
            FileChannel channel = this.a.getChannel();
            channel.position(this.b);
            long j = g0 - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.e.a;
        int i5 = this.d.a;
        if (i4 < i5) {
            int i6 = (this.b + i4) - 16;
            l0(i3, this.c, i5, i6);
            this.e = new b(i6, this.e.b);
        } else {
            l0(i3, this.c, i5, i4);
        }
        this.b = i3;
    }

    public final void l0(int i, int i2, int i3, int i4) {
        o0(this.f, i, i2, i3, i4);
        this.a.seek(0L);
        this.a.write(this.f);
    }

    public synchronized void m(d dVar) {
        int i = this.d.a;
        for (int i2 = 0; i2 < this.c; i2++) {
            b v = v(i);
            dVar.a(new c(this, v, null), v.b);
            i = g0(v.a + 4 + v.b);
        }
    }

    public synchronized boolean r() {
        boolean z;
        if (this.c == 0) {
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.c);
        sb.append(", first=");
        sb.append(this.d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            m(new a(sb));
        } catch (IOException e) {
            g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final b v(int i) {
        if (i == 0) {
            return b.c;
        }
        this.a.seek(i);
        return new b(i, this.a.readInt());
    }

    public final void w() {
        this.a.seek(0L);
        this.a.readFully(this.f);
        int x = x(this.f, 0);
        this.b = x;
        if (x <= this.a.length()) {
            this.c = x(this.f, 4);
            int x2 = x(this.f, 8);
            int x3 = x(this.f, 12);
            this.d = v(x2);
            this.e = v(x3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.b + ", Actual length: " + this.a.length());
    }

    public final int y() {
        return this.b - e0();
    }
}
