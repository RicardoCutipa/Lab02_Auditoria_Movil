package o;

import androidx.room.RoomDatabase;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.UTFDataFormatException;
import java.io.UnsupportedEncodingException;
/* loaded from: classes5.dex */
public abstract class jq7 {
    public static final int[] a = {9, 99, RoomDatabase.MAX_BIND_PARAMETER_CNT, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
    public static final char[] b = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    public static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    public static final byte[] e = {45, 50, 49, 52, 55, 52, 56, 51, 54, 52, 56};
    public static final byte[] f = {45, 57, 50, 50, 51, 51, 55, 50, 48, 51, 54, 56, 53, 52, 55, 55, 53, 56, 48, 56};

    /* loaded from: classes5.dex */
    public static final class a {
        public static final boolean a = Boolean.getBoolean("io.protostuff.cesu8_compat");

        public static String a(byte[] bArr) {
            return b(bArr, 0, bArr.length);
        }

        public static String b(byte[] bArr, int i, int i2) {
            try {
                String str = new String(bArr, i, i2, "UTF-8");
                if (a && str.indexOf(65533) != -1) {
                    try {
                        return c(bArr, i, i2);
                    } catch (UTFDataFormatException unused) {
                    }
                }
                return str;
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException(e);
            }
        }

        public static String c(byte[] bArr, int i, int i2) {
            char[] cArr = new char[i2];
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = bArr[i + i3] & 255;
                if (i5 > 127) {
                    break;
                }
                cArr[i4] = (char) i5;
                i3++;
                i4++;
            }
            while (i3 < i2) {
                byte b = bArr[i + i3];
                int i6 = b & 255;
                int i7 = i6 >> 4;
                if (i7 <= 7) {
                    cArr[i4] = (char) i6;
                    i3++;
                    i4++;
                } else if (i7 != 12 && i7 != 13) {
                    if (i7 == 14) {
                        int i8 = i3 + 3;
                        if (i8 <= i2) {
                            int i9 = i + i8;
                            byte b2 = bArr[i9 - 2];
                            byte b3 = bArr[i9 - 1];
                            if ((b2 & 192) == 128 && (b3 & 192) == 128) {
                                cArr[i4] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
                                i4++;
                                i3 = i8;
                            } else {
                                throw new UTFDataFormatException("Malformed input around byte " + (i3 + 2));
                            }
                        } else {
                            throw new UTFDataFormatException("Malformed input: Partial character at end");
                        }
                    } else if ((i6 >> 3) == 30) {
                        i3 += 4;
                        if (i3 <= i2) {
                            int i10 = i + i3;
                            int i11 = ((b & 7) << 18) | ((bArr[i10 - 3] & 63) << 12) | ((bArr[i10 - 2] & 63) << 6) | (bArr[i10 - 1] & 63);
                            int i12 = i4 + 1;
                            cArr[i4] = jq7.a(i11);
                            i4 += 2;
                            cArr[i12] = jq7.b(i11);
                        } else {
                            throw new UTFDataFormatException("Malformed input: Partial character at end");
                        }
                    } else {
                        throw new UTFDataFormatException("Malformed input at byte " + i3);
                    }
                } else {
                    i3 += 2;
                    if (i3 <= i2) {
                        byte b4 = bArr[(i + i3) - 1];
                        if ((b4 & 192) == 128) {
                            cArr[i4] = (char) (((b & 31) << 6) | (b4 & 63));
                            i4++;
                        } else {
                            throw new UTFDataFormatException("Malformed input around byte " + i3);
                        }
                    } else {
                        throw new UTFDataFormatException("Malformed input: Partial character at end");
                    }
                }
            }
            return new String(cArr, 0, i4);
        }
    }

    public static char a(int i) {
        return (char) ((i >>> 10) + 55232);
    }

    public static char b(int i) {
        return (char) ((i & 1023) + 56320);
    }

