package o;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import okio.ByteString;
import okio.SegmentedByteString;
/* loaded from: classes5.dex */
public final class qd0 implements ud0, td0, Cloneable, ByteChannel {
    public k17 a;
    public long b;

    /* loaded from: classes5.dex */
    public static final class b extends OutputStream {
        public b() {
        }

        public String toString() {
            return qd0.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            qd0.this.writeByte(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            cr3.f(bArr, "data");
            qd0.this.write(bArr, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements Closeable {
        public qd0 a;
        public boolean b;
        public k17 c;
        public byte[] e;
        public long d = -1;
        public int f = -1;
        public int g = -1;

        public final k17 a() {
            return this.c;
        }

        public final int b() {
            boolean z;
            long j;
            long j2 = this.d;
            qd0 qd0Var = this.a;
            cr3.c(qd0Var);
            if (j2 != qd0Var.x()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                long j3 = this.d;
                if (j3 == -1) {
                    j = 0;
                } else {
                    j = j3 + (this.g - this.f);
                }
                return d(j);
            }
            throw new IllegalStateException("no more bytes".toString());
        }

        public final long c(long j) {
            boolean z;
            qd0 qd0Var = this.a;
            if (qd0Var != null) {
                if (this.b) {
                    long x = qd0Var.x();
                    int i = 1;
                    int i2 = (j > x ? 1 : (j == x ? 0 : -1));
                    if (i2 <= 0) {
                        if (j >= 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            long j2 = x - j;
                            while (true) {
                                if (j2 <= 0) {
                                    break;
                                }
                                k17 k17Var = qd0Var.a;
                                cr3.c(k17Var);
                                k17 k17Var2 = k17Var.g;
                                cr3.c(k17Var2);
                                int i3 = k17Var2.c;
                                long j3 = i3 - k17Var2.b;
                                if (j3 <= j2) {
                                    qd0Var.a = k17Var2.b();
                                    p17.b(k17Var2);
                                    j2 -= j3;
                                } else {
                                    k17Var2.c = i3 - ((int) j2);
                                    break;
                                }
                            }
                            f(null);
                            this.d = j;
                            this.e = null;
                            this.f = -1;
                            this.g = -1;
                        } else {
                            throw new IllegalArgumentException(cr3.o("newSize < 0: ", Long.valueOf(j)).toString());
                        }
                    } else if (i2 > 0) {
                        long j4 = j - x;
                        boolean z2 = true;
                        while (j4 > 0) {
                            k17 Y = qd0Var.Y(i);
                            int min = (int) Math.min(j4, 8192 - Y.c);
                            Y.c += min;
                            j4 -= min;
                            if (z2) {
                                f(Y);
                                this.d = x;
                                this.e = Y.a;
                                int i4 = Y.c;
                                this.f = i4 - min;
                                this.g = i4;
                                i = 1;
                                z2 = false;
                            } else {
                                i = 1;
                            }
                        }
                    }
                    qd0Var.w(j);
                    return x;
                }
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            boolean z;
            if (this.a != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.a = null;
                f(null);
                this.d = -1L;
                this.e = null;
                this.f = -1;
                this.g = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final int d(long j) {
            k17 k17Var;
            qd0 qd0Var = this.a;
            if (qd0Var != null) {
                int i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
                if (i >= 0 && j <= qd0Var.x()) {
                    if (i != 0 && j != qd0Var.x()) {
                        long x = qd0Var.x();
                        k17 k17Var2 = qd0Var.a;
                        long j2 = 0;
                        if (a() != null) {
                            long j3 = this.d;
                            int i2 = this.f;
                            k17 a = a();
                            cr3.c(a);
                            long j4 = j3 - (i2 - a.b);
                            if (j4 > j) {
                                k17Var = k17Var2;
                                k17Var2 = a();
                                x = j4;
                            } else {
                                k17Var = a();
                                j2 = j4;
                            }
                        } else {
                            k17Var = k17Var2;
                        }
                        if (x - j > j - j2) {
                            while (true) {
                                cr3.c(k17Var);
                                int i3 = k17Var.c;
                                int i4 = k17Var.b;
                                if (j < (i3 - i4) + j2) {
                                    break;
                                }
                                j2 += i3 - i4;
                                k17Var = k17Var.f;
                            }
                        } else {
                            while (x > j) {
                                cr3.c(k17Var2);
                                k17Var2 = k17Var2.g;
                                cr3.c(k17Var2);
                                x -= k17Var2.c - k17Var2.b;
                            }
                            j2 = x;
                            k17Var = k17Var2;
                        }
                        if (this.b) {
                            cr3.c(k17Var);
                            if (k17Var.d) {
                                k17 f = k17Var.f();
                                if (qd0Var.a == k17Var) {
                                    qd0Var.a = f;
                                }
                                k17Var = k17Var.c(f);
                                k17 k17Var3 = k17Var.g;
                                cr3.c(k17Var3);
                                k17Var3.b();
                            }
                        }
                        f(k17Var);
                        this.d = j;
                        cr3.c(k17Var);
                        this.e = k17Var.a;
                        int i5 = k17Var.b + ((int) (j - j2));
                        this.f = i5;
                        int i6 = k17Var.c;
                        this.g = i6;
                        return i6 - i5;
                    }
                    f(null);
                    this.d = j;
                    this.e = null;
                    this.f = -1;
                    this.g = -1;
                    return -1;
                }
                throw new ArrayIndexOutOfBoundsException("offset=" + j + " > size=" + qd0Var.x());
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }

        public final void f(k17 k17Var) {
            this.c = k17Var;
        }
    }

    public static /* synthetic */ c v(qd0 qd0Var, c cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            cVar = qe9.d();
        }
        return qd0Var.u(cVar);
    }

    @Override // o.td0
    /* renamed from: A0 */
    public qd0 writeUtf8(String str) {
        cr3.f(str, "string");
        return writeUtf8(str, 0, str.length());
    }

    @Override // o.td0
    /* renamed from: B0 */
    public qd0 writeUtf8(String str, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        char charAt;
        char c2;
        cr3.f(str, "string");
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i2 >= i) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i2 <= str.length()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    while (i < i2) {
                        char charAt2 = str.charAt(i);
                        if (charAt2 < 128) {
                            k17 Y = Y(1);
                            byte[] bArr = Y.a;
                            int i3 = Y.c - i;
                            int min = Math.min(i2, 8192 - i3);
                            int i4 = i + 1;
                            bArr[i + i3] = (byte) charAt2;
                            while (true) {
                                i = i4;
                                if (i >= min || (charAt = str.charAt(i)) >= 128) {
                                    break;
                                }
                                i4 = i + 1;
                                bArr[i + i3] = (byte) charAt;
                            }
                            int i5 = Y.c;
                            int i6 = (i3 + i) - i5;
                            Y.c = i5 + i6;
                            w(x() + i6);
                        } else {
                            if (charAt2 < 2048) {
                                k17 Y2 = Y(2);
                                byte[] bArr2 = Y2.a;
                                int i7 = Y2.c;
                                bArr2[i7] = (byte) ((charAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                                bArr2[i7 + 1] = (byte) ((charAt2 & '?') | 128);
                                Y2.c = i7 + 2;
                                w(x() + 2);
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i8 = i + 1;
                                if (i8 < i2) {
                                    c2 = str.charAt(i8);
                                } else {
                                    c2 = 0;
                                }
                                if (charAt2 <= 56319 && 56320 <= c2 && c2 <= 57343) {
                                    int i9 = (((charAt2 & 1023) << 10) | (c2 & 1023)) + 65536;
                                    k17 Y3 = Y(4);
                                    byte[] bArr3 = Y3.a;
                                    int i10 = Y3.c;
                                    bArr3[i10] = (byte) ((i9 >> 18) | 240);
                                    bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                                    bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                                    bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                                    Y3.c = i10 + 4;
                                    w(x() + 4);
                                    i += 2;
                                } else {
                                    writeByte(63);
                                    i = i8;
                                }
                            } else {
                                k17 Y4 = Y(3);
                                byte[] bArr4 = Y4.a;
                                int i11 = Y4.c;
                                bArr4[i11] = (byte) ((charAt2 >> '\f') | 224);
                                bArr4[i11 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr4[i11 + 2] = (byte) ((charAt2 & '?') | 128);
                                Y4.c = i11 + 3;
                                w(x() + 3);
                            }
                            i++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        throw new IllegalArgumentException(cr3.o("beginIndex < 0: ", Integer.valueOf(i)).toString());
    }

    public qd0 C0(int i) {
        if (i < 128) {
            writeByte(i);
        } else if (i < 2048) {
            k17 Y = Y(2);
            byte[] bArr = Y.a;
            int i2 = Y.c;
            bArr[i2] = (byte) ((i >> 6) | PsExtractor.AUDIO_STREAM);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            Y.c = i2 + 2;
            w(x() + 2);
        } else if (55296 <= i && i <= 57343) {
            writeByte(63);
        } else if (i < 65536) {
            k17 Y2 = Y(3);
            byte[] bArr2 = Y2.a;
            int i3 = Y2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            Y2.c = i3 + 3;
            w(x() + 3);
        } else if (i <= 1114111) {
            k17 Y3 = Y(4);
            byte[] bArr3 = Y3.a;
            int i4 = Y3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            Y3.c = i4 + 4;
            w(x() + 4);
        } else {
            throw new IllegalArgumentException(cr3.o("Unexpected code point: 0x", qe9.k(i)));
        }
        return this;
    }

    @Override // o.td0
    public long O(bi7 bi7Var) {
        cr3.f(bi7Var, "source");
        long j = 0;
        while (true) {
            long read = bi7Var.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (read == -1) {
                return j;
            }
            j += read;
        }
    }

    public final ByteString U(int i) {
        if (i == 0) {
            return ByteString.EMPTY;
        }
        qe9.b(x(), 0L, i);
        k17 k17Var = this.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            cr3.c(k17Var);
            int i5 = k17Var.c;
            int i6 = k17Var.b;
            if (i5 != i6) {
                i3 += i5 - i6;
                i4++;
                k17Var = k17Var.f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i4];
        int[] iArr = new int[i4 * 2];
        k17 k17Var2 = this.a;
        int i7 = 0;
        while (i2 < i) {
            cr3.c(k17Var2);
            bArr[i7] = k17Var2.a;
            i2 += k17Var2.c - k17Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = k17Var2.b;
            k17Var2.d = true;
            i7++;
            k17Var2 = k17Var2.f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public final k17 Y(int i) {
        boolean z = true;
        if ((i < 1 || i > 8192) ? false : false) {
            k17 k17Var = this.a;
            if (k17Var == null) {
                k17 c2 = p17.c();
                this.a = c2;
                c2.g = c2;
                c2.f = c2;
                return c2;
            }
            cr3.c(k17Var);
            k17 k17Var2 = k17Var.g;
            cr3.c(k17Var2);
            if (k17Var2.c + i <= 8192 && k17Var2.e) {
                return k17Var2;
            }
            return k17Var2.c(p17.c());
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    @Override // o.td0
    /* renamed from: Z */
    public qd0 p0(ByteString byteString) {
        cr3.f(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    public final void a() {
        skip(x());
    }

    /* renamed from: b */
    public qd0 clone() {
        return f();
    }

    public final long c() {
        long x = x();
        if (x == 0) {
            return 0L;
        }
        k17 k17Var = this.a;
        cr3.c(k17Var);
        k17 k17Var2 = k17Var.g;
        cr3.c(k17Var2);
        int i = k17Var2.c;
        if (i < 8192 && k17Var2.e) {
            x -= i - k17Var2.b;
        }
        return x;
    }

    @Override // o.td0
    /* renamed from: d0 */
    public qd0 write(byte[] bArr) {
        cr3.f(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // o.ud0
    public int e(qj5 qj5Var) {
        cr3.f(qj5Var, "options");
        int f = le9.f(this, qj5Var, false, 2, null);
        if (f == -1) {
            return -1;
        }
        skip(qj5Var.d()[f].size());
        return f;
    }

    @Override // o.td0
    /* renamed from: e0 */
    public qd0 write(byte[] bArr, int i, int i2) {
        cr3.f(bArr, "source");
        long j = i2;
        qe9.b(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            k17 Y = Y(1);
            int min = Math.min(i3 - i, 8192 - Y.c);
            int i4 = i + min;
            ut.d(bArr, Y.a, Y.c, i, i4);
            Y.c += min;
            i = i4;
        }
        w(x() + j);
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qd0) {
            qd0 qd0Var = (qd0) obj;
            if (x() == qd0Var.x()) {
                if (x() == 0) {
                    return true;
                }
                k17 k17Var = this.a;
                cr3.c(k17Var);
                k17 k17Var2 = qd0Var.a;
                cr3.c(k17Var2);
                int i = k17Var.b;
                int i2 = k17Var2.b;
                long j = 0;
                loop0: while (j < x()) {
                    long min = Math.min(k17Var.c - i, k17Var2.c - i2);
                    if (0 < min) {
                        long j2 = 0;
                        while (true) {
                            j2++;
                            int i3 = i + 1;
                            int i4 = i2 + 1;
                            if (k17Var.a[i] != k17Var2.a[i2]) {
                                break loop0;
                            } else if (j2 >= min) {
                                i = i3;
                                i2 = i4;
                                break;
                            } else {
                                i = i3;
                                i2 = i4;
                            }
                        }
                    }
                    if (i == k17Var.c) {
                        k17Var = k17Var.f;
                        cr3.c(k17Var);
                        i = k17Var.b;
                    }
                    if (i2 == k17Var2.c) {
                        k17Var2 = k17Var2.f;
                        cr3.c(k17Var2);
                        i2 = k17Var2.b;
                    }
                    j += min;
                }
                return true;
            }
        }
        return false;
    }

    @Override // o.ud0
    public boolean exhausted() {
        if (this.b == 0) {
            return true;
        }
        return false;
    }

    public final qd0 f() {
        qd0 qd0Var = new qd0();
        if (x() != 0) {
            k17 k17Var = this.a;
            cr3.c(k17Var);
            k17 d = k17Var.d();
            qd0Var.a = d;
            d.g = d;
            d.f = d;
            for (k17 k17Var2 = k17Var.f; k17Var2 != k17Var; k17Var2 = k17Var2.f) {
                k17 k17Var3 = d.g;
                cr3.c(k17Var3);
                cr3.c(k17Var2);
                k17Var3.c(k17Var2.d());
            }
            qd0Var.w(x());
        }
        return qd0Var;
    }

    public final qd0 g(qd0 qd0Var, long j, long j2) {
        cr3.f(qd0Var, "out");
        qe9.b(x(), j, j2);
        if (j2 != 0) {
            qd0Var.w(qd0Var.x() + j2);
            k17 k17Var = this.a;
            while (true) {
                cr3.c(k17Var);
                int i = k17Var.c;
                int i2 = k17Var.b;
                if (j < i - i2) {
                    break;
                }
                j -= i - i2;
                k17Var = k17Var.f;
            }
            while (j2 > 0) {
                cr3.c(k17Var);
                k17 d = k17Var.d();
                int i3 = d.b + ((int) j);
                d.b = i3;
                d.c = Math.min(i3 + ((int) j2), d.c);
                k17 k17Var2 = qd0Var.a;
                if (k17Var2 == null) {
                    d.g = d;
                    d.f = d;
                    qd0Var.a = d;
                } else {
                    cr3.c(k17Var2);
                    k17 k17Var3 = k17Var2.g;
                    cr3.c(k17Var3);
                    k17Var3.c(d);
                }
                j2 -= d.c - d.b;
                k17Var = k17Var.f;
                j = 0;
            }
        }
        return this;
    }

    @Override // o.td0
    /* renamed from: g0 */
    public qd0 writeByte(int i) {
        k17 Y = Y(1);
        byte[] bArr = Y.a;
        int i2 = Y.c;
        Y.c = i2 + 1;
        bArr[i2] = (byte) i;
        w(x() + 1);
        return this;
    }

    @Override // o.ud0
    public void h(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        if (x() >= j) {
            qd0Var.s(this, j);
        } else {
            qd0Var.s(this, x());
            throw new EOFException();
        }
    }

    public int hashCode() {
        k17 k17Var = this.a;
        if (k17Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = k17Var.c;
            for (int i3 = k17Var.b; i3 < i2; i3++) {
                i = (i * 31) + k17Var.a[i3];
            }
            k17Var = k17Var.f;
            cr3.c(k17Var);
        } while (k17Var != this.a);
        return i;
    }

    public long indexOf(byte b2) {
        return indexOf(b2, 0L, Long.MAX_VALUE);
    }

    @Override // o.ud0
    public InputStream inputStream() {
        return new a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // o.ud0
    public long j(ByteString byteString) {
        cr3.f(byteString, "bytes");
        return o(byteString, 0L);
    }

    @Override // o.td0
    /* renamed from: l0 */
    public qd0 writeDecimalLong(long j) {
        boolean z;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return writeByte(48);
        }
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return writeUtf8("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j < 100) {
                    if (j >= 10) {
                        i2 = 2;
                    }
                } else if (j < 1000) {
                    i2 = 3;
                } else {
                    i2 = 4;
                }
            } else if (j < 1000000) {
                if (j < 100000) {
                    i2 = 5;
                } else {
                    i2 = 6;
                }
            } else if (j < 10000000) {
                i2 = 7;
            } else {
                i2 = 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                if (j < 1000000000) {
                    i2 = 9;
                } else {
                    i2 = 10;
                }
            } else if (j < 100000000000L) {
                i2 = 11;
            } else {
                i2 = 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i2 = 13;
            } else if (j < 100000000000000L) {
                i2 = 14;
            } else {
                i2 = 15;
            }
        } else if (j < 100000000000000000L) {
            if (j < 10000000000000000L) {
                i2 = 16;
            } else {
                i2 = 17;
            }
        } else if (j < 1000000000000000000L) {
            i2 = 18;
        } else {
            i2 = 19;
        }
        if (z) {
            i2++;
        }
        k17 Y = Y(i2);
        byte[] bArr = Y.a;
        int i3 = Y.c + i2;
        while (j != 0) {
            long j2 = 10;
            i3--;
            bArr[i3] = le9.b()[(int) (j % j2)];
            j /= j2;
        }
        if (z) {
            bArr[i3 - 1] = (byte) 45;
        }
        Y.c += i2;
        w(x() + i2);
        return this;
    }

    public final byte m(long j) {
        qe9.b(x(), j, 1L);
        k17 k17Var = this.a;
        if (k17Var != null) {
            if (x() - j < j) {
                long x = x();
                while (x > j) {
                    k17Var = k17Var.g;
                    cr3.c(k17Var);
                    x -= k17Var.c - k17Var.b;
                }
                cr3.c(k17Var);
                return k17Var.a[(int) ((k17Var.b + j) - x)];
            }
            long j2 = 0;
            while (true) {
                long j3 = (k17Var.c - k17Var.b) + j2;
                if (j3 > j) {
                    cr3.c(k17Var);
                    return k17Var.a[(int) ((k17Var.b + j) - j2)];
                }
                k17Var = k17Var.f;
                cr3.c(k17Var);
                j2 = j3;
            }
        } else {
            cr3.c(null);
            throw null;
        }
    }

    @Override // o.ud0
    public long n(ByteString byteString) {
        cr3.f(byteString, "targetBytes");
        return r(byteString, 0L);
    }

    @Override // o.td0
    /* renamed from: n0 */
    public qd0 writeHexadecimalUnsignedLong(long j) {
        if (j == 0) {
            return writeByte(48);
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        k17 Y = Y(i);
        byte[] bArr = Y.a;
        int i2 = Y.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = le9.b()[(int) (15 & j)];
            j >>>= 4;
        }
        Y.c += i;
        w(x() + i);
        return this;
    }

    public long o(ByteString byteString, long j) {
        boolean z;
        boolean z2;
        cr3.f(byteString, "bytes");
        if (byteString.size() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            long j2 = 0;
            if (j >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                k17 k17Var = this.a;
                if (k17Var != null) {
                    if (x() - j < j) {
                        long x = x();
                        while (x > j) {
                            k17Var = k17Var.g;
                            cr3.c(k17Var);
                            x -= k17Var.c - k17Var.b;
                        }
                        byte[] internalArray$okio = byteString.internalArray$okio();
                        byte b2 = internalArray$okio[0];
                        int size = byteString.size();
                        long x2 = (x() - size) + 1;
                        k17 k17Var2 = k17Var;
                        long j3 = x;
                        long j4 = j;
                        while (j3 < x2) {
                            byte[] bArr = k17Var2.a;
                            long j5 = j4;
                            int min = (int) Math.min(k17Var2.c, (k17Var2.b + x2) - j3);
                            int i = (int) ((k17Var2.b + j5) - j3);
                            if (i < min) {
                                while (true) {
                                    int i2 = i + 1;
                                    if (bArr[i] == b2 && le9.c(k17Var2, i2, internalArray$okio, 1, size)) {
                                        return (i - k17Var2.b) + j3;
                                    }
                                    if (i2 >= min) {
                                        break;
                                    }
                                    i = i2;
                                }
                            }
                            j3 += k17Var2.c - k17Var2.b;
                            k17Var2 = k17Var2.f;
                            cr3.c(k17Var2);
                            j4 = j3;
                        }
                    } else {
                        while (true) {
                            long j6 = (k17Var.c - k17Var.b) + j2;
                            if (j6 > j) {
                                break;
                            }
                            k17Var = k17Var.f;
                            cr3.c(k17Var);
                            j2 = j6;
                        }
                        byte[] internalArray$okio2 = byteString.internalArray$okio();
                        byte b3 = internalArray$okio2[0];
                        int size2 = byteString.size();
                        long x3 = (x() - size2) + 1;
                        long j7 = j2;
                        long j8 = j;
                        while (j7 < x3) {
                            byte[] bArr2 = k17Var.a;
                            long j9 = x3;
                            int min2 = (int) Math.min(k17Var.c, (k17Var.b + x3) - j7);
                            int i3 = (int) ((k17Var.b + j8) - j7);
                            if (i3 < min2) {
                                while (true) {
                                    int i4 = i3 + 1;
                                    if (bArr2[i3] == b3 && le9.c(k17Var, i4, internalArray$okio2, 1, size2)) {
                                        return (i3 - k17Var.b) + j7;
                                    }
                                    if (i4 >= min2) {
                                        break;
                                    }
                                    i3 = i4;
                                }
                            }
                            j7 += k17Var.c - k17Var.b;
                            k17Var = k17Var.f;
                            cr3.c(k17Var);
                            j8 = j7;
                            x3 = j9;
                        }
                    }
                }
                return -1L;
            }
            throw new IllegalArgumentException(cr3.o("fromIndex < 0: ", Long.valueOf(j)).toString());
        }
        throw new IllegalArgumentException("bytes is empty".toString());
    }

    @Override // o.td0
    /* renamed from: o0 */
    public qd0 writeInt(int i) {
        k17 Y = Y(4);
        byte[] bArr = Y.a;
        int i2 = Y.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        Y.c = i2 + 4;
        w(x() + 4);
        return this;
    }

    public OutputStream outputStream() {
        return new b();
    }

    @Override // o.ud0
    public boolean p(long j, ByteString byteString) {
        cr3.f(byteString, "bytes");
        return t(j, byteString, 0, byteString.size());
    }

    @Override // o.ud0
    public ud0 peek() {
        return se5.d(new tn5(this));
    }

    @Override // o.td0
    /* renamed from: q0 */
    public qd0 writeIntLe(int i) {
        return writeInt(qe9.g(i));
    }

    public long r(ByteString byteString, long j) {
        boolean z;
        int i;
        int i2;
        cr3.f(byteString, "targetBytes");
        long j2 = 0;
        if (j >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            k17 k17Var = this.a;
            if (k17Var == null) {
                return -1L;
            }
            if (x() - j < j) {
                j2 = x();
                while (j2 > j) {
                    k17Var = k17Var.g;
                    cr3.c(k17Var);
                    j2 -= k17Var.c - k17Var.b;
                }
                if (byteString.size() == 2) {
                    byte b2 = byteString.getByte(0);
                    byte b3 = byteString.getByte(1);
                    while (j2 < x()) {
                        byte[] bArr = k17Var.a;
                        i = (int) ((k17Var.b + j) - j2);
                        int i3 = k17Var.c;
                        while (i < i3) {
                            byte b4 = bArr[i];
                            if (b4 != b2 && b4 != b3) {
                                i++;
                            }
                            i2 = k17Var.b;
                        }
                        j2 += k17Var.c - k17Var.b;
                        k17Var = k17Var.f;
                        cr3.c(k17Var);
                        j = j2;
                    }
                    return -1L;
                }
                byte[] internalArray$okio = byteString.internalArray$okio();
                while (j2 < x()) {
                    byte[] bArr2 = k17Var.a;
                    i = (int) ((k17Var.b + j) - j2);
                    int i4 = k17Var.c;
                    while (i < i4) {
                        byte b5 = bArr2[i];
                        int length = internalArray$okio.length;
                        int i5 = 0;
                        while (i5 < length) {
                            byte b6 = internalArray$okio[i5];
                            i5++;
                            if (b5 == b6) {
                                i2 = k17Var.b;
                            }
                        }
                        i++;
                    }
                    j2 += k17Var.c - k17Var.b;
                    k17Var = k17Var.f;
                    cr3.c(k17Var);
                    j = j2;
                }
                return -1L;
            }
            while (true) {
                long j3 = (k17Var.c - k17Var.b) + j2;
                if (j3 > j) {
                    break;
                }
                k17Var = k17Var.f;
                cr3.c(k17Var);
                j2 = j3;
            }
            if (byteString.size() == 2) {
                byte b7 = byteString.getByte(0);
                byte b8 = byteString.getByte(1);
                while (j2 < x()) {
                    byte[] bArr3 = k17Var.a;
                    i = (int) ((k17Var.b + j) - j2);
                    int i6 = k17Var.c;
                    while (i < i6) {
                        byte b9 = bArr3[i];
                        if (b9 != b7 && b9 != b8) {
                            i++;
                        }
                        i2 = k17Var.b;
                    }
                    j2 += k17Var.c - k17Var.b;
                    k17Var = k17Var.f;
                    cr3.c(k17Var);
                    j = j2;
                }
                return -1L;
            }
            byte[] internalArray$okio2 = byteString.internalArray$okio();
            while (j2 < x()) {
                byte[] bArr4 = k17Var.a;
                i = (int) ((k17Var.b + j) - j2);
                int i7 = k17Var.c;
                while (i < i7) {
                    byte b10 = bArr4[i];
                    int length2 = internalArray$okio2.length;
                    int i8 = 0;
                    while (i8 < length2) {
                        byte b11 = internalArray$okio2[i8];
                        i8++;
                        if (b10 == b11) {
                            i2 = k17Var.b;
                        }
                    }
                    i++;
                }
                j2 += k17Var.c - k17Var.b;
                k17Var = k17Var.f;
                cr3.c(k17Var);
                j = j2;
            }
            return -1L;
            return (i - i2) + j2;
        }
        throw new IllegalArgumentException(cr3.o("fromIndex < 0: ", Long.valueOf(j)).toString());
    }

    public qd0 r0(long j) {
        k17 Y = Y(8);
        byte[] bArr = Y.a;
        int i = Y.c;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        Y.c = i + 8;
        w(x() + 8);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        cr3.f(byteBuffer, "sink");
        k17 k17Var = this.a;
        if (k17Var == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), k17Var.c - k17Var.b);
        byteBuffer.put(k17Var.a, k17Var.b, min);
        int i = k17Var.b + min;
        k17Var.b = i;
        this.b -= min;
        if (i == k17Var.c) {
            this.a = k17Var.b();
            p17.b(k17Var);
        }
        return min;
    }

    @Override // o.ud0
    public byte readByte() {
        if (x() != 0) {
            k17 k17Var = this.a;
            cr3.c(k17Var);
            int i = k17Var.b;
            int i2 = k17Var.c;
            int i3 = i + 1;
            byte b2 = k17Var.a[i];
            w(x() - 1);
            if (i3 == i2) {
                this.a = k17Var.b();
                p17.b(k17Var);
            } else {
                k17Var.b = i3;
            }
            return b2;
        }
        throw new EOFException();
    }

    @Override // o.ud0
    public byte[] readByteArray() {
        return readByteArray(x());
    }

    @Override // o.ud0
    public ByteString readByteString() {
        return readByteString(x());
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
        w(x() - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009b, code lost:
        if (r2 == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009d, code lost:
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009f, code lost:
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a0, code lost:
        if (r1 >= r14) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00aa, code lost:
        if (x() == 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ac, code lost:
        if (r2 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ae, code lost:
        r1 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b1, code lost:
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d6, code lost:
        throw new java.lang.NumberFormatException(r1 + " but was 0x" + o.qe9.j(m(0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dc, code lost:
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00dd, code lost:
        if (r2 == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e1, code lost:
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return r8;
     */
    @Override // o.ud0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readDecimalLong() {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.qd0.readDecimalLong():long");
    }

    @Override // o.ud0
    public void readFully(byte[] bArr) {
        cr3.f(bArr, "sink");
        int i = 0;
        while (i < bArr.length) {
            int read = read(bArr, i, bArr.length - i);
            if (read != -1) {
                i += read;
            } else {
                throw new EOFException();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098 A[EDGE_INSN: B:42:0x0098->B:37:0x0098 ?: BREAK  , SYNTHETIC] */
    @Override // o.ud0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readHexadecimalUnsignedLong() {
        /*
            r15 = this;
            long r0 = r15.x()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La2
            r0 = 0
            r4 = r2
            r1 = 0
        Ld:
            o.k17 r6 = r15.a
            o.cr3.c(r6)
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L18:
            if (r8 >= r9) goto L84
            r10 = r7[r8]
            r11 = 48
            byte r11 = (byte) r11
            if (r10 < r11) goto L29
            r12 = 57
            byte r12 = (byte) r12
            if (r10 > r12) goto L29
            int r11 = r10 - r11
            goto L43
        L29:
            r11 = 97
            byte r11 = (byte) r11
            if (r10 < r11) goto L38
            r12 = 102(0x66, float:1.43E-43)
            byte r12 = (byte) r12
            if (r10 > r12) goto L38
        L33:
            int r11 = r10 - r11
            int r11 = r11 + 10
            goto L43
        L38:
            r11 = 65
            byte r11 = (byte) r11
            if (r10 < r11) goto L70
            r12 = 70
            byte r12 = (byte) r12
            if (r10 > r12) goto L70
            goto L33
        L43:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L53
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L18
        L53:
            o.qd0 r0 = new o.qd0
            r0.<init>()
            o.qd0 r0 = r0.writeHexadecimalUnsignedLong(r4)
            o.qd0 r0 = r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r0.readUtf8()
            java.lang.String r0 = o.cr3.o(r2, r0)
            r1.<init>(r0)
            throw r1
        L70:
            if (r0 == 0) goto L74
            r1 = 1
            goto L84
        L74:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r2 = o.qe9.j(r10)
            java.lang.String r1 = o.cr3.o(r1, r2)
            r0.<init>(r1)
            throw r0
        L84:
            if (r8 != r9) goto L90
            o.k17 r7 = r6.b()
            r15.a = r7
            o.p17.b(r6)
            goto L92
        L90:
            r6.b = r8
        L92:
            if (r1 != 0) goto L98
            o.k17 r6 = r15.a
            if (r6 != 0) goto Ld
        L98:
            long r1 = r15.x()
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.w(r1)
            return r4
        La2:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o.qd0.readHexadecimalUnsignedLong():long");
    }

    @Override // o.ud0
    public int readInt() {
        if (x() >= 4) {
            k17 k17Var = this.a;
            cr3.c(k17Var);
            int i = k17Var.b;
            int i2 = k17Var.c;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = k17Var.a;
            int i3 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24);
            int i4 = i + 3;
            int i5 = i + 4;
            int i6 = (bArr[i4] & 255) | i3 | ((bArr[i + 2] & 255) << 8);
            w(x() - 4);
            if (i5 == i2) {
                this.a = k17Var.b();
                p17.b(k17Var);
            } else {
                k17Var.b = i5;
            }
            return i6;
        }
        throw new EOFException();
    }

    @Override // o.ud0
    public int readIntLe() {
        return qe9.g(readInt());
    }

    @Override // o.ud0
    public long readLong() {
        if (x() >= 8) {
            k17 k17Var = this.a;
            cr3.c(k17Var);
            int i = k17Var.b;
            int i2 = k17Var.c;
            if (i2 - i < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = k17Var.a;
            long j = ((bArr[i + 3] & 255) << 32) | ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40);
            int i3 = i + 7;
            int i4 = i + 8;
            long j2 = j | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8) | (bArr[i3] & 255);
            w(x() - 8);
            if (i4 == i2) {
                this.a = k17Var.b();
                p17.b(k17Var);
            } else {
                k17Var.b = i4;
            }
            return j2;
        }
        throw new EOFException();
    }

    @Override // o.ud0
    public long readLongLe() {
        return qe9.h(readLong());
    }

    @Override // o.ud0
    public short readShort() {
        if (x() >= 2) {
            k17 k17Var = this.a;
            cr3.c(k17Var);
            int i = k17Var.b;
            int i2 = k17Var.c;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = k17Var.a;
            int i3 = i + 1;
            int i4 = i + 2;
            int i5 = (bArr[i3] & 255) | ((bArr[i] & 255) << 8);
            w(x() - 2);
            if (i4 == i2) {
                this.a = k17Var.b();
                p17.b(k17Var);
            } else {
                k17Var.b = i4;
            }
            return (short) i5;
        }
        throw new EOFException();
    }

    public short readShortLe() {
        return qe9.i(readShort());
    }

    @Override // o.ud0
    public String readString(Charset charset) {
        cr3.f(charset, "charset");
        return readString(this.b, charset);
    }

    public String readUtf8() {
        return readString(this.b, gl0.b);
    }

    public int readUtf8CodePoint() {
        int i;
        int i2;
        int i3;
        if (x() != 0) {
            byte m = m(0L);
            int i4 = 1;
            if ((m & 128) == 0) {
                i = m & Byte.MAX_VALUE;
                i2 = 1;
                i3 = 0;
            } else if ((m & 224) == 192) {
                i = m & 31;
                i2 = 2;
                i3 = 128;
            } else if ((m & 240) == 224) {
                i = m & 15;
                i2 = 3;
                i3 = 2048;
            } else if ((m & 248) == 240) {
                i = m & 7;
                i2 = 4;
                i3 = 65536;
            } else {
                skip(1L);
                return 65533;
            }
            long j = i2;
            if (x() >= j) {
                if (1 < i2) {
                    while (true) {
                        int i5 = i4 + 1;
                        long j2 = i4;
                        byte m2 = m(j2);
                        if ((m2 & 192) == 128) {
                            i = (i << 6) | (m2 & 63);
                            if (i5 >= i2) {
                                break;
                            }
                            i4 = i5;
                        } else {
                            skip(j2);
                            return 65533;
                        }
                    }
                }
                skip(j);
                if (i > 1114111) {
                    return 65533;
                }
                if ((55296 <= i && i <= 57343) || i < i3) {
                    return 65533;
                }
                return i;
            }
            throw new EOFException("size < " + i2 + ": " + x() + " (to read code point prefixed 0x" + qe9.j(m) + ')');
        }
        throw new EOFException();
    }

    @Override // o.ud0
    public String readUtf8Line() {
        long indexOf = indexOf((byte) 10);
        if (indexOf != -1) {
            return le9.d(this, indexOf);
        }
        if (x() != 0) {
            return readUtf8(x());
        }
        return null;
    }

    @Override // o.ud0
    public String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // o.ud0
    public boolean request(long j) {
        if (this.b >= j) {
            return true;
        }
        return false;
    }

    @Override // o.ud0
    public void require(long j) {
        if (this.b >= j) {
            return;
        }
        throw new EOFException();
    }

    @Override // o.zc7
    public void s(qd0 qd0Var, long j) {
        boolean z;
        k17 k17Var;
        k17 k17Var2;
        int i;
        cr3.f(qd0Var, "source");
        if (qd0Var != this) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            qe9.b(qd0Var.x(), 0L, j);
            while (j > 0) {
                k17 k17Var3 = qd0Var.a;
                cr3.c(k17Var3);
                int i2 = k17Var3.c;
                cr3.c(qd0Var.a);
                if (j < i2 - k17Var.b) {
                    k17 k17Var4 = this.a;
                    if (k17Var4 != null) {
                        cr3.c(k17Var4);
                        k17Var2 = k17Var4.g;
                    } else {
                        k17Var2 = null;
                    }
                    if (k17Var2 != null && k17Var2.e) {
                        long j2 = k17Var2.c + j;
                        if (k17Var2.d) {
                            i = 0;
                        } else {
                            i = k17Var2.b;
                        }
                        if (j2 - i <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                            k17 k17Var5 = qd0Var.a;
                            cr3.c(k17Var5);
                            k17Var5.g(k17Var2, (int) j);
                            qd0Var.w(qd0Var.x() - j);
                            w(x() + j);
                            return;
                        }
                    }
                    k17 k17Var6 = qd0Var.a;
                    cr3.c(k17Var6);
                    qd0Var.a = k17Var6.e((int) j);
                }
                k17 k17Var7 = qd0Var.a;
                cr3.c(k17Var7);
                long j3 = k17Var7.c - k17Var7.b;
                qd0Var.a = k17Var7.b();
                k17 k17Var8 = this.a;
                if (k17Var8 == null) {
                    this.a = k17Var7;
                    k17Var7.g = k17Var7;
                    k17Var7.f = k17Var7;
                } else {
                    cr3.c(k17Var8);
                    k17 k17Var9 = k17Var8.g;
                    cr3.c(k17Var9);
                    k17Var9.c(k17Var7).a();
                }
                qd0Var.w(qd0Var.x() - j3);
                w(x() + j3);
                j -= j3;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // o.ud0
    public long s0(zc7 zc7Var) {
        cr3.f(zc7Var, "sink");
        long x = x();
        if (x > 0) {
            zc7Var.s(this, x);
        }
        return x;
    }

    @Override // o.ud0
    public void skip(long j) {
        while (j > 0) {
            k17 k17Var = this.a;
            if (k17Var != null) {
                int min = (int) Math.min(j, k17Var.c - k17Var.b);
                long j2 = min;
                w(x() - j2);
                j -= j2;
                int i = k17Var.b + min;
                k17Var.b = i;
                if (i == k17Var.c) {
                    this.a = k17Var.b();
                    p17.b(k17Var);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public boolean t(long j, ByteString byteString, int i, int i2) {
        cr3.f(byteString, "bytes");
        if (j < 0 || i < 0 || i2 < 0 || x() - j < i2 || byteString.size() - i < i2) {
            return false;
        }
        if (i2 > 0) {
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (m(i3 + j) != byteString.getByte(i3 + i)) {
                    return false;
                }
                if (i4 >= i2) {
                    break;
                }
                i3 = i4;
            }
        }
        return true;
    }

    @Override // o.bi7
    public l38 timeout() {
        return l38.e;
    }

    public String toString() {
        return y().toString();
    }

    public final c u(c cVar) {
        cr3.f(cVar, "unsafeCursor");
        return le9.a(this, cVar);
    }

    public final void w(long j) {
        this.b = j;
    }

    @Override // o.td0
    /* renamed from: w0 */
    public qd0 writeLongLe(long j) {
        return r0(qe9.h(j));
    }

    public final long x() {
        return this.b;
    }

    @Override // o.td0
    /* renamed from: x0 */
    public qd0 writeShort(int i) {
        k17 Y = Y(2);
        byte[] bArr = Y.a;
        int i2 = Y.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        Y.c = i2 + 2;
        w(x() + 2);
        return this;
    }

    public final ByteString y() {
        boolean z;
        if (x() <= 2147483647L) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return U((int) x());
        }
        throw new IllegalStateException(cr3.o("size > Int.MAX_VALUE: ", Long.valueOf(x())).toString());
    }

    public qd0 y0(String str, int i, int i2, Charset charset) {
        boolean z;
        boolean z2;
        cr3.f(str, "string");
        cr3.f(charset, "charset");
        boolean z3 = true;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i2 >= i) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i2 > str.length()) {
                    z3 = false;
                }
                if (z3) {
                    if (cr3.a(charset, gl0.b)) {
                        return writeUtf8(str, i, i2);
                    }
                    String substring = str.substring(i, i2);
                    cr3.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    if (substring != null) {
                        byte[] bytes = substring.getBytes(charset);
                        cr3.e(bytes, "(this as java.lang.String).getBytes(charset)");
                        return write(bytes, 0, bytes.length);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i2 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i2 + " < " + i).toString());
        }
        throw new IllegalArgumentException(cr3.o("beginIndex < 0: ", Integer.valueOf(i)).toString());
    }

    @Override // o.td0
    /* renamed from: z0 */
    public qd0 writeString(String str, Charset charset) {
        cr3.f(str, "string");
        cr3.f(charset, "charset");
        return y0(str, 0, str.length(), charset);
    }

    /* loaded from: classes5.dex */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(qd0.this.x(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (qd0.this.x() > 0) {
                return qd0.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return qd0.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            cr3.f(bArr, "sink");
            return qd0.this.read(bArr, i, i2);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public long indexOf(byte b2, long j) {
        return indexOf(b2, j, Long.MAX_VALUE);
    }

    @Override // o.ud0
    public byte[] readByteArray(long j) {
        if (j >= 0 && j <= 2147483647L) {
            if (x() >= j) {
                byte[] bArr = new byte[(int) j];
                readFully(bArr);
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(cr3.o("byteCount: ", Long.valueOf(j)).toString());
    }

    @Override // o.ud0
    public ByteString readByteString(long j) {
        if (j >= 0 && j <= 2147483647L) {
            if (x() >= j) {
                if (j >= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
                    ByteString U = U((int) j);
                    skip(j);
                    return U;
                }
                return new ByteString(readByteArray(j));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(cr3.o("byteCount: ", Long.valueOf(j)).toString());
    }

    public String readString(long j, Charset charset) {
        cr3.f(charset, "charset");
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i >= 0 && j <= 2147483647L) {
            if (this.b >= j) {
                if (i == 0) {
                    return "";
                }
                k17 k17Var = this.a;
                cr3.c(k17Var);
                int i2 = k17Var.b;
                if (i2 + j > k17Var.c) {
                    return new String(readByteArray(j), charset);
                }
                int i3 = (int) j;
                String str = new String(k17Var.a, i2, i3, charset);
                int i4 = k17Var.b + i3;
                k17Var.b = i4;
                this.b -= j;
                if (i4 == k17Var.c) {
                    this.a = k17Var.b();
                    p17.b(k17Var);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(cr3.o("byteCount: ", Long.valueOf(j)).toString());
    }

    @Override // o.ud0
    public String readUtf8(long j) {
        return readString(j, gl0.b);
    }

    @Override // o.ud0
    public String readUtf8LineStrict(long j) {
        if (j >= 0) {
            long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
            byte b2 = (byte) 10;
            long indexOf = indexOf(b2, 0L, j2);
            if (indexOf != -1) {
                return le9.d(this, indexOf);
            }
            if (j2 < x() && m(j2 - 1) == ((byte) 13) && m(j2) == b2) {
                return le9.d(this, j2);
            }
            qd0 qd0Var = new qd0();
            g(qd0Var, 0L, Math.min(32, x()));
            throw new EOFException("\\n not found: limit=" + Math.min(x(), j) + " content=" + qd0Var.readByteString().hex() + (char) 8230);
        }
        throw new IllegalArgumentException(cr3.o("limit < 0: ", Long.valueOf(j)).toString());
    }

    public long indexOf(byte b2, long j, long j2) {
        k17 k17Var;
        int i;
        long j3 = j;
        long j4 = j2;
        boolean z = false;
        long j5 = 0;
        if (0 <= j3 && j3 <= j4) {
            z = true;
        }
        if (z) {
            if (j4 > x()) {
                j4 = x();
            }
            long j6 = j4;
            if (j3 == j6 || (k17Var = this.a) == null) {
                return -1L;
            }
            if (x() - j3 < j3) {
                j5 = x();
                while (j5 > j3) {
                    k17Var = k17Var.g;
                    cr3.c(k17Var);
                    j5 -= k17Var.c - k17Var.b;
                }
                while (j5 < j6) {
                    byte[] bArr = k17Var.a;
                    int min = (int) Math.min(k17Var.c, (k17Var.b + j6) - j5);
                    i = (int) ((k17Var.b + j3) - j5);
                    while (i < min) {
                        if (bArr[i] != b2) {
                            i++;
                        }
                    }
                    j5 += k17Var.c - k17Var.b;
                    k17Var = k17Var.f;
                    cr3.c(k17Var);
                    j3 = j5;
                }
                return -1L;
            }
            while (true) {
                long j7 = (k17Var.c - k17Var.b) + j5;
                if (j7 > j3) {
                    break;
                }
                k17Var = k17Var.f;
                cr3.c(k17Var);
                j5 = j7;
            }
            while (j5 < j6) {
                byte[] bArr2 = k17Var.a;
                int min2 = (int) Math.min(k17Var.c, (k17Var.b + j6) - j5);
                i = (int) ((k17Var.b + j3) - j5);
                while (i < min2) {
                    if (bArr2[i] != b2) {
                        i++;
                    }
                }
                j5 += k17Var.c - k17Var.b;
                k17Var = k17Var.f;
                cr3.c(k17Var);
                j3 = j5;
            }
            return -1L;
            return (i - k17Var.b) + j5;
        }
        throw new IllegalArgumentException(("size=" + x() + " fromIndex=" + j3 + " toIndex=" + j4).toString());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        cr3.f(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            k17 Y = Y(1);
            int min = Math.min(i, 8192 - Y.c);
            byteBuffer.get(Y.a, Y.c, min);
            i -= min;
            Y.c += min;
        }
        this.b += remaining;
        return remaining;
    }

    public int read(byte[] bArr, int i, int i2) {
        cr3.f(bArr, "sink");
        qe9.b(bArr.length, i, i2);
        k17 k17Var = this.a;
        if (k17Var == null) {
            return -1;
        }
        int min = Math.min(i2, k17Var.c - k17Var.b);
        byte[] bArr2 = k17Var.a;
        int i3 = k17Var.b;
        ut.d(bArr2, bArr, i, i3, i3 + min);
        k17Var.b += min;
        w(x() - min);
        if (k17Var.b == k17Var.c) {
            this.a = k17Var.b();
            p17.b(k17Var);
        }
        return min;
    }

    @Override // o.bi7
    public long read(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "sink");
        if (j >= 0) {
            if (x() == 0) {
                return -1L;
            }
            if (j > x()) {
                j = x();
            }
            qd0Var.s(this, j);
            return j;
        }
        throw new IllegalArgumentException(cr3.o("byteCount < 0: ", Long.valueOf(j)).toString());
    }

    @Override // o.ud0
    public qd0 A() {
        return this;
    }

    @Override // o.ud0
    public qd0 buffer() {
        return this;
    }

    @Override // o.bi7, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // o.td0, o.zc7, java.io.Flushable
    public void flush() {
    }

    @Override // o.td0
    /* renamed from: k */
    public qd0 emit() {
        return this;
    }

    @Override // o.td0
    /* renamed from: l */
    public qd0 emitCompleteSegments() {
        return this;
    }
}
