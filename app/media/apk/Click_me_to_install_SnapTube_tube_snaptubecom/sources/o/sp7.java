package o;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
/* loaded from: classes5.dex */
public abstract class sp7 {
    public static void a(f34 f34Var, h69 h69Var) {
        do {
            int i = f34Var.c;
            int i2 = f34Var.b;
            int i3 = i - i2;
            if (i3 > 0) {
                f34Var.c = h69Var.i(f34Var, f34Var.a, i2, i3);
            }
            f34Var = f34Var.d;
        } while (f34Var != null);
    }

    public static f34 b(CharSequence charSequence, h69 h69Var, f34 f34Var) {
        int length = charSequence.length();
        if (length == 0) {
            return f34Var;
        }
        int i = f34Var.c;
        byte[] bArr = f34Var.a;
        int length2 = bArr.length;
        h69Var.c += length;
        int i2 = 0;
        if (i + length > length2) {
            int i3 = f34Var.b;
            int i4 = length2 - i3;
            int i5 = length2 - i;
            int i6 = length - i5;
            while (true) {
                int i7 = i5 - 1;
                if (i5 <= 0) {
                    break;
                }
                bArr[i] = (byte) charSequence.charAt(i2);
                i++;
                i5 = i7;
                i2++;
            }
            i = h69Var.j(bArr, i3, i4);
            while (true) {
                int i8 = i6 - 1;
                if (i6 <= 0) {
                    break;
                }
                if (i == length2) {
                    i = h69Var.j(bArr, i3, i4);
                }
                bArr[i] = (byte) charSequence.charAt(i2);
                i++;
                i6 = i8;
                i2++;
            }
        } else {
            while (i2 < length) {
                bArr[i] = (byte) charSequence.charAt(i2);
                i2++;
                i++;
            }
        }
        f34Var.c = i;
        return f34Var;
    }

    public static f34 c(double d, h69 h69Var, f34 f34Var) {
        return b(Double.toString(d), h69Var, f34Var);
    }

    public static f34 d(float f, h69 h69Var, f34 f34Var) {
        return b(Float.toString(f), h69Var, f34Var);
    }

    public static f34 e(int i, h69 h69Var, f34 f34Var) {
        int e;
        if (i == Integer.MIN_VALUE) {
            byte[] bArr = jq7.e;
            int length = bArr.length;
            h69Var.c += length;
            int i2 = f34Var.c;
            int i3 = i2 + length;
            byte[] bArr2 = f34Var.a;
            if (i3 > bArr2.length) {
                int i4 = f34Var.b;
                f34Var.c = h69Var.j(bArr2, i4, i2 - i4);
            }
            System.arraycopy(bArr, 0, f34Var.a, f34Var.c, length);
            f34Var.c += length;
            return f34Var;
        }
        if (i < 0) {
            e = jq7.e(-i) + 1;
        } else {
            e = jq7.e(i);
        }
        h69Var.c += e;
        int i5 = f34Var.c;
        int i6 = i5 + e;
        byte[] bArr3 = f34Var.a;
        if (i6 > bArr3.length) {
            int i7 = f34Var.b;
            f34Var.c = h69Var.j(bArr3, i7, i5 - i7);
        }
        jq7.c(i, f34Var.c, e, f34Var.a);
        f34Var.c += e;
        return f34Var;
    }

    public static f34 f(long j, h69 h69Var, f34 f34Var) {
        int f;
        if (j == Long.MIN_VALUE) {
            byte[] bArr = jq7.f;
            int length = bArr.length;
            h69Var.c += length;
            int i = f34Var.c;
            int i2 = i + length;
            byte[] bArr2 = f34Var.a;
            if (i2 > bArr2.length) {
                int i3 = f34Var.b;
                f34Var.c = h69Var.j(bArr2, i3, i - i3);
            }
            System.arraycopy(bArr, 0, f34Var.a, f34Var.c, length);
            f34Var.c += length;
            return f34Var;
        }
        if (j < 0) {
            f = jq7.f(-j) + 1;
        } else {
            f = jq7.f(j);
        }
        h69Var.c += f;
        int i4 = f34Var.c;
        int i5 = i4 + f;
        byte[] bArr3 = f34Var.a;
        if (i5 > bArr3.length) {
            int i6 = f34Var.b;
            f34Var.c = h69Var.j(bArr3, i6, i4 - i6);
        }
        jq7.d(j, f34Var.c, f, f34Var.a);
        f34Var.c += f;
        return f34Var;
    }