    public static void c(int i, int i2, int i3, byte[] bArr) {
        int i4;
        int i5 = i2 + i3;
        if (i < 0) {
            i = -i;
            i4 = 45;
        } else {
            i4 = 0;
        }
        while (i >= 65536) {
            int i6 = i / 100;
            int i7 = i - (((i6 << 6) + (i6 << 5)) + (i6 << 2));
            bArr[i5 - 1] = (byte) c[i7];
            i5 -= 2;
            bArr[i5] = (byte) b[i7];
            i = i6;
        }
        while (true) {
            int i8 = (52429 * i) >>> 19;
            int i9 = i5 - 1;
            bArr[i9] = (byte) d[i - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            }
            i = i8;
            i5 = i9;
        }
        if (i4 != 0) {
            bArr[i5 - 2] = (byte) i4;
        }
    }

    public static void d(long j, int i, int i2, byte[] bArr) {
        int i3;
        int i4 = i + i2;
        if (j < 0) {
            j = -j;
            i3 = 45;
        } else {
            i3 = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i5 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            bArr[i4 - 1] = (byte) c[i5];
            i4 -= 2;
            bArr[i4] = (byte) b[i5];
            j = j2;
        }
        int i6 = (int) j;
        while (i6 >= 65536) {
            int i7 = i6 / 100;
            int i8 = i6 - (((i7 << 6) + (i7 << 5)) + (i7 << 2));
            bArr[i4 - 1] = (byte) c[i8];
            i4 -= 2;
            bArr[i4] = (byte) b[i8];
            i6 = i7;
        }
        while (true) {
            int i9 = (52429 * i6) >>> 19;
            int i10 = i4 - 1;
            bArr[i10] = (byte) d[i6 - ((i9 << 3) + (i9 << 1))];
            if (i9 == 0) {
                break;
            }
            i6 = i9;
            i4 = i10;
        }
        if (i3 != 0) {
            bArr[i4 - 2] = (byte) i3;
        }
    }

    public static int e(int i) {
        int i2 = 0;
        while (i > a[i2]) {
            i2++;
        }
        return i2 + 1;
    }

    public static int f(long j) {
        long j2 = 10;
        for (int i = 1; i < 19; i++) {
            if (j < j2) {
                return i;
            }
            j2 *= 10;
        }
        return 19;
    }

