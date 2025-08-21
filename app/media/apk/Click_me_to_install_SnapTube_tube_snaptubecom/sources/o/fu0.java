package o;

import io.protostuff.ProtobufException;
import io.protostuff.UninitializedMessageException;
import java.io.DataInput;
import java.io.InputStream;
import java.util.ArrayList;
import o.jq7;
/* loaded from: classes5.dex */
public final class fu0 implements pm3 {
    public final byte[] a;
    public int b;
    public int c;
    public int d;
    public final InputStream e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final boolean j;
    public int k;

    public fu0(InputStream inputStream, boolean z) {
        this(inputStream, new byte[4096], 0, 0, z);
    }

    private void d() {
        if (this.g == 0 && l49.b(this.f) == 2) {
            int q = q();
            if (q >= 0) {
                this.g = g() + q;
                return;
            }
            throw ProtobufException.negativeSize();
        }
    }

    private Object j(Object obj, vu6 vu6Var) {
        if (obj == null) {
            obj = vu6Var.newMessage();
        }
        vu6Var.mergeFrom(this, obj);
        if (vu6Var.isInitialized(obj)) {
            e(0);
            return obj;
        }
        throw new UninitializedMessageException(obj, vu6Var);
    }

    public static int r(DataInput dataInput, byte b) {
        int i = b & Byte.MAX_VALUE;
        int i2 = 7;
        while (i2 < 32) {
            byte readByte = dataInput.readByte();
            i |= (readByte & Byte.MAX_VALUE) << i2;
            if ((readByte & 128) == 0) {
                return i;
            }
            i2 += 7;
        }
        while (i2 < 64) {
            if ((dataInput.readByte() & 128) == 0) {
                return i;
            }
            i2 += 7;
        }
        throw ProtobufException.malformedVarint();
    }

    @Override // o.pm3
    public void a(int i, vu6 vu6Var) {
        x(this.f);
    }

    @Override // o.pm3
    public int b(vu6 vu6Var) {
        if (h()) {
            this.f = 0;
            return 0;
        } else if (i()) {
            if (this.g >= g()) {
                return this.f >>> 3;
            }
            throw ProtobufException.misreportedSize();
        } else {
            this.g = 0;
            int q = q();
            int i = q >>> 3;
            if (i == 0) {
                if (this.j && 7 == (q & 7)) {
                    this.f = 0;
                    return 0;
                }
                throw ProtobufException.invalidTag();
            } else if (this.j && 4 == (q & 7)) {
                this.f = 0;
                return 0;
            } else {
                this.f = q;
                return i;
            }
        }
    }

    @Override // o.pm3
    public Object c(Object obj, vu6 vu6Var) {
        if (this.j) {
            return j(obj, vu6Var);
        }
        int l = l(q());
        if (obj == null) {
            obj = vu6Var.newMessage();
        }
        vu6Var.mergeFrom(this, obj);
        if (vu6Var.isInitialized(obj)) {
            e(0);
            k(l);
            return obj;
        }
        throw new UninitializedMessageException(obj, vu6Var);
    }

    public void e(int i) {
        if (this.f == i) {
            return;
        }
        throw ProtobufException.invalidEndTag();
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.h + this.d;
    }

    public boolean h() {
        if (this.d != this.b || w(false)) {
            return false;
        }
        return true;
    }

    public boolean i() {
        int i = this.g;
        if (i != 0 && i != g()) {
            return true;
        }
        return false;
    }

    public void k(int i) {
        this.i = i;
        v();
    }

    public int l(int i) {
        if (i >= 0) {
            int i2 = i + this.h + this.d;
            int i3 = this.i;
            if (i2 <= i3) {
                this.i = i2;
                v();
                return i3;
            }
            throw ProtobufException.truncatedMessage();
        }
        throw ProtobufException.negativeSize();
    }

    public byte m() {
        if (this.d == this.b) {
            w(true);
        }
        byte[] bArr = this.a;
        int i = this.d;
        this.d = i + 1;
        return bArr[i];
    }

