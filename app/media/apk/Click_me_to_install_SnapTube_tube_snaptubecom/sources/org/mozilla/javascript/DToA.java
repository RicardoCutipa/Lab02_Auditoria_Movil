package org.mozilla.javascript;

import java.math.BigInteger;
/* loaded from: classes5.dex */
class DToA {
    private static final int Bias = 1023;
    private static final int Bletch = 16;
    private static final int Bndry_mask = 1048575;
    static final int DTOSTR_EXPONENTIAL = 3;
    static final int DTOSTR_FIXED = 2;
    static final int DTOSTR_PRECISION = 4;
    static final int DTOSTR_STANDARD = 0;
    static final int DTOSTR_STANDARD_EXPONENTIAL = 1;
    private static final int Exp_11 = 1072693248;
    private static final int Exp_mask = 2146435072;
    private static final int Exp_mask_shifted = 2047;
    private static final int Exp_msk1 = 1048576;
    private static final long Exp_msk1L = 4503599627370496L;
    private static final int Exp_shift = 20;
    private static final int Exp_shift1 = 20;
    private static final int Exp_shiftL = 52;
    private static final int Frac_mask = 1048575;
    private static final int Frac_mask1 = 1048575;
    private static final long Frac_maskL = 4503599627370495L;
    private static final int Int_max = 14;
    private static final int Log2P = 1;
    private static final int P = 53;
    private static final int Quick_max = 14;
    private static final int Sign_bit = Integer.MIN_VALUE;
    private static final int Ten_pmax = 22;
    private static final int n_bigtens = 5;
    private static final double[] tens = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d};
    private static final double[] bigtens = {1.0E16d, 1.0E32d, 1.0E64d, 1.0E128d, 1.0E256d};
    private static final int[] dtoaModes = {0, 0, 3, 2, 2};

    private static char BASEDIGIT(int i) {
        return (char) (i >= 10 ? i + 87 : i + 48);
    }

    /* JADX WARN: Code restructure failed: missing block: B:356:0x05e7, code lost:
        if (r15 <= 0) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x05e9, code lost:
        r2 = r14.shiftLeft(1).compareTo(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x05f2, code lost:
        if (r2 > 0) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x05f4, code lost:
        if (r2 != 0) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x05f8, code lost:
        if ((r9 & 1) == 1) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x05fa, code lost:
        if (r47 == false) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x05fd, code lost:
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x05ff, code lost:
        r0 = (char) (r9 + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0604, code lost:
        if (r9 != '9') goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0606, code lost:
        r50.append('9');
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x060d, code lost:
        if (roundOff(r50) == false) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x060f, code lost:
        r10 = r10 + 1;
        r50.append('1');
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0618, code lost:
        return r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0619, code lost:
        r3 = 1;
        r9 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x061b, code lost:
        r50.append(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x061f, code lost:
        return r10 + r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0421 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0642 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0162 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int JS_dtoa(double r44, int r46, boolean r47, int r48, boolean[] r49, java.lang.StringBuilder r50) {
        /*
            Method dump skipped, instructions count: 1651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.DToA.JS_dtoa(double, int, boolean, int, boolean[], java.lang.StringBuilder):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0115, code lost:
        if (r7 > 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0123, code lost:
        if (r8 > 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0132, code lost:
        if (r6.compareTo(r3) > 0) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0143 A[LOOP:0: B:57:0x00d9->B:86:0x0143, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String JS_dtobasestr(int r12, double r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.DToA.JS_dtobasestr(int, double):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
        if (r1 <= r13) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0061 A[LOOP:0: B:41:0x0061->B:42:0x0068, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void JS_dtostr(java.lang.StringBuilder r11, int r12, int r13, double r14) {
        /*
            Method dump skipped, instructions count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.javascript.DToA.JS_dtostr(java.lang.StringBuilder, int, int, double):void");
    }

    private static BigInteger d2b(double d, int[] iArr, int[] iArr2) {
        byte[] bArr;
        int i;
        long doubleToLongBits = Double.doubleToLongBits(d);
        int i2 = (int) (doubleToLongBits >>> 32);
        int i3 = (int) doubleToLongBits;
        int i4 = 1048575 & i2;
        int i5 = (Integer.MAX_VALUE & i2) >>> 20;
        if (i5 != 0) {
            i4 |= 1048576;
        }
        int i6 = 1;
        if (i3 != 0) {
            bArr = new byte[8];
            i = lo0bits(i3);
            int i7 = i3 >>> i;
            if (i != 0) {
                stuffBits(bArr, 4, i7 | (i4 << (32 - i)));
                i4 >>= i;
            } else {
                stuffBits(bArr, 4, i7);
            }
            stuffBits(bArr, 0, i4);
            if (i4 != 0) {
                i6 = 2;
            }
        } else {
            bArr = new byte[4];
            int lo0bits = lo0bits(i4);
            i4 >>>= lo0bits;
            stuffBits(bArr, 0, i4);
            i = lo0bits + 32;
        }
        if (i5 != 0) {
            iArr[0] = (i5 - 1075) + i;
            iArr2[0] = 53 - i;
        } else {
            iArr[0] = (i5 - 1074) + i;
            iArr2[0] = (i6 * 32) - hi0bits(i4);
        }
        return new BigInteger(bArr);
    }

    private static int hi0bits(int i) {
        int i2;
        if (((-65536) & i) == 0) {
            i <<= 16;
            i2 = 16;
        } else {
            i2 = 0;
        }
        if (((-16777216) & i) == 0) {
            i2 += 8;
            i <<= 8;
        }
        if (((-268435456) & i) == 0) {
            i2 += 4;
            i <<= 4;
        }
        if (((-1073741824) & i) == 0) {
            i2 += 2;
            i <<= 2;
        }
        if ((Integer.MIN_VALUE & i) == 0) {
            i2++;
            if ((i & 1073741824) == 0) {
                return 32;
            }
        }
        return i2;
    }

    private static int lo0bits(int i) {
        int i2 = 0;
        if ((i & 7) != 0) {
            if ((i & 1) != 0) {
                return 0;
            }
            return (i & 2) != 0 ? 1 : 2;
        }
        if ((65535 & i) == 0) {
            i >>>= 16;
            i2 = 16;
        }
        if ((i & 255) == 0) {
            i2 += 8;
            i >>>= 8;
        }
        if ((i & 15) == 0) {
            i2 += 4;
            i >>>= 4;
        }
        if ((i & 3) == 0) {
            i2 += 2;
            i >>>= 2;
        }
        if ((i & 1) == 0) {
            i2++;
            if (((i >>> 1) & 1) == 0) {
                return 32;
            }
        }
        return i2;
    }

    public static BigInteger pow5mult(BigInteger bigInteger, int i) {
        return bigInteger.multiply(BigInteger.valueOf(5L).pow(i));
    }

    public static boolean roundOff(StringBuilder sb) {
        int length = sb.length();
        while (length != 0) {
            int i = length - 1;
            char charAt = sb.charAt(i);
            if (charAt != '9') {
                sb.setCharAt(i, (char) (charAt + 1));
                sb.setLength(length);
                return false;
            }
            length = i;
        }
        sb.setLength(0);
        return true;
    }

    public static double setWord0(double d, int i) {
        return Double.longBitsToDouble((Double.doubleToLongBits(d) & 4294967295L) | (i << 32));
    }

    private static void stripTrailingZeroes(StringBuilder sb) {
        int length = sb.length();
        while (true) {
            int i = length - 1;
            if (length <= 0 || sb.charAt(i) != '0') {
                break;
            }
            length = i;
        }
        sb.setLength(length);
    }

    private static void stuffBits(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public static int word0(double d) {
        return (int) (Double.doubleToLongBits(d) >> 32);
    }

    public static int word1(double d) {
        return (int) Double.doubleToLongBits(d);
    }
}
