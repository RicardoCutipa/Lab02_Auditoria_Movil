package com.google.ads.interactivemedia.v3.internal;

import java.nio.ShortBuffer;
import java.util.Arrays;
/* loaded from: classes2.dex */
final class eq {
    private final int a;
    private final int b;
    private final float c;
    private final float d;
    private final float e;
    private final int f;
    private final int g;
    private final int h;
    private final short[] i;
    private short[] j;
    private int k;
    private short[] l;
    private int m;
    private short[] n;

    /* renamed from: o  reason: collision with root package name */
    private int f138o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;

    public eq(int i, int i2, float f, float f2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        int i5 = i4 * 2;
        this.h = i5;
        this.i = new short[i5];
        this.j = new short[i5 * i2];
        this.l = new short[i5 * i2];
        this.n = new short[i5 * i2];
    }

    private final void d() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10 = this.m;
        float f = this.c;
        float f2 = this.d;
        float f3 = f / f2;
        float f4 = this.e * f2;
        double d = f3;
        float f5 = 1.0f;
        int i11 = 1;
        if (d <= 1.00001d && d >= 0.99999d) {
            b(this.j, 0, this.k);
            this.k = 0;
        } else {
            int i12 = this.k;
            if (i12 >= this.h) {
                int i13 = 0;
                while (true) {
                    int i14 = this.r;
                    if (i14 > 0) {
                        int min = Math.min(this.h, i14);
                        b(this.j, i13, min);
                        this.r -= min;
                        i13 += min;
                    } else {
                        short[] sArr = this.j;
                        int i15 = this.a;
                        if (i15 > 4000) {
                            i = i15 / 4000;
                        } else {
                            i = 1;
                        }
                        if (this.b == i11 && i == i11) {
                            i2 = a(sArr, i13, this.f, this.g);
                        } else {
                            c(sArr, i13, i);
                            int a = a(this.i, 0, this.f / i, this.g / i);
                            if (i != i11) {
                                int i16 = a * i;
                                int i17 = i << 2;
                                int i18 = i16 - i17;
                                int i19 = i16 + i17;
                                int i20 = this.f;
                                if (i18 < i20) {
                                    i18 = i20;
                                }
                                int i21 = this.g;
                                if (i19 > i21) {
                                    i19 = i21;
                                }
                                if (this.b == i11) {
                                    i2 = a(sArr, i13, i18, i19);
                                } else {
                                    c(sArr, i13, i11);
                                    i2 = a(this.i, 0, i18, i19);
                                }
                            } else {
                                i2 = a;
                            }
                        }
                        int i22 = this.u;
                        int i23 = this.v;
                        if (i22 != 0 && (i6 = this.s) != 0 && i23 <= i22 * 3 && (i22 << 1) > this.t * 3) {
                            i3 = i6;
                        } else {
                            i3 = i2;
                        }
                        this.t = i22;
                        this.s = i2;
                        if (d > 1.0d) {
                            short[] sArr2 = this.j;
                            if (f3 >= 2.0f) {
                                i5 = (int) (i3 / (f3 - f5));
                            } else {
                                this.r = (int) ((i3 * (2.0f - f3)) / (f3 - f5));
                                i5 = i3;
                            }
                            short[] a2 = a(this.l, this.m, i5);
                            this.l = a2;
                            int i24 = i5;
                            a(i5, this.b, a2, this.m, sArr2, i13, sArr2, i13 + i3);
                            this.m += i24;
                            i13 += i3 + i24;
                        } else {
                            int i25 = i3;
                            short[] sArr3 = this.j;
                            if (f3 < 0.5f) {
                                i4 = (int) ((i25 * f3) / (f5 - f3));
                            } else {
                                this.r = (int) ((i25 * ((2.0f * f3) - f5)) / (f5 - f3));
                                i4 = i25;
                            }
                            int i26 = i25 + i4;
                            short[] a3 = a(this.l, this.m, i26);
                            this.l = a3;
                            int i27 = this.b;
                            System.arraycopy(sArr3, i13 * i27, a3, this.m * i27, i27 * i25);
                            a(i4, this.b, this.l, this.m + i25, sArr3, i13 + i25, sArr3, i13);
                            this.m += i26;
                            i13 += i4;
                        }
                    }
                    if (this.h + i13 > i12) {
                        break;
                    }
                    f5 = 1.0f;
                    i11 = 1;
                }
                int i28 = this.k - i13;
                short[] sArr4 = this.j;
                int i29 = this.b;
                System.arraycopy(sArr4, i13 * i29, sArr4, 0, i29 * i28);
                this.k = i28;
            }
        }
        if (f4 != 1.0f && this.m != i10) {
            int i30 = this.a;
            int i31 = (int) (i30 / f4);
            while (true) {
                if (i31 <= 16384 && i30 <= 16384) {
                    break;
                }
                i31 /= 2;
                i30 /= 2;
            }
            int i32 = this.m - i10;
            short[] a4 = a(this.n, this.f138o, i32);
            this.n = a4;
            short[] sArr5 = this.l;
            int i33 = this.b;
            System.arraycopy(sArr5, i10 * i33, a4, this.f138o * i33, i33 * i32);
            this.m = i10;
            this.f138o += i32;
            int i34 = 0;
            while (true) {
                i7 = this.f138o;
                if (i34 >= i7 - 1) {
                    break;
                }
                while (true) {
                    i8 = this.p;
                    int i35 = (i8 + 1) * i31;
                    i9 = this.q;
                    if (i35 <= i9 * i30) {
                        break;
                    }
                    this.l = a(this.l, this.m, 1);
                    int i36 = 0;
                    while (true) {
                        int i37 = this.b;
                        if (i36 < i37) {
                            short[] sArr6 = this.n;
                            int i38 = (i34 * i37) + i36;
                            short s = sArr6[i38];
                            short s2 = sArr6[i38 + i37];
                            int i39 = this.p;
                            int i40 = i39 * i31;
                            int i41 = (i39 + 1) * i31;
                            int i42 = i41 - (this.q * i30);
                            int i43 = i41 - i40;
                            this.l[(this.m * i37) + i36] = (short) (((s * i42) + ((i43 - i42) * s2)) / i43);
                            i36++;
                        }
                    }
                    this.q++;
                    this.m++;
                }
                int i44 = i8 + 1;
                this.p = i44;
                if (i44 == i30) {
                    this.p = 0;
                    if (i9 == i31) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qi.c(z);
                    this.q = 0;
                }
                i34++;
            }
            int i45 = i7 - 1;
            if (i45 != 0) {
                short[] sArr7 = this.n;
                int i46 = this.b;
                System.arraycopy(sArr7, i45 * i46, sArr7, 0, (i7 - i45) * i46);
                this.f138o -= i45;
            }
        }
    }

    public final void a(ShortBuffer shortBuffer) {
        int remaining = shortBuffer.remaining();
        int i = this.b;
        int i2 = remaining / i;
        short[] a = a(this.j, this.k, i2);
        this.j = a;
        shortBuffer.get(a, this.k * this.b, ((i * i2) << 1) / 2);
        this.k += i2;
        d();
    }

    public final void b(ShortBuffer shortBuffer) {
        int min = Math.min(shortBuffer.remaining() / this.b, this.m);
        shortBuffer.put(this.l, 0, this.b * min);
        int i = this.m - min;
        this.m = i;
        short[] sArr = this.l;
        int i2 = this.b;
        System.arraycopy(sArr, min * i2, sArr, 0, i * i2);
    }

    public final int c() {
        return this.m;
    }

    private final void c(short[] sArr, int i, int i2) {
        int i3 = this.h / i2;
        int i4 = this.b;
        int i5 = i2 * i4;
        int i6 = i * i4;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            for (int i9 = 0; i9 < i5; i9++) {
                i8 += sArr[(i7 * i5) + i6 + i9];
            }
            this.i[i7] = (short) (i8 / i5);
        }
    }

    public final void b() {
        this.k = 0;
        this.m = 0;
        this.f138o = 0;
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = 0;
        this.v = 0;
    }

    public final void a() {
        int i;
        int i2 = this.k;
        float f = this.c;
        float f2 = this.d;
        int i3 = this.m + ((int) ((((i2 / (f / f2)) + this.f138o) / (this.e * f2)) + 0.5f));
        this.j = a(this.j, i2, (this.h * 2) + i2);
        int i4 = 0;
        while (true) {
            i = this.h;
            int i5 = this.b;
            if (i4 >= i * 2 * i5) {
                break;
            }
            this.j[(i5 * i2) + i4] = 0;
            i4++;
        }
        this.k += i * 2;
        d();
        if (this.m > i3) {
            this.m = i3;
        }
        this.k = 0;
        this.r = 0;
        this.f138o = 0;
    }

    private final void b(short[] sArr, int i, int i2) {
        short[] a = a(this.l, this.m, i2);
        this.l = a;
        int i3 = this.b;
        System.arraycopy(sArr, i * i3, a, this.m * i3, i3 * i2);
        this.m += i2;
    }

    private final short[] a(short[] sArr, int i, int i2) {
        int length = sArr.length;
        int i3 = this.b;
        int i4 = length / i3;
        return i + i2 <= i4 ? sArr : Arrays.copyOf(sArr, (((i4 * 3) / 2) + i2) * i3);
    }

    private final int a(short[] sArr, int i, int i2, int i3) {
        int i4 = i * this.b;
        int i5 = 255;
        int i6 = 1;
        int i7 = 0;
        int i8 = 0;
        while (i2 <= i3) {
            int i9 = 0;
            for (int i10 = 0; i10 < i2; i10++) {
                i9 += Math.abs(sArr[i4 + i10] - sArr[(i4 + i2) + i10]);
            }
            if (i9 * i7 < i6 * i2) {
                i7 = i2;
                i6 = i9;
            }
            if (i9 * i5 > i8 * i2) {
                i5 = i2;
                i8 = i9;
            }
            i2++;
        }
        this.u = i6 / i7;
        this.v = i8 / i5;
        return i7;
    }

    private static void a(int i, int i2, short[] sArr, int i3, short[] sArr2, int i4, short[] sArr3, int i5) {
        for (int i6 = 0; i6 < i2; i6++) {
            int i7 = (i3 * i2) + i6;
            int i8 = (i5 * i2) + i6;
            int i9 = (i4 * i2) + i6;
            for (int i10 = 0; i10 < i; i10++) {
                sArr[i7] = (short) (((sArr2[i9] * (i - i10)) + (sArr3[i8] * i10)) / i);
                i7 += i2;
                i9 += i2;
                i8 += i2;
            }
        }
    }
}
