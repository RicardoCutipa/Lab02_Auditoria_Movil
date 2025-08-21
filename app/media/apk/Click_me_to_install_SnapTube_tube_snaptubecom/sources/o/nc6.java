package o;

import android.support.v4.media.session.PlaybackStateCompat;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import okio.ByteString;
/* loaded from: classes5.dex */
public final class nc6 implements ud0 {
    public final bi7 a;
    public final qd0 b;
    public boolean c;

    public nc6(bi7 bi7Var) {
        cr3.f(bi7Var, "source");
        this.a = bi7Var;
        this.b = new qd0();
    }

    @Override // o.ud0
    public qd0 A() {
        return this.b;
    }

    public long a(ByteString byteString, long j) {
        cr3.f(byteString, "bytes");
        if (!(!this.c)) {
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
        while (true) {
            long o2 = this.b.o(byteString, j);
            if (o2 == -1) {
                long x = this.b.x();
                if (this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                j = Math.max(j, (x - byteString.size()) + 1);
            } else {
                return o2;
            }
        }
    }

    public long b(ByteString byteString, long j) {
        cr3.f(byteString, "targetBytes");
        if (!(!this.c)) {
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
        while (true) {
            long r = this.b.r(byteString, j);
            if (r == -1) {
                long x = this.b.x();
                if (this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                j = Math.max(j, x);
            } else {
                return r;
            }
        }
    }

    @Override // o.ud0
    public qd0 buffer() {
        return this.b;
    }

    public boolean c(long j, ByteString byteString, int i, int i2) {
        cr3.f(byteString, "bytes");
        if (!this.c) {
            if (j >= 0 && i >= 0 && i2 >= 0 && byteString.size() - i >= i2) {
                if (i2 <= 0) {
                    return true;
                }
                int i3 = 0;
                while (true) {
                    int i4 = i3 + 1;
                    long j2 = i3 + j;
                    if (!request(1 + j2) || this.b.m(j2) != byteString.getByte(i3 + i)) {
                        break;
                    } else if (i4 >= i2) {
                        return true;
                    } else {
                        i3 = i4;
                    }
                }
            }
            return false;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.c) {
            this.c = true;
            this.a.close();
            this.b.a();
        }
    }

    @Override // o.ud0
    public int e(qj5 qj5Var) {
        cr3.f(qj5Var, "options");
        if (!this.c) {
            while (true) {
                int e = le9.e(this.b, qj5Var, true);
                if (e != -2) {
                    if (e != -1) {
                        this.b.skip(qj5Var.d()[e].size());
                        return e;
                    }
                } else if (this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    break;
                }
            }
            return -1;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.ud0
    public boolean exhausted() {
        if (!this.c) {
            if (this.b.exhausted() && this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.ud0
    public void h(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        try {
            require(j);
            this.b.h(qd0Var, j);
        } catch (EOFException e) {
            qd0Var.O(this.b);
            throw e;
        }
    }

    public long indexOf(byte b) {
        return indexOf(b, 0L, Long.MAX_VALUE);
    }

    @Override // o.ud0
    public InputStream inputStream() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // o.ud0
    public long j(ByteString byteString) {
        cr3.f(byteString, "bytes");
        return a(byteString, 0L);
    }

    @Override // o.ud0
    public long n(ByteString byteString) {
        cr3.f(byteString, "targetBytes");
        return b(byteString, 0L);
    }

    @Override // o.ud0
    public boolean p(long j, ByteString byteString) {
        cr3.f(byteString, "bytes");
        return c(j, byteString, 0, byteString.size());
    }

    @Override // o.ud0
    public ud0 peek() {
        return se5.d(new tn5(this));
    }

    @Override // o.bi7
    public long read(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        if (j >= 0) {
            if (true ^ this.c) {
                if (this.b.x() == 0 && this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                return this.b.read(qd0Var, Math.min(j, this.b.x()));
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.ud0
    public byte readByte() {
        require(1L);
        return this.b.readByte();
    }

    @Override // o.ud0
    public byte[] readByteArray() {
        this.b.O(this.a);
        return this.b.readByteArray();
    }

    @Override // o.ud0
    public ByteString readByteString() {
        this.b.O(this.a);
        return this.b.readByteString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r9 == 0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        r1 = java.lang.Integer.toString(r8, o.el0.a(o.el0.a(16)));
        o.cr3.e(r1, "java.lang.Integer.toStri…(this, checkRadix(radix))");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
        throw new java.lang.NumberFormatException(o.cr3.o("Expected a digit or '-' but was 0x", r1));
     */
    @Override // o.ud0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readDecimalLong() {
        /*
            r10 = this;
            r0 = 1
            r10.require(r0)
            r2 = 0
            r4 = r2
        L8:
            long r6 = r4 + r0
            boolean r8 = r10.request(r6)
            if (r8 == 0) goto L4e
            o.qd0 r8 = r10.b
            byte r8 = r8.m(r4)
            r9 = 48
            byte r9 = (byte) r9
            if (r8 < r9) goto L20
            r9 = 57
            byte r9 = (byte) r9
            if (r8 <= r9) goto L2a
        L20:
            int r9 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r9 != 0) goto L2c
            r4 = 45
            byte r4 = (byte) r4
            if (r8 == r4) goto L2a
            goto L2c
        L2a:
            r4 = r6
            goto L8
        L2c:
            if (r9 == 0) goto L2f
            goto L4e
        L2f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            r1 = 16
            int r1 = o.el0.a(r1)
            int r1 = o.el0.a(r1)
            java.lang.String r1 = java.lang.Integer.toString(r8, r1)
            java.lang.String r2 = "java.lang.Integer.toStri…(this, checkRadix(radix))"
            o.cr3.e(r1, r2)
            java.lang.String r2 = "Expected a digit or '-' but was 0x"
            java.lang.String r1 = o.cr3.o(r2, r1)
            r0.<init>(r1)
            throw r0
        L4e:
            o.qd0 r0 = r10.b
            long r0 = r0.readDecimalLong()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.nc6.readDecimalLong():long");
    }

    @Override // o.ud0
    public void readFully(byte[] bArr) {
        cr3.f(bArr, "sink");
        try {
            require(bArr.length);
            this.b.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.b.x() > 0) {
                qd0 qd0Var = this.b;
                int read = qd0Var.read(bArr, i, (int) qd0Var.x());
                if (read != -1) {
                    i += read;
                } else {
                    throw new AssertionError();
                }
            }
            throw e;
        }
    }

    @Override // o.ud0
    public long readHexadecimalUnsignedLong() {
        byte m;
        require(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!request(i2)) {
                break;
            }
            m = this.b.m(i);
            if ((m < ((byte) 48) || m > ((byte) 57)) && ((m < ((byte) 97) || m > ((byte) 102)) && (m < ((byte) 65) || m > ((byte) 70)))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            String num = Integer.toString(m, el0.a(el0.a(16)));
            cr3.e(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            throw new NumberFormatException(cr3.o("Expected leading [0-9a-fA-F] character but was 0x", num));
        }
        return this.b.readHexadecimalUnsignedLong();
    }

    @Override // o.ud0
    public int readInt() {
        require(4L);
        return this.b.readInt();
    }

    @Override // o.ud0
    public int readIntLe() {
        require(4L);
        return this.b.readIntLe();
    }

    @Override // o.ud0
    public long readLong() {
        require(8L);
        return this.b.readLong();
    }

    @Override // o.ud0
    public long readLongLe() {
        require(8L);
        return this.b.readLongLe();
    }

    @Override // o.ud0
    public short readShort() {
        require(2L);
        return this.b.readShort();
    }

    public short readShortLe() {
        require(2L);
        return this.b.readShortLe();
    }

    @Override // o.ud0
    public String readString(Charset charset) {
        cr3.f(charset, "charset");
        this.b.O(this.a);
        return this.b.readString(charset);
    }

    @Override // o.ud0
    public String readUtf8(long j) {
        require(j);
        return this.b.readUtf8(j);
    }

    @Override // o.ud0
    public String readUtf8Line() {
        long indexOf = indexOf((byte) 10);
        if (indexOf == -1) {
            if (this.b.x() != 0) {
                return readUtf8(this.b.x());
            }
            return null;
        }
        return le9.d(this.b, indexOf);
    }

    @Override // o.ud0
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // o.ud0
    public boolean request(long j) {
        boolean z;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!this.c) {
                while (this.b.x() < j) {
                    if (this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return false;
                    }
                }
                return true;
            }
            throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.ud0
    public void require(long j) {
        if (request(j)) {
            return;
        }
        throw new EOFException();
    }

    @Override // o.ud0
    public long s0(zc7 zc7Var) {
        cr3.f(zc7Var, "sink");
        long j = 0;
        while (this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long c = this.b.c();
            if (c > 0) {
                j += c;
                zc7Var.s(this.b, c);
            }
        }
        if (this.b.x() > 0) {
            long x = j + this.b.x();
            qd0 qd0Var = this.b;
            zc7Var.s(qd0Var, qd0Var.x());
            return x;
        }
        return j;
    }

    @Override // o.ud0
    public void skip(long j) {
        if (!this.c) {
            while (j > 0) {
                if (this.b.x() == 0 && this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.b.x());
                this.b.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.bi7
    public l38 timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "buffer(" + this.a + ')';
    }

    public long indexOf(byte b, long j, long j2) {
        boolean z = true;
        if (!this.c) {
            if (!((0 > j || j > j2) ? false : false)) {
                throw new IllegalArgumentException(("fromIndex=" + j + " toIndex=" + j2).toString());
            }
            while (j < j2) {
                long indexOf = this.b.indexOf(b, j, j2);
                if (indexOf != -1) {
                    return indexOf;
                }
                long x = this.b.x();
                if (x >= j2 || this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                    return -1L;
                }
                j = Math.max(j, x);
            }
            return -1L;
        }
        throw new IllegalStateException(MetricTracker.Action.CLOSED.toString());
    }

    @Override // o.ud0
    public String readUtf8LineStrict(long j) {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            byte b = (byte) 10;
            long indexOf = indexOf(b, 0L, j2);
            if (indexOf != -1) {
                return le9.d(this.b, indexOf);
            }
            if (j2 < Long.MAX_VALUE && request(j2) && this.b.m(j2 - 1) == ((byte) 13) && request(1 + j2) && this.b.m(j2) == b) {
                return le9.d(this.b, j2);
            }
            qd0 qd0Var = new qd0();
            qd0 qd0Var2 = this.b;
            qd0Var2.g(qd0Var, 0L, Math.min(32, qd0Var2.x()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.b.x(), j) + " content=" + qd0Var.readByteString().hex() + (char) 8230);
        }
        throw new IllegalArgumentException(cr3.o("limit < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.ud0
    public byte[] readByteArray(long j) {
        require(j);
        return this.b.readByteArray(j);
    }

    @Override // o.ud0
    public ByteString readByteString(long j) {
        require(j);
        return this.b.readByteString(j);
    }

    /* loaded from: classes5.dex */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            nc6 nc6Var = nc6.this;
            if (!nc6Var.c) {
                return (int) Math.min(nc6Var.b.x(), Integer.MAX_VALUE);
            }
            throw new IOException(MetricTracker.Action.CLOSED);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            nc6.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            nc6 nc6Var = nc6.this;
            if (!nc6Var.c) {
                if (nc6Var.b.x() == 0) {
                    nc6 nc6Var2 = nc6.this;
                    if (nc6Var2.a.read(nc6Var2.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return nc6.this.b.readByte() & 255;
            }
            throw new IOException(MetricTracker.Action.CLOSED);
        }

        public String toString() {
            return nc6.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            cr3.f(bArr, "data");
            if (!nc6.this.c) {
                qe9.b(bArr.length, i, i2);
                if (nc6.this.b.x() == 0) {
                    nc6 nc6Var = nc6.this;
                    if (nc6Var.a.read(nc6Var.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                        return -1;
                    }
                }
                return nc6.this.b.read(bArr, i, i2);
            }
            throw new IOException(MetricTracker.Action.CLOSED);
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        cr3.f(byteBuffer, "sink");
        if (this.b.x() == 0 && this.a.read(this.b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.b.read(byteBuffer);
    }
}
