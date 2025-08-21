package io.protostuff;

import java.io.IOException;
import o.f34;
import o.h69;
import o.jq7;
import o.nz;
import o.rp3;
import o.sp7;
/* loaded from: classes5.dex */
public enum WriteSink {
    BUFFERED { // from class: io.protostuff.WriteSink.1
        @Override // io.protostuff.WriteSink
        public f34 drain(h69 h69Var, f34 f34Var) throws IOException {
            return new f34(h69Var.d, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeByte(byte b, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c++;
            if (f34Var.c == f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            byte[] bArr = f34Var.a;
            int i = f34Var.c;
            f34Var.c = i + 1;
            bArr[i] = b;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeByteArray(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) throws IOException {
            if (i2 == 0) {
                return f34Var;
            }
            h69Var.c += i2;
            byte[] bArr2 = f34Var.a;
            int length = bArr2.length;
            int i3 = f34Var.c;
            int i4 = length - i3;
            if (i2 > i4) {
                if (h69Var.d + i4 < i2) {
                    if (i4 == 0) {
                        return new f34(h69Var.d, new f34(bArr, i, i2 + i, f34Var));
                    }
                    return new f34(f34Var, new f34(bArr, i, i2 + i, f34Var));
                }
                System.arraycopy(bArr, i, bArr2, i3, i4);
                f34Var.c += i4;
                f34 f34Var2 = new f34(h69Var.d, f34Var);
                int i5 = i2 - i4;
                System.arraycopy(bArr, i + i4, f34Var2.a, 0, i5);
                f34Var2.c += i5;
                return f34Var2;
            }
            System.arraycopy(bArr, i, bArr2, i3, i2);
            f34Var.c += i2;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeByteArrayB64(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) throws IOException {
            return nz.a(bArr, i, i2, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt16(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 2;
            if (f34Var.c + 2 > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            rp3.a(i, f34Var.a, f34Var.c);
            f34Var.c += 2;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt16LE(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 2;
            if (f34Var.c + 2 > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            rp3.b(i, f34Var.a, f34Var.c);
            f34Var.c += 2;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt32(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 4;
            if (f34Var.c + 4 > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            rp3.c(i, f34Var.a, f34Var.c);
            f34Var.c += 4;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt32LE(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 4;
            if (f34Var.c + 4 > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            rp3.d(i, f34Var.a, f34Var.c);
            f34Var.c += 4;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt64(long j, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 8;
            if (f34Var.c + 8 > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            rp3.e(j, f34Var.a, f34Var.c);
            f34Var.c += 8;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt64LE(long j, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 8;
            if (f34Var.c + 8 > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            rp3.f(j, f34Var.a, f34Var.c);
            f34Var.c += 8;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrAscii(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.g(charSequence, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromDouble(double d, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.h(d, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromFloat(float f, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.j(f, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromInt(int i, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.k(i, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromLong(long j, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.l(j, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrUTF8(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.o(charSequence, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.p(charSequence, z, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrUTF8VarDelimited(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException {
            return jq7.s(charSequence, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeVarInt32(int i, h69 h69Var, f34 f34Var) throws IOException {
            while (true) {
                h69Var.c++;
                if (f34Var.c == f34Var.a.length) {
                    f34Var = new f34(h69Var.d, f34Var);
                }
                if ((i & (-128)) == 0) {
                    byte[] bArr = f34Var.a;
                    int i2 = f34Var.c;
                    f34Var.c = i2 + 1;
                    bArr[i2] = (byte) i;
                    return f34Var;
                }
                byte[] bArr2 = f34Var.a;
                int i3 = f34Var.c;
                f34Var.c = i3 + 1;
                bArr2[i3] = (byte) ((i & 127) | 128);
                i >>>= 7;
            }
        }

        @Override // io.protostuff.WriteSink
        public f34 writeVarInt64(long j, h69 h69Var, f34 f34Var) throws IOException {
            while (true) {
                h69Var.c++;
                if (f34Var.c == f34Var.a.length) {
                    f34Var = new f34(h69Var.d, f34Var);
                }
                if (((-128) & j) == 0) {
                    byte[] bArr = f34Var.a;
                    int i = f34Var.c;
                    f34Var.c = i + 1;
                    bArr[i] = (byte) j;
                    return f34Var;
                }
                byte[] bArr2 = f34Var.a;
                int i2 = f34Var.c;
                f34Var.c = i2 + 1;
                bArr2[i2] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    },
    STREAMED { // from class: io.protostuff.WriteSink.2
        @Override // io.protostuff.WriteSink
        public f34 drain(h69 h69Var, f34 f34Var) throws IOException {
            byte[] bArr = f34Var.a;
            int i = f34Var.b;
            f34Var.c = h69Var.j(bArr, i, f34Var.c - i);
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeByte(byte b, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c++;
            int i = f34Var.c;
            byte[] bArr = f34Var.a;
            if (i == bArr.length) {
                int i2 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i2, i - i2);
            }
            byte[] bArr2 = f34Var.a;
            int i3 = f34Var.c;
            f34Var.c = i3 + 1;
            bArr2[i3] = b;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeByteArray(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) throws IOException {
            if (i2 == 0) {
                return f34Var;
            }
            h69Var.c += i2;
            int i3 = f34Var.c;
            int i4 = i3 + i2;
            byte[] bArr2 = f34Var.a;
            if (i4 > bArr2.length) {
                int i5 = f34Var.b;
                f34Var.c = h69Var.k(bArr2, i5, i3 - i5, bArr, i, i2);
                return f34Var;
            }
            System.arraycopy(bArr, i, bArr2, i3, i2);
            f34Var.c += i2;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeByteArrayB64(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) throws IOException {
            return nz.c(bArr, i, i2, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt16(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 2;
            int i2 = f34Var.c;
            int i3 = i2 + 2;
            byte[] bArr = f34Var.a;
            if (i3 > bArr.length) {
                int i4 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i4, i2 - i4);
            }
            rp3.a(i, f34Var.a, f34Var.c);
            f34Var.c += 2;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt16LE(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 2;
            int i2 = f34Var.c;
            int i3 = i2 + 2;
            byte[] bArr = f34Var.a;
            if (i3 > bArr.length) {
                int i4 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i4, i2 - i4);
            }
            rp3.b(i, f34Var.a, f34Var.c);
            f34Var.c += 2;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt32(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 4;
            int i2 = f34Var.c;
            int i3 = i2 + 4;
            byte[] bArr = f34Var.a;
            if (i3 > bArr.length) {
                int i4 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i4, i2 - i4);
            }
            rp3.c(i, f34Var.a, f34Var.c);
            f34Var.c += 4;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt32LE(int i, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 4;
            int i2 = f34Var.c;
            int i3 = i2 + 4;
            byte[] bArr = f34Var.a;
            if (i3 > bArr.length) {
                int i4 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i4, i2 - i4);
            }
            rp3.d(i, f34Var.a, f34Var.c);
            f34Var.c += 4;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt64(long j, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 8;
            int i = f34Var.c;
            int i2 = i + 8;
            byte[] bArr = f34Var.a;
            if (i2 > bArr.length) {
                int i3 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i3, i - i3);
            }
            rp3.e(j, f34Var.a, f34Var.c);
            f34Var.c += 8;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeInt64LE(long j, h69 h69Var, f34 f34Var) throws IOException {
            h69Var.c += 8;
            int i = f34Var.c;
            int i2 = i + 8;
            byte[] bArr = f34Var.a;
            if (i2 > bArr.length) {
                int i3 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i3, i - i3);
            }
            rp3.f(j, f34Var.a, f34Var.c);
            f34Var.c += 8;
            return f34Var;
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrAscii(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.b(charSequence, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromDouble(double d, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.c(d, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromFloat(float f, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.d(f, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromInt(int i, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.e(i, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrFromLong(long j, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.f(j, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrUTF8(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.g(charSequence, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.h(charSequence, z, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeStrUTF8VarDelimited(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException {
            return sp7.k(charSequence, h69Var, f34Var);
        }

        @Override // io.protostuff.WriteSink
        public f34 writeVarInt32(int i, h69 h69Var, f34 f34Var) throws IOException {
            while (true) {
                h69Var.c++;
                int i2 = f34Var.c;
                byte[] bArr = f34Var.a;
                if (i2 == bArr.length) {
                    int i3 = f34Var.b;
                    f34Var.c = h69Var.j(bArr, i3, i2 - i3);
                }
                if ((i & (-128)) == 0) {
                    byte[] bArr2 = f34Var.a;
                    int i4 = f34Var.c;
                    f34Var.c = i4 + 1;
                    bArr2[i4] = (byte) i;
                    return f34Var;
                }
                byte[] bArr3 = f34Var.a;
                int i5 = f34Var.c;
                f34Var.c = i5 + 1;
                bArr3[i5] = (byte) ((i & 127) | 128);
                i >>>= 7;
            }
        }

        @Override // io.protostuff.WriteSink
        public f34 writeVarInt64(long j, h69 h69Var, f34 f34Var) throws IOException {
            while (true) {
                h69Var.c++;
                int i = f34Var.c;
                byte[] bArr = f34Var.a;
                if (i == bArr.length) {
                    int i2 = f34Var.b;
                    f34Var.c = h69Var.j(bArr, i2, i - i2);
                }
                if (((-128) & j) == 0) {
                    byte[] bArr2 = f34Var.a;
                    int i3 = f34Var.c;
                    f34Var.c = i3 + 1;
                    bArr2[i3] = (byte) j;
                    return f34Var;
                }
                byte[] bArr3 = f34Var.a;
                int i4 = f34Var.c;
                f34Var.c = i4 + 1;
                bArr3[i4] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    };

    public abstract f34 drain(h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeByte(byte b, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeByteArray(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) throws IOException;

    public final f34 writeByteArray(byte[] bArr, h69 h69Var, f34 f34Var) throws IOException {
        return writeByteArray(bArr, 0, bArr.length, h69Var, f34Var);
    }

    public abstract f34 writeByteArrayB64(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) throws IOException;

    public final f34 writeByteArrayB64(byte[] bArr, h69 h69Var, f34 f34Var) throws IOException {
        return writeByteArrayB64(bArr, 0, bArr.length, h69Var, f34Var);
    }

    public final f34 writeDouble(double d, h69 h69Var, f34 f34Var) throws IOException {
        return writeInt64(Double.doubleToRawLongBits(d), h69Var, f34Var);
    }

    public final f34 writeDoubleLE(double d, h69 h69Var, f34 f34Var) throws IOException {
        return writeInt64LE(Double.doubleToRawLongBits(d), h69Var, f34Var);
    }

    public final f34 writeFloat(float f, h69 h69Var, f34 f34Var) throws IOException {
        return writeInt32(Float.floatToRawIntBits(f), h69Var, f34Var);
    }

    public final f34 writeFloatLE(float f, h69 h69Var, f34 f34Var) throws IOException {
        return writeInt32LE(Float.floatToRawIntBits(f), h69Var, f34Var);
    }

    public abstract f34 writeInt16(int i, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeInt16LE(int i, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeInt32(int i, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeInt32LE(int i, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeInt64(long j, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeInt64LE(long j, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrAscii(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrFromDouble(double d, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrFromFloat(float f, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrFromInt(int i, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrFromLong(long j, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrUTF8(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrUTF8FixedDelimited(CharSequence charSequence, boolean z, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeStrUTF8VarDelimited(CharSequence charSequence, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeVarInt32(int i, h69 h69Var, f34 f34Var) throws IOException;

    public abstract f34 writeVarInt64(long j, h69 h69Var, f34 f34Var) throws IOException;
}