    public byte[] n(int i) {
        int read;
        if (i >= 0) {
            int i2 = this.h;
            int i3 = this.d;
            int i4 = i2 + i3 + i;
            int i5 = this.i;
            if (i4 <= i5) {
                int i6 = this.b;
                if (i <= i6 - i3) {
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.a, i3, bArr, 0, i);
                    this.d += i;
                    return bArr;
                }
                byte[] bArr2 = this.a;
                if (i < bArr2.length) {
                    byte[] bArr3 = new byte[i];
                    int i7 = i6 - i3;
                    System.arraycopy(bArr2, i3, bArr3, 0, i7);
                    this.d = this.b;
                    w(true);
                    while (true) {
                        int i8 = i - i7;
                        int i9 = this.b;
                        if (i8 > i9) {
                            System.arraycopy(this.a, 0, bArr3, i7, i9);
                            int i10 = this.b;
                            i7 += i10;
                            this.d = i10;
                            w(true);
                        } else {
                            System.arraycopy(this.a, 0, bArr3, i7, i8);
                            this.d = i8;
                            return bArr3;
                        }
                    }
                } else {
                    this.h = i2 + i6;
                    this.d = 0;
                    this.b = 0;
                    int i11 = i6 - i3;
                    int i12 = i - i11;
                    ArrayList<byte[]> arrayList = new ArrayList();
                    while (i12 > 0) {
                        int min = Math.min(i12, this.a.length);
                        byte[] bArr4 = new byte[min];
                        int i13 = 0;
                        while (i13 < min) {
                            InputStream inputStream = this.e;
                            if (inputStream == null) {
                                read = -1;
                            } else {
                                read = inputStream.read(bArr4, i13, min - i13);
                            }
                            if (read != -1) {
                                this.h += read;
                                i13 += read;
                            } else {
                                throw ProtobufException.truncatedMessage();
                            }
                        }
                        i12 -= min;
                        arrayList.add(bArr4);
                    }
                    byte[] bArr5 = new byte[i];
                    System.arraycopy(this.a, i3, bArr5, 0, i11);
                    for (byte[] bArr6 : arrayList) {
                        System.arraycopy(bArr6, 0, bArr5, i11, bArr6.length);
                        i11 += bArr6.length;
                    }
                    return bArr5;
                }
            } else {
                z((i5 - i2) - i3);
                throw ProtobufException.truncatedMessage();
            }
        } else {
            throw ProtobufException.negativeSize();
        }
    }

    public int o() {
        return (m() & 255) | ((m() & 255) << 8) | ((m() & 255) << 16) | ((m() & 255) << 24);
    }

    public long p() {
        byte m = m();
        byte m2 = m();
        return ((m2 & 255) << 8) | (m & 255) | ((m() & 255) << 16) | ((m() & 255) << 24) | ((m() & 255) << 32) | ((m() & 255) << 40) | ((m() & 255) << 48) | ((m() & 255) << 56);
    }

    public int q() {
        int i;
        byte m = m();
        if (m >= 0) {
            return m;
        }
        int i2 = m & Byte.MAX_VALUE;
        byte m2 = m();
        if (m2 >= 0) {
            i = m2 << 7;
        } else {
            i2 |= (m2 & Byte.MAX_VALUE) << 7;
            byte m3 = m();
            if (m3 >= 0) {
                i = m3 << 14;
            } else {
                i2 |= (m3 & Byte.MAX_VALUE) << 14;
                byte m4 = m();
                if (m4 >= 0) {
                    i = m4 << 21;
                } else {
                    int i3 = i2 | ((m4 & Byte.MAX_VALUE) << 21);
                    byte m5 = m();
                    int i4 = i3 | (m5 << 28);
                    if (m5 < 0) {
                        for (int i5 = 0; i5 < 5; i5++) {
                            if (m() >= 0) {
                                return i4;
                            }
                        }
                        throw ProtobufException.malformedVarint();
                    }
                    return i4;
                }
            }
        }
        return i2 | i;
    }

    @Override // o.pm3
    public boolean readBool() {
        d();
        if (q() != 0) {
            return true;
        }
        return false;
    }

    @Override // o.pm3
    public double readDouble() {
        d();
        return Double.longBitsToDouble(p());
    }

    @Override // o.pm3
    public int readEnum() {
        d();
        return q();
    }

    @Override // o.pm3
    public float readFloat() {
        d();
        return Float.intBitsToFloat(o());
    }

    @Override // o.pm3
    public int readInt32() {
        d();
        return q();
    }

    @Override // o.pm3
    public long readInt64() {
        d();
        return s();
    }

    @Override // o.pm3
    public String readString() {
        int q = q();
        int i = this.b;
        int i2 = this.d;
        if (q <= i - i2 && q > 0) {
            String b = jq7.a.b(this.a, i2, q);
            this.d += q;
            return b;
        }
        return jq7.a.a(n(q));
    }

    public long s() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte m = m();
            j |= (m & Byte.MAX_VALUE) << i;
            if ((m & 128) == 0) {
                return j;
            }
        }
        throw ProtobufException.malformedVarint();
    }

    public int t() {
        if (h()) {
            this.f = 0;
            return 0;
        }
        int q = q();
        if ((q >>> 3) != 0) {
            this.f = q;
            return q;
        }
        throw ProtobufException.invalidTag();
    }

    public int u() {
        d();
        return q();
    }

    public final void v() {
        int i = this.b + this.c;
        this.b = i;
        int i2 = this.h + i;
        int i3 = this.i;
        if (i2 > i3) {
            int i4 = i2 - i3;
            this.c = i4;
            this.b = i - i4;
            return;
        }
        this.c = 0;
    }

    public final boolean w(boolean z) {
        int read;
        int i = this.d;
        int i2 = this.b;
        if (i >= i2) {
            int i3 = this.h;
            if (i3 + i2 == this.i) {
                if (!z) {
                    return false;
                }
                throw ProtobufException.truncatedMessage();
            }
            this.h = i3 + i2;
            this.d = 0;
            InputStream inputStream = this.e;
            if (inputStream == null) {
                read = -1;
            } else {
                read = inputStream.read(this.a);
            }
            this.b = read;
            if (read != 0 && read >= -1) {
                if (read == -1) {
                    this.b = 0;
                    if (!z) {
                        return false;
                    }
                    throw ProtobufException.truncatedMessage();
                }
                v();
                int i4 = this.h + this.b + this.c;
                if (i4 <= this.k && i4 >= 0) {
                    return true;
                }
                throw ProtobufException.sizeLimitExceeded();
            }
            throw new IllegalStateException("InputStream#read(byte[]) returned invalid result: " + this.b + "\nThe InputStream implementation is buggy.");
        }
        throw new IllegalStateException("refillBuffer() called when buffer wasn't empty.");
    }

    public boolean x(int i) {
        int b = l49.b(i);
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b == 5) {
                                o();
                                return true;
                            }
                            throw ProtobufException.invalidWireType();
                        }
                        return false;
                    }
                    y();
                    e(l49.c(l49.a(i), 4));
                    return true;
                }
                z(q());
                return true;
            }
            p();
            return true;
        }
        readInt32();
        return true;
    }

    public void y() {
        int t;
        do {
            t = t();
            if (t == 0) {
                return;
            }
        } while (x(t));
    }

    public void z(int i) {
        if (i >= 0) {
            int i2 = this.h;
            int i3 = this.d;
            int i4 = i2 + i3 + i;
            int i5 = this.i;
            if (i4 <= i5) {
                int i6 = this.b;
                if (i <= i6 - i3) {
                    this.d = i3 + i;
                    return;
                }
                int i7 = i6 - i3;
                this.d = i6;
                w(true);
                while (true) {
                    int i8 = i - i7;
                    int i9 = this.b;
                    if (i8 > i9) {
                        i7 += i9;
                        this.d = i9;
                        w(true);
                    } else {
                        this.d = i8;
                        return;
                    }
                }
            } else {
                z((i5 - i2) - i3);
                throw ProtobufException.truncatedMessage();
            }
        } else {
            throw ProtobufException.negativeSize();
        }
    }

    public fu0(InputStream inputStream, byte[] bArr, boolean z) {
        this(inputStream, bArr, 0, 0, z);
    }

    public fu0(InputStream inputStream, byte[] bArr, int i, int i2, boolean z) {
        this.g = 0;
        this.i = Integer.MAX_VALUE;
        this.k = 67108864;
        this.a = bArr;
        this.b = i2;
        this.d = i;
        this.h = -i;
        this.e = inputStream;
        this.j = z;
    }
}
