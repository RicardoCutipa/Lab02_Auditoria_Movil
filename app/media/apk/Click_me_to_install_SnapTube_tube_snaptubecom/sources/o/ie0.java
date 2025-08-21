package o;

import io.protostuff.ProtobufException;
import io.protostuff.UninitializedMessageException;
import o.jq7;
/* loaded from: classes5.dex */
public final class ie0 implements pm3 {
    public final byte[] a;
    public int b;
    public int c;
    public int d = 0;
    public int e = 0;
    public final boolean f;

    public ie0(byte[] bArr, int i, int i2, boolean z) {
        this.a = bArr;
        this.b = i;
        this.c = i + i2;
        this.f = z;
    }

    @Override // o.pm3
    public void a(int i, vu6 vu6Var) {
        o(this.d);
    }

    @Override // o.pm3
    public int b(vu6 vu6Var) {
        if (this.b == this.c) {
            this.d = 0;
            return 0;
        } else if (g()) {
            if (this.e >= this.b) {
                return this.d >>> 3;
            }
            throw ProtobufException.misreportedSize();
        } else {
            this.e = 0;
            int k = k();
            int i = k >>> 3;
            if (i == 0) {
                if (this.f && 7 == (k & 7)) {
                    this.d = 0;
                    return 0;
                }
                throw ProtobufException.invalidTag();
            } else if (this.f && 4 == (k & 7)) {
                this.d = 0;
                return 0;
            } else {
                this.d = k;
                return i;
            }
        }
    }

    @Override // o.pm3
    public Object c(Object obj, vu6 vu6Var) {
        if (this.f) {
            return h(obj, vu6Var);
        }
        int k = k();
        if (k >= 0) {
            int i = this.c;
            this.c = this.b + k;
            if (obj == null) {
                obj = vu6Var.newMessage();
            }
            vu6Var.mergeFrom(this, obj);
            if (vu6Var.isInitialized(obj)) {
                e(0);
                this.c = i;
                return obj;
            }
            throw new UninitializedMessageException(obj, vu6Var);
        }
        throw ProtobufException.negativeSize();
    }

    public final void d() {
        if (this.e == 0 && l49.b(this.d) == 2) {
            int k = k();
            if (k >= 0) {
                int i = this.b;
                if (i + k <= this.c) {
                    this.e = i + k;
                    return;
                }
                throw ProtobufException.misreportedSize();
            }
            throw ProtobufException.negativeSize();
        }
    }

    public void e(int i) {
        if (this.d == i) {
            return;
        }
        throw ProtobufException.invalidEndTag();
    }

    public int f() {
        return this.d;
    }

    public boolean g() {
        int i = this.e;
        if (i != 0 && i != this.b) {
            return true;
        }
        return false;
    }

    public final Object h(Object obj, vu6 vu6Var) {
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

    public int i() {
        byte[] bArr = this.a;
        int i = this.b;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
        this.b = i + 4;
        return ((b4 & 255) << 24) | (b & 255) | ((b2 & 255) << 8) | ((b3 & 255) << 16);
    }

    public long j() {
        byte[] bArr = this.a;
        int i = this.b;
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
        byte b5 = bArr[i + 4];
        byte b6 = bArr[i + 5];
        byte b7 = bArr[i + 6];
        byte b8 = bArr[i + 7];
        this.b = i + 8;
        return ((b2 & 255) << 8) | (b & 255) | ((b3 & 255) << 16) | ((b4 & 255) << 24) | ((b5 & 255) << 32) | ((b6 & 255) << 40) | ((b7 & 255) << 48) | ((b8 & 255) << 56);
    }

    public int k() {
        int i;
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        byte b = bArr[i2];
        if (b >= 0) {
            return b;
        }
        int i4 = b & Byte.MAX_VALUE;
        int i5 = i2 + 2;
        this.b = i5;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            return (b2 << 7) | i4;
        }
        int i6 = ((b2 & Byte.MAX_VALUE) << 7) | i4;
        int i7 = i2 + 3;
        this.b = i7;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            i = b3 << 14;
        } else {
            i6 |= (b3 & Byte.MAX_VALUE) << 14;
            int i8 = i2 + 4;
            this.b = i8;
            byte b4 = bArr[i7];
            if (b4 >= 0) {
                i = b4 << 21;
            } else {
                this.b = i2 + 5;
                byte b5 = bArr[i8];
                int i9 = (b5 << 28) | i6 | ((b4 & Byte.MAX_VALUE) << 21);
                if (b5 < 0) {
                    for (int i10 = 0; i10 < 5; i10++) {
                        byte[] bArr2 = this.a;
                        int i11 = this.b;
                        this.b = i11 + 1;
                        if (bArr2[i11] >= 0) {
                            return i9;
                        }
                    }
                    throw ProtobufException.malformedVarint();
                }
                return i9;
            }
        }
        return i | i6;
    }

    public long l() {
        byte[] bArr = this.a;
        int i = this.b;
        int i2 = 0;
        long j = 0;
        while (i2 < 64) {
            int i3 = i + 1;
            byte b = bArr[i];
            j |= (b & Byte.MAX_VALUE) << i2;
            if ((b & 128) == 0) {
                this.b = i3;
                return j;
            }
            i2 += 7;
            i = i3;
        }
        throw ProtobufException.malformedVarint();
    }

    public int m() {
        if (this.b == this.c) {
            this.d = 0;
            return 0;
        }
        int k = k();
        if ((k >>> 3) != 0) {
            this.d = k;
            return k;
        }
        throw ProtobufException.invalidTag();
    }

    public int n() {
        d();
        return k();
    }

    public boolean o(int i) {
        int b = l49.b(i);
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b != 4) {
                            if (b == 5) {
                                i();
                                return true;
                            }
                            throw ProtobufException.invalidWireType();
                        }
                        return false;
                    }
                    p();
                    e(l49.c(l49.a(i), 4));
                    return true;
                }
                int k = k();
                if (k >= 0) {
                    this.b += k;
                    return true;
                }
                throw ProtobufException.negativeSize();
            }
            j();
            return true;
        }
        readInt32();
        return true;
    }

    public void p() {
        int m;
        do {
            m = m();
            if (m == 0) {
                return;
            }
        } while (o(m));
    }

    @Override // o.pm3
    public boolean readBool() {
        d();
        byte[] bArr = this.a;
        int i = this.b;
        this.b = i + 1;
        if (bArr[i] != 0) {
            return true;
        }
        return false;
    }

    @Override // o.pm3
    public double readDouble() {
        d();
        return Double.longBitsToDouble(j());
    }

    @Override // o.pm3
    public int readEnum() {
        d();
        return k();
    }

    @Override // o.pm3
    public float readFloat() {
        d();
        return Float.intBitsToFloat(i());
    }

    @Override // o.pm3
    public int readInt32() {
        d();
        return k();
    }

    @Override // o.pm3
    public long readInt64() {
        d();
        return l();
    }

    @Override // o.pm3
    public String readString() {
        int k = k();
        if (k >= 0) {
            int i = this.b;
            if (i + k <= this.c) {
                this.b = i + k;
                return jq7.a.b(this.a, i, k);
            }
            throw ProtobufException.misreportedSize();
        }
        throw ProtobufException.negativeSize();
    }
}
