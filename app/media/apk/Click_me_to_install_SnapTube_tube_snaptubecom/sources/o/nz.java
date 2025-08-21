package o;
/* loaded from: classes5.dex */
public abstract class nz {
    public static final byte[] a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] b = new byte[256];

    static {
        for (int i = 0; i < 256; i++) {
            b[i] = -1;
        }
        for (byte b2 = 0; b2 < 64; b2 = (byte) (b2 + 1)) {
            b[a[b2]] = b2;
        }
        b[61] = 0;
    }

    public static f34 a(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) {
        int i3 = ((i2 + 2) / 3) * 4;
        h69Var.c += i3;
        byte[] bArr2 = f34Var.a;
        int length = bArr2.length;
        int i4 = f34Var.c;
        int i5 = length - i4;
        if (i3 > i5) {
            int i6 = i5 / 4;
            if (i6 == 0) {
                int i7 = h69Var.d;
                if (i3 > i7) {
                    byte[] bArr3 = new byte[i3];
                    b(bArr, i, i2, bArr3, 0);
                    return new f34(h69Var.d, new f34(bArr3, 0, i3, f34Var));
                }
                byte[] bArr4 = new byte[i7];
                b(bArr, i, i2, bArr4, 0);
                return new f34(bArr4, 0, i3, f34Var);
            }
            int i8 = i;
            while (true) {
                int i9 = i6 - 1;
                if (i6 <= 0) {
                    break;
                }
                byte b2 = bArr[i8];
                int i10 = i8 + 2;
                byte b3 = bArr[i8 + 1];
                i8 += 3;
                byte b4 = bArr[i10];
                byte[] bArr5 = a;
                bArr2[i4] = bArr5[(b2 >>> 2) & 63];
                bArr2[i4 + 1] = bArr5[((b2 << 4) & 63) | ((b3 >>> 4) & 15)];
                int i11 = i4 + 3;
                bArr2[i4 + 2] = bArr5[((b3 << 2) & 63) | ((b4 >>> 6) & 3)];
                i4 += 4;
                bArr2[i11] = bArr5[b4 & 63];
                i6 = i9;
            }
            int i12 = i2 - (i8 - i);
            int i13 = i3 - (i4 - f34Var.c);
            f34Var.c = i4;
            int i14 = h69Var.d;
            if (i13 > i14) {
                byte[] bArr6 = new byte[i13];
                b(bArr, i8, i12, bArr6, 0);
                return new f34(h69Var.d, new f34(bArr6, 0, i13, f34Var));
            }
            byte[] bArr7 = new byte[i14];
            b(bArr, i8, i12, bArr7, 0);
            return new f34(bArr7, 0, i13, f34Var);
        }
        b(bArr, i, i2, bArr2, i4);
        f34Var.c += i3;
        return f34Var;
    }

    public static void b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4 = i2 % 3;
        int i5 = (i2 - i4) + i;
        while (i < i5) {
            byte b2 = bArr[i];
            int i6 = i + 2;
            byte b3 = bArr[i + 1];
            i += 3;
            byte b4 = bArr[i6];
            byte[] bArr3 = a;
            bArr2[i3] = bArr3[(b2 >>> 2) & 63];
            bArr2[i3 + 1] = bArr3[((b2 << 4) & 63) | ((b3 >>> 4) & 15)];
            int i7 = i3 + 3;
            bArr2[i3 + 2] = bArr3[((b3 << 2) & 63) | ((b4 >>> 6) & 3)];
            i3 += 4;
            bArr2[i7] = bArr3[b4 & 63];
        }
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 2) {
                    int i8 = i + 1;
                    byte b5 = bArr[i];
                    byte b6 = bArr[i8];
                    byte[] bArr4 = a;
                    bArr2[i3] = bArr4[(b5 >>> 2) & 63];
                    bArr2[i3 + 1] = bArr4[((b5 << 4) & 63) | ((b6 >>> 4) & 15)];
                    bArr2[i3 + 2] = bArr4[(b6 << 2) & 63];
                    bArr2[i3 + 3] = 61;
                    return;
                }
                throw new IllegalStateException("should not happen");
            }
            byte b7 = bArr[i];
            byte[] bArr5 = a;
            bArr2[i3] = bArr5[(b7 >>> 2) & 63];
            bArr2[i3 + 1] = bArr5[(b7 << 4) & 63];
            bArr2[i3 + 2] = 61;
            bArr2[i3 + 3] = 61;
        }
    }

    public static f34 c(byte[] bArr, int i, int i2, h69 h69Var, f34 f34Var) {
        int i3 = i;
        int i4 = ((i2 + 2) / 3) * 4;
        h69Var.c += i4;
        byte[] bArr2 = f34Var.a;
        int length = bArr2.length;
        int i5 = f34Var.c;
        int i6 = length - i5;
        if (i4 > i6) {
            int i7 = i2 % 3;
            int i8 = i6 / 4;
            int i9 = (i2 - i7) + i3;
            while (i3 < i9) {
                if (i8 == 0) {
                    int i10 = f34Var.b;
                    i5 = h69Var.j(bArr2, i10, i5 - i10);
                    i8 = (bArr2.length - i5) / 4;
                }
                byte b2 = bArr[i3];
                int i11 = i3 + 2;
                byte b3 = bArr[i3 + 1];
                i3 += 3;
                byte b4 = bArr[i11];
                byte[] bArr3 = a;
                bArr2[i5] = bArr3[(b2 >>> 2) & 63];
                bArr2[i5 + 1] = bArr3[((b2 << 4) & 63) | ((b3 >>> 4) & 15)];
                int i12 = i5 + 3;
                bArr2[i5 + 2] = bArr3[((b3 << 2) & 63) | ((b4 >>> 6) & 3)];
                i5 += 4;
                bArr2[i12] = bArr3[b4 & 63];
                i8--;
            }
            if (i7 != 0) {
                if (i7 != 1) {
                    if (i7 == 2) {
                        if (i8 == 0) {
                            int i13 = f34Var.b;
                            i5 = h69Var.j(bArr2, i13, i5 - i13);
                        }
                        int i14 = i3 + 1;
                        byte b5 = bArr[i3];
                        byte b6 = bArr[i14];
                        byte[] bArr4 = a;
                        bArr2[i5] = bArr4[(b5 >>> 2) & 63];
                        bArr2[i5 + 1] = bArr4[((b5 << 4) & 63) | ((b6 >>> 4) & 15)];
                        int i15 = i5 + 3;
                        bArr2[i5 + 2] = bArr4[(b6 << 2) & 63];
                        i5 += 4;
                        bArr2[i15] = 61;
                    } else {
                        throw new IllegalStateException("should not happen");
                    }
                } else {
                    if (i8 == 0) {
                        int i16 = f34Var.b;
                        i5 = h69Var.j(bArr2, i16, i5 - i16);
                    }
                    byte b7 = bArr[i3];
                    byte[] bArr5 = a;
                    bArr2[i5] = bArr5[(b7 >>> 2) & 63];
                    bArr2[i5 + 1] = bArr5[(b7 << 4) & 63];
                    int i17 = i5 + 3;
                    bArr2[i5 + 2] = 61;
                    i5 += 4;
                    bArr2[i17] = 61;
                }
            }
            f34Var.c = i5;
            return f34Var;
        }
        b(bArr, i3, i2, bArr2, i5);
        f34Var.c += i4;
        return f34Var;
    }
}