    public static f34 g(CharSequence charSequence, h69 h69Var, f34 f34Var) {
        int length = charSequence.length();
        if (length == 0) {
            return f34Var;
        }
        byte[] bArr = f34Var.a;
        int length2 = bArr.length;
        int i = f34Var.c;
        int i2 = 0;
        do {
            int i3 = i2 + 1;
            char charAt = charSequence.charAt(i2);
            if (charAt < 128) {
                if (i == length2) {
                    h69Var.c += i - f34Var.c;
                    int i4 = f34Var.b;
                    i = h69Var.j(bArr, i4, i - i4);
                    f34Var.c = i;
                }
                bArr[i] = (byte) charAt;
                i++;
            } else if (charAt < 2048) {
                if (i + 2 > length2) {
                    h69Var.c += i - f34Var.c;
                    int i5 = f34Var.b;
                    i = h69Var.j(bArr, i5, i - i5);
                    f34Var.c = i;
                }
                int i6 = i + 1;
                bArr[i] = (byte) (((charAt >> 6) & 31) | PsExtractor.AUDIO_STREAM);
                i += 2;
                bArr[i6] = (byte) ((charAt & '?') | 128);
            } else if (Character.isHighSurrogate(charAt) && i3 < length && Character.isLowSurrogate(charSequence.charAt(i3))) {
                if (i + 4 > bArr.length) {
                    h69Var.c += i - f34Var.c;
                    int i7 = f34Var.b;
                    i = h69Var.j(bArr, i7, i - i7);
                    f34Var.c = i;
                }
                int codePoint = Character.toCodePoint(charAt, charSequence.charAt(i3));
                bArr[i] = (byte) (((codePoint >> 18) & 7) | 240);
                bArr[i + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                int i8 = i + 3;
                bArr[i + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                i += 4;
                bArr[i8] = (byte) ((codePoint & 63) | 128);
                i2 += 2;
                continue;
            } else {
                if (i + 3 > length2) {
                    h69Var.c += i - f34Var.c;
                    int i9 = f34Var.b;
                    i = h69Var.j(bArr, i9, i - i9);
                    f34Var.c = i;
                }
                bArr[i] = (byte) (((charAt >> '\f') & 15) | 224);
                int i10 = i + 2;
                bArr[i + 1] = (byte) (((charAt >> 6) & 63) | 128);
                i += 3;
                bArr[i10] = (byte) ((charAt & '?') | 128);
            }
            i2 = i3;
            continue;
        } while (i2 < length);
        h69Var.c += i - f34Var.c;
        f34Var.c = i;
        return f34Var;
    }

    public static f34 h(CharSequence charSequence, boolean z, h69 h69Var, f34 f34Var) {
        int i = h69Var.c;
        int length = charSequence.length();
        int i2 = f34Var.c;
        int i3 = i2 + 2;
        int i4 = i3 + length;
        byte[] bArr = f34Var.a;
        if (i4 > bArr.length) {
            int i5 = f34Var.b;
            int j = h69Var.j(bArr, i5, i2 - i5);
            f34Var.c = j;
            int i6 = j + 2;
            if (length == 0) {
                jq7.i(0, f34Var.a, j, z);
                f34Var.c = i6;
                h69Var.c += 2;
                return f34Var;
            }
            int i7 = i6 + length;
            byte[] bArr2 = f34Var.a;
            if (i7 > bArr2.length) {
                f34Var.c = i6;
                jq7.n(charSequence, 0, length, bArr2, i6, bArr2.length, h69Var, f34Var);
                jq7.i(h69Var.c - i, f34Var.a, j, z);
                h69Var.c += 2;
                a(f34Var, h69Var);
                return f34Var;
            }
            i3 = i6;
        } else if (length == 0) {
            jq7.i(0, bArr, i2, z);
            f34Var.c = i3;
            h69Var.c += 2;
            return f34Var;
        }
        f34Var.c = i3;
        f34 m = jq7.m(charSequence, 0, length, h69Var, f34Var);
        jq7.i(h69Var.c - i, f34Var.a, i3 - 2, z);
        h69Var.c += 2;
        if (m != f34Var) {
            a(f34Var, h69Var);
        }
        return f34Var;
    }

    public static f34 i(CharSequence charSequence, int i, int i2, h69 h69Var, f34 f34Var) {
        int i3 = h69Var.c;
        int i4 = f34Var.c;
        int i5 = i4 + 1;
        int i6 = i5 + i2;
        byte[] bArr = f34Var.a;
        if (i6 > bArr.length) {
            int i7 = f34Var.b;
            int j = h69Var.j(bArr, i7, i4 - i7);
            f34Var.c = j;
            i5 = j + 1;
        }
        f34Var.c = i5;
        f34 m = jq7.m(charSequence, i, i2, h69Var, f34Var);
        int i8 = h69Var.c;
        f34Var.a[i5 - 1] = (byte) (i8 - i3);
        h69Var.c = i8 + 1;
        if (m != f34Var) {
            a(f34Var, h69Var);
        }
        return f34Var;
    }

    public static f34 j(CharSequence charSequence, int i, int i2, int i3, int i4, h69 h69Var, f34 f34Var) {
        int i5 = i4;
        int i6 = h69Var.c;
        int i7 = f34Var.c;
        int i8 = i7 + i5;
        int i9 = i8 + i2;
        byte[] bArr = f34Var.a;
        if (i9 > bArr.length) {
            int i10 = f34Var.b;
            int j = h69Var.j(bArr, i10, i7 - i10);
            int i11 = j + i5;
            int i12 = i11 + i2;
            byte[] bArr2 = f34Var.a;
            if (i12 > bArr2.length) {
                f34Var.c = i11;
                jq7.n(charSequence, i, i2, bArr2, i11, bArr2.length, h69Var, f34Var);
                int i13 = h69Var.c;
                int i14 = i13 - i6;
                if (i14 < i3) {
                    int i15 = i5 - 1;
                    h69Var.c = i13 + i15;
                    int i16 = j + 1;
                    int i17 = i16;
                    while (true) {
                        i15--;
                        if (i15 > 0) {
                            f34Var.a[i17] = (byte) ((i14 & 127) | 128);
                            i14 >>>= 7;
                            i17++;
                        } else {
                            byte[] bArr3 = f34Var.a;
                            bArr3[i17] = (byte) i14;
                            f34Var.c = h69Var.i(f34Var, bArr3, i16, f34Var.c - i16);
                            a(f34Var.d, h69Var);
                            return f34Var;
                        }
                    }
                } else {
                    h69Var.c = i13 + i5;
                    while (true) {
                        i5--;
                        if (i5 > 0) {
                            f34Var.a[j] = (byte) ((i14 & 127) | 128);
                            i14 >>>= 7;
                            j++;
                        } else {
                            f34Var.a[j] = (byte) i14;
                            a(f34Var, h69Var);
                            return f34Var;
                        }
                    }
                }
            } else {
                i8 = i11;
                i7 = j;
            }
        }
        f34Var.c = i8;
        f34 m = jq7.m(charSequence, i, i2, h69Var, f34Var);
        int i18 = h69Var.c;
        int i19 = i18 - i6;
        if (i19 < i3) {
            if (m == f34Var && i5 == 2) {
                byte[] bArr4 = f34Var.a;
                System.arraycopy(bArr4, i8, bArr4, i8 - 1, f34Var.c - i8);
                f34Var.c--;
                i5--;
            } else {
                int i20 = i5 - 1;
                h69Var.c = i18 + i20;
                int i21 = i7 + 1;
                int i22 = i21;
                while (true) {
                    i20--;
                    if (i20 <= 0) {
                        break;
                    }
                    f34Var.a[i22] = (byte) ((i19 & 127) | 128);
                    i19 >>>= 7;
                    i22++;
                }
                byte[] bArr5 = f34Var.a;
                bArr5[i22] = (byte) i19;
                int i23 = f34Var.b;
                if (i7 == i23) {
                    f34Var.c = h69Var.i(f34Var, bArr5, i21, f34Var.c - i21);
                } else {
                    f34Var.c = h69Var.k(bArr5, i23, i7 - i23, bArr5, i21, f34Var.c - i21);
                }
                if (m != f34Var) {
                    a(f34Var.d, h69Var);
                }
                return f34Var;
            }
        }
        h69Var.c += i5;
        while (true) {
            i5--;
            if (i5 <= 0) {
                break;
            }
            f34Var.a[i7] = (byte) ((i19 & 127) | 128);
            i19 >>>= 7;
            i7++;
        }
        f34Var.a[i7] = (byte) i19;
        if (m != f34Var) {
            a(f34Var, h69Var);
        }
        return f34Var;
    }

    public static f34 k(CharSequence charSequence, h69 h69Var, f34 f34Var) {
        int length = charSequence.length();
        if (length == 0) {
            int i = f34Var.c;
            byte[] bArr = f34Var.a;
            if (i == bArr.length) {
                int i2 = f34Var.b;
                f34Var.c = h69Var.j(bArr, i2, i - i2);
            }
            byte[] bArr2 = f34Var.a;
            int i3 = f34Var.c;
            f34Var.c = i3 + 1;
            bArr2[i3] = 0;
            h69Var.c++;
            return f34Var;
        } else if (length < 43) {
            return i(charSequence, 0, length, h69Var, f34Var);
        } else {
            if (length < 5462) {
                return j(charSequence, 0, length, 128, 2, h69Var, f34Var);
            }
            if (length < 699051) {
                return j(charSequence, 0, length, 16384, 3, h69Var, f34Var);
            }
            if (length < 89478486) {
                return j(charSequence, 0, length, 2097152, 4, h69Var, f34Var);
            }
            return j(charSequence, 0, length, 268435456, 5, h69Var, f34Var);
        }
    }
}