    public static f34 g(CharSequence charSequence, h69 h69Var, f34 f34Var) {
        int length = charSequence.length();
        if (length == 0) {
            return f34Var;
        }
        byte[] bArr = f34Var.a;
        int i = f34Var.c;
        int length2 = bArr.length;
        h69Var.c += length;
        int i2 = 0;
        if (i + length > length2) {
            int i3 = 0;
            while (i3 < length) {
                if (i == length2) {
                    f34Var.c = i;
                    int i4 = h69Var.d;
                    byte[] bArr2 = new byte[i4];
                    f34Var = new f34(bArr2, 0, f34Var);
                    length2 = i4;
                    bArr = bArr2;
                    i = 0;
                }
                bArr[i] = (byte) charSequence.charAt(i3);
                i3++;
                i++;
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

    public static f34 h(double d2, h69 h69Var, f34 f34Var) {
        return g(Double.toString(d2), h69Var, f34Var);
    }

    public static void i(int i, byte[] bArr, int i2, boolean z) {
        if (z) {
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) ((i >>> 8) & 255);
            return;
        }
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) i;
    }

    public static f34 j(float f2, h69 h69Var, f34 f34Var) {
        return g(Float.toString(f2), h69Var, f34Var);
    }

    public static f34 k(int i, h69 h69Var, f34 f34Var) {
        int e2;
        if (i == Integer.MIN_VALUE) {
            byte[] bArr = e;
            int length = bArr.length;
            if (f34Var.c + length > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            System.arraycopy(bArr, 0, f34Var.a, f34Var.c, length);
            f34Var.c += length;
            h69Var.c += length;
            return f34Var;
        }
        if (i < 0) {
            e2 = e(-i) + 1;
        } else {
            e2 = e(i);
        }
        if (f34Var.c + e2 > f34Var.a.length) {
            f34Var = new f34(h69Var.d, f34Var);
        }
        c(i, f34Var.c, e2, f34Var.a);
        f34Var.c += e2;
        h69Var.c += e2;
        return f34Var;
    }

    public static f34 l(long j, h69 h69Var, f34 f34Var) {
        int f2;
        if (j == Long.MIN_VALUE) {
            byte[] bArr = f;
            int length = bArr.length;
            if (f34Var.c + length > f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            System.arraycopy(bArr, 0, f34Var.a, f34Var.c, length);
            f34Var.c += length;
            h69Var.c += length;
            return f34Var;
        }
        if (j < 0) {
            f2 = f(-j) + 1;
        } else {
            f2 = f(j);
        }
        if (f34Var.c + f2 > f34Var.a.length) {
            f34Var = new f34(h69Var.d, f34Var);
        }
        d(j, f34Var.c, f2, f34Var.a);
        f34Var.c += f2;
        h69Var.c += f2;
        return f34Var;
    }

    public static f34 m(CharSequence charSequence, int i, int i2, h69 h69Var, f34 f34Var) {
        byte[] bArr = f34Var.a;
        int i3 = f34Var.c;
        int i4 = i3 + i2;
        int i5 = i3;
        while (true) {
            char c2 = 0;
            while (true) {
                if (i == i2) {
                    break;
                }
                int i6 = i + 1;
                char charAt = charSequence.charAt(i);
                if (charAt < 128) {
                    bArr[i5] = (byte) charAt;
                    i5++;
                    c2 = charAt;
                    i = i6;
                } else {
                    c2 = charAt;
                    i = i6;
                    break;
                }
            }
            if (i == i2 && c2 < 128) {
                h69Var.c += i5 - f34Var.c;
                f34Var.c = i5;
                return f34Var;
            } else if (c2 < 2048) {
                i4++;
                if (i4 > bArr.length) {
                    h69Var.c += i5 - f34Var.c;
                    f34Var.c = i5;
                    return n(charSequence, i - 1, i2, bArr, i5, bArr.length, h69Var, f34Var);
                }
                int i7 = i5 + 1;
                bArr[i5] = (byte) (((c2 >> 6) & 31) | PsExtractor.AUDIO_STREAM);
                i5 += 2;
                bArr[i7] = (byte) ((c2 & '?') | 128);
            } else {
                char c3 = c2;
                if (Character.isHighSurrogate(c3) && i < i2 && Character.isLowSurrogate(charSequence.charAt(i))) {
                    i4 += 3;
                    if (i4 > bArr.length) {
                        h69Var.c += i5 - f34Var.c;
                        f34Var.c = i5;
                        return n(charSequence, i - 1, i2, bArr, i5, bArr.length, h69Var, f34Var);
                    }
                    int codePoint = Character.toCodePoint(c3, charSequence.charAt(i));
                    bArr[i5] = (byte) (((codePoint >> 18) & 7) | 240);
                    bArr[i5 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                    int i8 = i5 + 3;
                    bArr[i5 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                    i5 += 4;
                    bArr[i8] = (byte) ((codePoint & 63) | 128);
                    i++;
                } else {
                    i4 += 2;
                    if (i4 > bArr.length) {
                        h69Var.c += i5 - f34Var.c;
                        f34Var.c = i5;
                        return n(charSequence, i - 1, i2, bArr, i5, bArr.length, h69Var, f34Var);
                    }
                    bArr[i5] = (byte) (((c2 >> '\f') & 15) | 224);
                    int i9 = i5 + 2;
                    bArr[i5 + 1] = (byte) (((c2 >> 6) & 63) | 128);
                    i5 += 3;
                    bArr[i9] = (byte) ((c2 & '?') | 128);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a2, code lost:
        r12.c += r10 - r13.c;
        r13.c = r10;
        r9 = r13.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01af, code lost:
        if (r9 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01b1, code lost:
        r11 = r12.d;
        r9 = new byte[r11];
        r13 = new o.f34(r9, 0, r13);
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01bd, code lost:
        r10 = r9.b;
        r9.c = r10;
        r11 = r9.a;
        r13 = r9;
        r9 = r11;
        r11 = r11.length;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static o.f34 n(java.lang.CharSequence r6, int r7, int r8, byte[] r9, int r10, int r11, o.h69 r12, o.f34 r13) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.jq7.n(java.lang.CharSequence, int, int, byte[], int, int, o.h69, o.f34):o.f34");
    }

    public static f34 o(CharSequence charSequence, h69 h69Var, f34 f34Var) {
        int length = charSequence.length();
        if (length == 0) {
            return f34Var;
        }
        int i = f34Var.c;
        int i2 = i + length;
        byte[] bArr = f34Var.a;
        if (i2 > bArr.length) {
            return n(charSequence, 0, length, bArr, i, bArr.length, h69Var, f34Var);
        }
        return m(charSequence, 0, length, h69Var, f34Var);
    }

    public static f34 p(CharSequence charSequence, boolean z, h69 h69Var, f34 f34Var) {
        int i = h69Var.c;
        int length = charSequence.length();
        int i2 = f34Var.c;
        int i3 = i2 + 2;
        byte[] bArr = f34Var.a;
        if (i3 > bArr.length) {
            int i4 = length + 2;
            int i5 = h69Var.d;
            if (i4 <= i5) {
                i4 = i5;
            }
            f34 f34Var2 = new f34(i4, f34Var);
            f34Var2.c = 2;
            if (length == 0) {
                i(0, f34Var2.a, 0, z);
                h69Var.c += 2;
                return f34Var2;
            }
            f34 m = m(charSequence, 0, length, h69Var, f34Var2);
            i(h69Var.c - i, f34Var2.a, 0, z);
            h69Var.c += 2;
            return m;
        } else if (length == 0) {
            i(0, bArr, i2, z);
            f34Var.c = i3;
            h69Var.c += 2;
            return f34Var;
        } else if (i3 + length > bArr.length) {
            f34Var.c = i3;
            f34 n = n(charSequence, 0, length, bArr, i3, bArr.length, h69Var, f34Var);
            i(h69Var.c - i, f34Var.a, i2, z);
            h69Var.c += 2;
            return n;
        } else {
            f34Var.c = i3;
            f34 m2 = m(charSequence, 0, length, h69Var, f34Var);
            i(h69Var.c - i, f34Var.a, i2, z);
            h69Var.c += 2;
            return m2;
        }
    }

    public static f34 q(CharSequence charSequence, int i, int i2, h69 h69Var, f34 f34Var) {
        int i3 = h69Var.c;
        int i4 = f34Var.c;
        byte[] bArr = f34Var.a;
        if (i4 == bArr.length) {
            int i5 = i2 + 1;
            int i6 = h69Var.d;
            if (i5 <= i6) {
                i5 = i6;
            }
            f34 f34Var2 = new f34(i5, f34Var);
            f34Var2.c = 1;
            f34 m = m(charSequence, i, i2, h69Var, f34Var2);
            byte[] bArr2 = f34Var2.a;
            int i7 = h69Var.c;
            bArr2[0] = (byte) (i7 - i3);
            h69Var.c = i7 + 1;
            return m;
        }
        int i8 = i4 + 1;
        if (i8 + i2 > bArr.length) {
            f34Var.c = i8;
            f34 n = n(charSequence, i, i2, bArr, i8, bArr.length, h69Var, f34Var);
            int i9 = h69Var.c;
            bArr[i4] = (byte) (i9 - i3);
            h69Var.c = i9 + 1;
            return n;
        }
        f34Var.c = i8;
        f34 m2 = m(charSequence, i, i2, h69Var, f34Var);
        byte[] bArr3 = f34Var.a;
        int i10 = h69Var.c;
        bArr3[i4] = (byte) (i10 - i3);
        h69Var.c = i10 + 1;
        return m2;
    }

    public static f34 r(CharSequence charSequence, int i, int i2, int i3, int i4, h69 h69Var, f34 f34Var) {
        int i5;
        int i6;
        int i7;
        int i8 = h69Var.c;
        int i9 = f34Var.c;
        int i10 = i9 + i4;
        byte[] bArr = f34Var.a;
        if (i10 > bArr.length) {
            int i11 = i2 + i4;
            int i12 = h69Var.d;
            if (i11 <= i12) {
                i11 = i12;
            }
            f34 f34Var2 = new f34(i11, f34Var);
            int i13 = f34Var2.b;
            int i14 = i13 + i4;
            f34Var2.c = i14;
            f34 m = m(charSequence, i, i2, h69Var, f34Var2);
            int i15 = h69Var.c - i8;
            if (i15 < i3) {
                byte[] bArr2 = f34Var2.a;
                System.arraycopy(bArr2, i14, bArr2, i14 - 1, f34Var2.c - i14);
                i7 = i4 - 1;
                f34Var2.c--;
            } else {
                i7 = i4;
            }
            h69Var.c += i7;
            while (true) {
                i7--;
                if (i7 > 0) {
                    f34Var2.a[i13] = (byte) ((i15 & 127) | 128);
                    i15 >>>= 7;
                    i13++;
                } else {
                    f34Var2.a[i13] = (byte) i15;
                    return m;
                }
            }
        } else if (i10 + i2 > bArr.length) {
            f34Var.c = i10;
            f34 n = n(charSequence, i, i2, bArr, i10, bArr.length, h69Var, f34Var);
            int i16 = h69Var.c - i8;
            if (i16 < i3) {
                byte[] bArr3 = f34Var.a;
                System.arraycopy(bArr3, i10, bArr3, i10 - 1, f34Var.c - i10);
                i6 = i4 - 1;
                f34Var.c--;
            } else {
                i6 = i4;
            }
            h69Var.c += i6;
            while (true) {
                i6--;
                if (i6 > 0) {
                    f34Var.a[i9] = (byte) ((i16 & 127) | 128);
                    i16 >>>= 7;
                    i9++;
                } else {
                    f34Var.a[i9] = (byte) i16;
                    return n;
                }
            }
        } else {
            f34Var.c = i10;
            f34 m2 = m(charSequence, i, i2, h69Var, f34Var);
            int i17 = h69Var.c - i8;
            if (i17 < i3) {
                byte[] bArr4 = f34Var.a;
                System.arraycopy(bArr4, i10, bArr4, i10 - 1, f34Var.c - i10);
                i5 = i4 - 1;
                f34Var.c--;
            } else {
                i5 = i4;
            }
            h69Var.c += i5;
            while (true) {
                i5--;
                if (i5 > 0) {
                    f34Var.a[i9] = (byte) ((i17 & 127) | 128);
                    i17 >>>= 7;
                    i9++;
                } else {
                    f34Var.a[i9] = (byte) i17;
                    return m2;
                }
            }
        }
    }

    public static f34 s(CharSequence charSequence, h69 h69Var, f34 f34Var) {
        int length = charSequence.length();
        if (length == 0) {
            if (f34Var.c == f34Var.a.length) {
                f34Var = new f34(h69Var.d, f34Var);
            }
            byte[] bArr = f34Var.a;
            int i = f34Var.c;
            f34Var.c = i + 1;
            bArr[i] = 0;
            h69Var.c++;
            return f34Var;
        } else if (length < 43) {
            return q(charSequence, 0, length, h69Var, f34Var);
        } else {
            if (length < 5462) {
                return r(charSequence, 0, length, 128, 2, h69Var, f34Var);
            }
            if (length < 699051) {
                return r(charSequence, 0, length, 16384, 3, h69Var, f34Var);
            }
            if (length < 89478486) {
                return r(charSequence, 0, length, 2097152, 4, h69Var, f34Var);
            }
            return r(charSequence, 0, length, 268435456, 5, h69Var, f34Var);
        }
    }
}
