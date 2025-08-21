package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class l2 {
    public static int a(int i6, byte[] bArr, int i7, int i8, k2 k2Var) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                return i7 + 4;
                            }
                            throw new p3("Protocol message contained an invalid tag (zero).");
                        }
                        int i10 = (i6 & (-8)) | 4;
                        int i11 = 0;
                        while (i7 < i8) {
                            i7 = i(bArr, i7, k2Var);
                            i11 = k2Var.f2912a;
                            if (i11 == i10) {
                                break;
                            }
                            i7 = a(i11, bArr, i7, i8, k2Var);
                        }
                        if (i7 <= i8 && i11 == i10) {
                            return i7;
                        }
                        throw p3.c();
                    }
                    return i(bArr, i7, k2Var) + k2Var.f2912a;
                }
                return i7 + 8;
            }
            return k(bArr, i7, k2Var);
        }
        throw new p3("Protocol message contained an invalid tag (zero).");
    }

    public static int b(int i6, byte[] bArr, int i7, int i8, q3<?> q3Var, k2 k2Var) {
        j3 j3Var = (j3) q3Var;
        int i9 = i(bArr, i7, k2Var);
        j3Var.i(k2Var.f2912a);
        while (i9 < i8) {
            int i10 = i(bArr, i9, k2Var);
            if (i6 != k2Var.f2912a) {
                break;
            }
            i9 = i(bArr, i10, k2Var);
            j3Var.i(k2Var.f2912a);
        }
        return i9;
    }

    public static int c(int i6, byte[] bArr, int i7, int i8, o5 o5Var, k2 k2Var) {
        if ((i6 >>> 3) != 0) {
            int i9 = i6 & 7;
            if (i9 != 0) {
                if (i9 != 1) {
                    if (i9 != 2) {
                        if (i9 != 3) {
                            if (i9 == 5) {
                                o5Var.a(i6, Integer.valueOf(h(bArr, i7)));
                                return i7 + 4;
                            }
                            throw new p3("Protocol message contained an invalid tag (zero).");
                        }
                        o5 o5Var2 = new o5();
                        int i10 = (i6 & (-8)) | 4;
                        int i11 = 0;
                        while (true) {
                            if (i7 >= i8) {
                                break;
                            }
                            int i12 = i(bArr, i7, k2Var);
                            int i13 = k2Var.f2912a;
                            if (i13 != i10) {
                                i11 = i13;
                                i7 = c(i13, bArr, i12, i8, o5Var2, k2Var);
                            } else {
                                i11 = i13;
                                i7 = i12;
                                break;
                            }
                        }
                        if (i7 <= i8 && i11 == i10) {
                            o5Var.a(i6, o5Var2);
                            return i7;
                        }
                        throw p3.c();
                    }
                    int i14 = i(bArr, i7, k2Var);
                    int i15 = k2Var.f2912a;
                    if (i15 >= 0) {
                        if (i15 <= bArr.length - i14) {
                            if (i15 == 0) {
                                o5Var.a(i6, o2.f2978b);
                            } else {
                                o5Var.a(i6, o2.l(bArr, i14, i15));
                            }
                            return i14 + i15;
                        }
                        throw p3.a();
                    }
                    throw p3.b();
                }
                o5Var.a(i6, Long.valueOf(l(bArr, i7)));
                return i7 + 8;
            }
            int k6 = k(bArr, i7, k2Var);
            o5Var.a(i6, Long.valueOf(k2Var.f2913b));
            return k6;
        }
        throw new p3("Protocol message contained an invalid tag (zero).");
    }

    public static int d(int i6, byte[] bArr, int i7, k2 k2Var) {
        int i8 = i6 & 127;
        int i9 = i7 + 1;
        byte b6 = bArr[i7];
        if (b6 >= 0) {
            k2Var.f2912a = i8 | (b6 << 7);
            return i9;
        }
        int i10 = i8 | ((b6 & Byte.MAX_VALUE) << 7);
        int i11 = i9 + 1;
        byte b7 = bArr[i9];
        if (b7 >= 0) {
            k2Var.f2912a = i10 | (b7 << 14);
            return i11;
        }
        int i12 = i10 | ((b7 & Byte.MAX_VALUE) << 14);
        int i13 = i11 + 1;
        byte b8 = bArr[i11];
        if (b8 >= 0) {
            k2Var.f2912a = i12 | (b8 << 21);
            return i13;
        }
        int i14 = i12 | ((b8 & Byte.MAX_VALUE) << 21);
        int i15 = i13 + 1;
        byte b9 = bArr[i13];
        if (b9 >= 0) {
            k2Var.f2912a = i14 | (b9 << 28);
            return i15;
        }
        int i16 = i14 | ((b9 & Byte.MAX_VALUE) << 28);
        while (true) {
            int i17 = i15 + 1;
            if (bArr[i15] >= 0) {
                k2Var.f2912a = i16;
                return i17;
            }
            i15 = i17;
        }
    }

    public static int e(e5<?> e5Var, int i6, byte[] bArr, int i7, int i8, q3<?> q3Var, k2 k2Var) {
        int g6 = g(e5Var, bArr, i7, i8, k2Var);
        q3Var.add(k2Var.f2914c);
        while (g6 < i8) {
            int i9 = i(bArr, g6, k2Var);
            if (i6 != k2Var.f2912a) {
                break;
            }
            g6 = g(e5Var, bArr, i9, i8, k2Var);
            q3Var.add(k2Var.f2914c);
        }
        return g6;
    }

    public static int f(e5 e5Var, byte[] bArr, int i6, int i7, int i8, k2 k2Var) {
        r4 r4Var = (r4) e5Var;
        Object c6 = r4Var.c();
        int l6 = r4Var.l(c6, bArr, i6, i7, i8, k2Var);
        r4Var.i(c6);
        k2Var.f2914c = c6;
        return l6;
    }

    public static int g(e5 e5Var, byte[] bArr, int i6, int i7, k2 k2Var) {
        int i8 = i6 + 1;
        int i9 = bArr[i6];
        if (i9 < 0) {
            i8 = d(i9, bArr, i8, k2Var);
            i9 = k2Var.f2912a;
        }
        int i10 = i8;
        if (i9 >= 0 && i9 <= i7 - i10) {
            Object c6 = e5Var.c();
            int i11 = i9 + i10;
            e5Var.b(c6, bArr, i10, i11, k2Var);
            e5Var.i(c6);
            k2Var.f2914c = c6;
            return i11;
        }
        throw p3.a();
    }

    public static int h(byte[] bArr, int i6) {
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public static int i(byte[] bArr, int i6, k2 k2Var) {
        int i7 = i6 + 1;
        byte b6 = bArr[i6];
        if (b6 >= 0) {
            k2Var.f2912a = b6;
            return i7;
        }
        return d(b6, bArr, i7, k2Var);
    }

    public static int j(byte[] bArr, int i6, q3<?> q3Var, k2 k2Var) {
        j3 j3Var = (j3) q3Var;
        int i7 = i(bArr, i6, k2Var);
        int i8 = k2Var.f2912a + i7;
        while (i7 < i8) {
            i7 = i(bArr, i7, k2Var);
            j3Var.i(k2Var.f2912a);
        }
        if (i7 == i8) {
            return i7;
        }
        throw p3.a();
    }

    public static int k(byte[] bArr, int i6, k2 k2Var) {
        byte b6;
        int i7 = i6 + 1;
        long j6 = bArr[i6];
        if (j6 >= 0) {
            k2Var.f2913b = j6;
            return i7;
        }
        int i8 = i7 + 1;
        byte b7 = bArr[i7];
        long j7 = (j6 & 127) | ((b7 & Byte.MAX_VALUE) << 7);
        int i9 = 7;
        while (b7 < 0) {
            int i10 = i8 + 1;
            i9 += 7;
            j7 |= (b6 & Byte.MAX_VALUE) << i9;
            b7 = bArr[i8];
            i8 = i10;
        }
        k2Var.f2913b = j7;
        return i8;
    }

    public static long l(byte[] bArr, int i6) {
        return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
    }

    public static double m(byte[] bArr, int i6) {
        return Double.longBitsToDouble(l(bArr, i6));
    }

    public static int n(byte[] bArr, int i6, k2 k2Var) {
        int i7 = i(bArr, i6, k2Var);
        int i8 = k2Var.f2912a;
        if (i8 >= 0) {
            if (i8 == 0) {
                k2Var.f2914c = "";
                return i7;
            }
            k2Var.f2914c = new String(bArr, i7, i8, l3.f2928a);
            return i7 + i8;
        }
        throw p3.b();
    }

    public static float o(byte[] bArr, int i6) {
        return Float.intBitsToFloat(h(bArr, i6));
    }

    public static int p(byte[] bArr, int i6, k2 k2Var) {
        int i7 = i(bArr, i6, k2Var);
        int i8 = k2Var.f2912a;
        if (i8 >= 0) {
            if (i8 == 0) {
                k2Var.f2914c = "";
                return i7;
            }
            k2Var.f2914c = w5.f3121a.t(bArr, i7, i8);
            return i7 + i8;
        }
        throw p3.b();
    }

    public static int q(byte[] bArr, int i6, k2 k2Var) {
        int i7 = i(bArr, i6, k2Var);
        int i8 = k2Var.f2912a;
        if (i8 >= 0) {
            if (i8 <= bArr.length - i7) {
                if (i8 == 0) {
                    k2Var.f2914c = o2.f2978b;
                    return i7;
                }
                k2Var.f2914c = o2.l(bArr, i7, i8);
                return i7 + i8;
            }
            throw p3.a();
        }
        throw p3.b();
    }
}
