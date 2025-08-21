package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
/* loaded from: classes2.dex */
public final class km {
    public static final int a = vf.h("ID3");
    private final kn b;

    public km() {
        this(null);
    }

    private static int b(int i) {
        return (i == 0 || i == 3) ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.ads.interactivemedia.v3.internal.js a(byte[] r13, int r14) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.km.a(byte[], int):com.google.ads.interactivemedia.v3.internal.js");
    }

    public km(kn knVar) {
        this.b = knVar;
    }

    private static int b(byte[] bArr, int i) {
        while (i < bArr.length) {
            if (bArr[i] == 0) {
                return i;
            }
            i++;
        }
        return bArr.length;
    }

    private static byte[] b(byte[] bArr, int i, int i2) {
        if (i2 <= i) {
            return vf.f;
        }
        return Arrays.copyOfRange(bArr, i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0079, code lost:
        if ((r10 & 1) != 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0087, code lost:
        if ((r10 & 128) != 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(com.google.ads.interactivemedia.v3.internal.ut r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.d()
        L8:
            int r3 = r18.b()     // Catch: java.lang.Throwable -> L22
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lac
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L25
            int r7 = r18.l()     // Catch: java.lang.Throwable -> L22
            long r8 = r18.j()     // Catch: java.lang.Throwable -> L22
            int r10 = r18.f()     // Catch: java.lang.Throwable -> L22
            goto L2f
        L22:
            r0 = move-exception
            goto Lb0
        L25:
            int r7 = r18.i()     // Catch: java.lang.Throwable -> L22
            int r8 = r18.i()     // Catch: java.lang.Throwable -> L22
            long r8 = (long) r8
            r10 = 0
        L2f:
            r11 = 0
            if (r7 != 0) goto L3d
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3d
            if (r10 != 0) goto L3d
            r1.c(r2)
            return r4
        L3d:
            r7 = 4
            if (r0 != r7) goto L6e
            if (r21 != 0) goto L6e
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r15 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r15 == 0) goto L4e
            r1.c(r2)
            return r6
        L4e:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6e:
            if (r0 != r7) goto L7c
            r3 = r10 & 64
            if (r3 == 0) goto L76
            r3 = 1
            goto L77
        L76:
            r3 = 0
        L77:
            r7 = r10 & 1
            if (r7 == 0) goto L8b
            goto L8c
        L7c:
            if (r0 != r3) goto L8a
            r3 = r10 & 32
            if (r3 == 0) goto L84
            r3 = 1
            goto L85
        L84:
            r3 = 0
        L85:
            r7 = r10 & 128(0x80, float:1.794E-43)
            if (r7 == 0) goto L8b
            goto L8c
        L8a:
            r3 = 0
        L8b:
            r4 = 0
        L8c:
            if (r4 == 0) goto L90
            int r3 = r3 + 4
        L90:
            long r3 = (long) r3
            int r7 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r7 >= 0) goto L99
            r1.c(r2)
            return r6
        L99:
            int r3 = r18.b()     // Catch: java.lang.Throwable -> L22
            long r3 = (long) r3
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 >= 0) goto La6
            r1.c(r2)
            return r6
        La6:
            int r3 = (int) r8
            r1.d(r3)     // Catch: java.lang.Throwable -> L22
            goto L8
        Lac:
            r1.c(r2)
            return r4
        Lb0:
            r1.c(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.km.a(com.google.ads.interactivemedia.v3.internal.ut, int, int, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.ads.interactivemedia.v3.internal.kp] */
    /* JADX WARN: Type inference failed for: r5v40, types: [com.google.ads.interactivemedia.v3.internal.kw] */
    private static kp a(int i, ut utVar, boolean z, int i2, kn knVar) {
        int i3;
        String str;
        int i4;
        String str2;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int i6;
        String str3;
        int i7;
        kp ksVar;
        kp kpVar;
        String concat;
        int i8;
        kp kuVar;
        kp kpVar2;
        int i9 = i;
        ut utVar2 = utVar;
        int e = utVar.e();
        int e2 = utVar.e();
        int e3 = utVar.e();
        int e4 = i9 >= 3 ? utVar.e() : 0;
        if (i9 == 4) {
            i3 = utVar.p();
            if (!z) {
                i3 = ((i3 >>> 24) << 21) | (i3 & 255) | (((i3 >> 8) & 255) << 7) | (((i3 >> 16) & 255) << 14);
            }
        } else if (i9 == 3) {
            i3 = utVar.p();
        } else {
            i3 = utVar.i();
        }
        int i10 = i3;
        int f = i9 >= 3 ? utVar.f() : 0;
        if (e == 0 && e2 == 0 && e3 == 0 && e4 == 0 && i10 == 0 && f == 0) {
            utVar2.c(utVar.c());
            return null;
        }
        int d = utVar.d() + i10;
        if (d > utVar.c()) {
            Log.w("Id3Decoder", "Frame size exceeds remaining tag data");
            utVar2.c(utVar.c());
            return null;
        }
        if (knVar != null) {
            str = "Id3Decoder";
            i4 = d;
            str2 = null;
            i5 = f;
            if (!knVar.a(i, e, e2, e3, e4)) {
                utVar2.c(i4);
                return null;
            }
        } else {
            str = "Id3Decoder";
            i4 = d;
            str2 = null;
            i5 = f;
        }
        if (i9 == 3) {
            int i11 = i5;
            z3 = (i11 & 128) != 0;
            boolean z7 = (i11 & 64) != 0;
            z2 = (i11 & 32) != 0;
            z5 = z7;
            z6 = false;
            z4 = z3;
        } else {
            int i12 = i5;
            if (i9 == 4) {
                boolean z8 = (i12 & 64) != 0;
                z4 = (i12 & 8) != 0;
                z5 = (i12 & 4) != 0;
                z6 = (i12 & 2) != 0;
                if ((i12 & 1) != 0) {
                    z2 = z8;
                    z3 = true;
                } else {
                    z2 = z8;
                    z3 = false;
                }
            } else {
                z2 = false;
                z3 = false;
                z4 = false;
                z5 = false;
                z6 = false;
            }
        }
        if (!z4 && !z5) {
            if (z2) {
                i10--;
                utVar2.d(1);
            }
            if (z3) {
                i10 -= 4;
                utVar2.d(4);
            }
            if (z6) {
                i10 = a(utVar2, i10);
            }
            try {
                try {
                    try {
                        try {
                            if (e == 84 && e2 == 88 && e3 == 88 && (i9 == 2 || e4 == 88)) {
                                if (i10 > 0) {
                                    int e5 = utVar.e();
                                    String a2 = a(e5);
                                    int i13 = i10 - 1;
                                    byte[] bArr = new byte[i13];
                                    utVar2.a(bArr, 0, i13);
                                    int a3 = a(bArr, 0, e5);
                                    String str4 = new String(bArr, 0, a3, a2);
                                    int b = a3 + b(e5);
                                    kpVar2 = new kw("TXXX", str4, a(bArr, b, a(bArr, b, e5), a2));
                                    i7 = i4;
                                    kpVar = kpVar2;
                                }
                                kpVar2 = str2;
                                i7 = i4;
                                kpVar = kpVar2;
                            } else if (e == 84) {
                                String a4 = a(i9, e, e2, e3, e4);
                                if (i10 <= 0) {
                                    kpVar2 = str2;
                                    i7 = i4;
                                    kpVar = kpVar2;
                                } else {
                                    int e6 = utVar.e();
                                    String a5 = a(e6);
                                    int i14 = i10 - 1;
                                    byte[] bArr2 = new byte[i14];
                                    utVar2.a(bArr2, 0, i14);
                                    kpVar2 = new kw(a4, str2, new String(bArr2, 0, a(bArr2, 0, e6), a5));
                                    i7 = i4;
                                    kpVar = kpVar2;
                                }
                            } else {
                                if (e == 87 && e2 == 88 && e3 == 88 && (i9 == 2 || e4 == 88)) {
                                    if (i10 > 0) {
                                        int e7 = utVar.e();
                                        String a6 = a(e7);
                                        int i15 = i10 - 1;
                                        byte[] bArr3 = new byte[i15];
                                        utVar2.a(bArr3, 0, i15);
                                        int a7 = a(bArr3, 0, e7);
                                        String str5 = new String(bArr3, 0, a7, a6);
                                        int b2 = a7 + b(e7);
                                        kpVar2 = new ky("WXXX", str5, a(bArr3, b2, b(bArr3, b2), "ISO-8859-1"));
                                    }
                                    kpVar2 = str2;
                                } else {
                                    if (e == 87) {
                                        String a8 = a(i9, e, e2, e3, e4);
                                        byte[] bArr4 = new byte[i10];
                                        utVar2.a(bArr4, 0, i10);
                                        kuVar = new ky(a8, str2, new String(bArr4, 0, b(bArr4, 0), "ISO-8859-1"));
                                    } else if (e == 80 && e2 == 82 && e3 == 73 && e4 == 86) {
                                        byte[] bArr5 = new byte[i10];
                                        utVar2.a(bArr5, 0, i10);
                                        int b3 = b(bArr5, 0);
                                        kuVar = new ku(new String(bArr5, 0, b3, "ISO-8859-1"), b(bArr5, b3 + 1, i10));
                                    } else if (e == 71 && e2 == 69 && e3 == 79 && (e4 == 66 || i9 == 2)) {
                                        int e8 = utVar.e();
                                        String a9 = a(e8);
                                        int i16 = i10 - 1;
                                        byte[] bArr6 = new byte[i16];
                                        utVar2.a(bArr6, 0, i16);
                                        int b4 = b(bArr6, 0);
                                        String str6 = new String(bArr6, 0, b4, "ISO-8859-1");
                                        int i17 = b4 + 1;
                                        int a10 = a(bArr6, i17, e8);
                                        String a11 = a(bArr6, i17, a10, a9);
                                        int b5 = a10 + b(e8);
                                        int a12 = a(bArr6, b5, e8);
                                        kpVar2 = new kk(str6, a11, a(bArr6, b5, a12, a9), b(bArr6, a12 + b(e8), i16));
                                    } else {
                                        try {
                                            if (i9 != 2 ? !(e == 65 && e2 == 80 && e3 == 73 && e4 == 67) : !(e == 80 && e2 == 73 && e3 == 67)) {
                                                i7 = i4;
                                                if (e != 67 || e2 != 79 || e3 != 77 || (e4 != 77 && i9 != 2)) {
                                                    utVar2 = utVar;
                                                    if (e == 67 && e2 == 72 && e3 == 65 && e4 == 80) {
                                                        int d2 = utVar.d();
                                                        int b6 = b(utVar2.a, d2);
                                                        String str7 = new String(utVar2.a, d2, b6 - d2, "ISO-8859-1");
                                                        utVar2.c(b6 + 1);
                                                        int l = utVar.l();
                                                        int l2 = utVar.l();
                                                        long j = utVar.j();
                                                        if (j == 4294967295L) {
                                                            j = -1;
                                                        }
                                                        long j2 = j;
                                                        long j3 = utVar.j();
                                                        if (j3 == 4294967295L) {
                                                            j3 = -1;
                                                        }
                                                        long j4 = j3;
                                                        ArrayList arrayList = new ArrayList();
                                                        int i18 = d2 + i10;
                                                        while (utVar.d() < i18) {
                                                            kp a13 = a(i, utVar, z, i2, knVar);
                                                            if (a13 != null) {
                                                                arrayList.add(a13);
                                                            }
                                                        }
                                                        kp[] kpVarArr = new kp[arrayList.size()];
                                                        arrayList.toArray(kpVarArr);
                                                        kpVar = new ke(str7, l, l2, j2, j4, kpVarArr);
                                                    } else {
                                                        if (e == 67 && e2 == 84 && e3 == 79 && e4 == 67) {
                                                            int d3 = utVar.d();
                                                            int b7 = b(utVar2.a, d3);
                                                            String str8 = new String(utVar2.a, d3, b7 - d3, "ISO-8859-1");
                                                            utVar2.c(b7 + 1);
                                                            int e9 = utVar.e();
                                                            boolean z9 = (e9 & 2) != 0;
                                                            boolean z10 = (e9 & 1) != 0;
                                                            int e10 = utVar.e();
                                                            String[] strArr = new String[e10];
                                                            int i19 = 0;
                                                            while (i19 < e10) {
                                                                int d4 = utVar.d();
                                                                int b8 = b(utVar2.a, d4);
                                                                strArr[i19] = new String(utVar2.a, d4, b8 - d4, "ISO-8859-1");
                                                                utVar2.c(b8 + 1);
                                                                i19++;
                                                                e10 = e10;
                                                            }
                                                            ArrayList arrayList2 = new ArrayList();
                                                            int i20 = d3 + i10;
                                                            while (utVar.d() < i20) {
                                                                kp a14 = a(i, utVar, z, i2, knVar);
                                                                if (a14 != null) {
                                                                    arrayList2.add(a14);
                                                                }
                                                            }
                                                            kp[] kpVarArr2 = new kp[arrayList2.size()];
                                                            arrayList2.toArray(kpVarArr2);
                                                            ksVar = new kg(str8, z9, z10, strArr, kpVarArr2);
                                                        } else if (e == 77 && e2 == 76 && e3 == 76 && e4 == 84) {
                                                            int f2 = utVar.f();
                                                            int i21 = utVar.i();
                                                            int i22 = utVar.i();
                                                            int e11 = utVar.e();
                                                            int e12 = utVar.e();
                                                            us usVar = new us();
                                                            usVar.a(utVar2.a, utVar.c());
                                                            usVar.a(utVar.d() << 3);
                                                            int i23 = ((i10 - 10) * 8) / (e11 + e12);
                                                            int[] iArr = new int[i23];
                                                            int[] iArr2 = new int[i23];
                                                            for (int i24 = 0; i24 < i23; i24++) {
                                                                int c = usVar.c(e11);
                                                                int c2 = usVar.c(e12);
                                                                iArr[i24] = c;
                                                                iArr2[i24] = c2;
                                                            }
                                                            ksVar = new ks(f2, i21, i22, iArr, iArr2);
                                                        } else {
                                                            i9 = i;
                                                            String a15 = a(i9, e, e2, e3, e4);
                                                            byte[] bArr7 = new byte[i10];
                                                            utVar2.a(bArr7, 0, i10);
                                                            kpVar = new kc(a15, bArr7);
                                                        }
                                                        i9 = i;
                                                        kpVar = ksVar;
                                                    }
                                                } else if (i10 < 4) {
                                                    utVar2 = utVar;
                                                    kpVar = null;
                                                } else {
                                                    int e13 = utVar.e();
                                                    String a16 = a(e13);
                                                    byte[] bArr8 = new byte[3];
                                                    utVar2 = utVar;
                                                    utVar2.a(bArr8, 0, 3);
                                                    String str9 = new String(bArr8, 0, 3);
                                                    int i25 = i10 - 4;
                                                    byte[] bArr9 = new byte[i25];
                                                    utVar2.a(bArr9, 0, i25);
                                                    int a17 = a(bArr9, 0, e13);
                                                    String str10 = new String(bArr9, 0, a17, a16);
                                                    int b9 = a17 + b(e13);
                                                    kpVar = new ki(str9, str10, a(bArr9, b9, a(bArr9, b9, e13), a16));
                                                }
                                            } else {
                                                try {
                                                    int e14 = utVar.e();
                                                    String a18 = a(e14);
                                                    int i26 = i10 - 1;
                                                    byte[] bArr10 = new byte[i26];
                                                    utVar2.a(bArr10, 0, i26);
                                                    if (i9 == 2) {
                                                        try {
                                                            i7 = i4;
                                                            String valueOf = String.valueOf(vf.d(new String(bArr10, 0, 3, "ISO-8859-1")));
                                                            concat = valueOf.length() != 0 ? "image/".concat(valueOf) : new String("image/");
                                                            if ("image/jpg".equals(concat)) {
                                                                concat = "image/jpeg";
                                                            }
                                                            i8 = 2;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            i7 = i4;
                                                            i6 = i7;
                                                            utVar2.c(i6);
                                                            throw th;
                                                        }
                                                    } else {
                                                        i7 = i4;
                                                        i8 = b(bArr10, 0);
                                                        concat = vf.d(new String(bArr10, 0, i8, "ISO-8859-1"));
                                                        if (concat.indexOf(47) == -1) {
                                                            concat = concat.length() != 0 ? "image/".concat(concat) : new String("image/");
                                                        }
                                                    }
                                                    int i27 = i8 + 2;
                                                    int a19 = a(bArr10, i27, e14);
                                                    utVar2 = utVar;
                                                    kpVar = new ka(concat, new String(bArr10, i27, a19 - i27, a18), bArr10[i8 + 1] & 255, b(bArr10, a19 + b(e14), i26));
                                                } catch (UnsupportedEncodingException unused) {
                                                    utVar2 = utVar;
                                                    i6 = i4;
                                                    str3 = str;
                                                    try {
                                                        Log.w(str3, "Unsupported character encoding");
                                                        utVar2.c(i6);
                                                        return null;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        utVar2.c(i6);
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    i7 = i4;
                                                    utVar2 = utVar;
                                                    i6 = i7;
                                                    utVar2.c(i6);
                                                    throw th;
                                                }
                                            }
                                        } catch (UnsupportedEncodingException unused2) {
                                            utVar2 = utVar;
                                            str3 = str;
                                            i6 = i7;
                                            Log.w(str3, "Unsupported character encoding");
                                            utVar2.c(i6);
                                            return null;
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                    }
                                    kpVar2 = kuVar;
                                }
                                i7 = i4;
                                kpVar = kpVar2;
                            }
                            if (kpVar == null) {
                                String a20 = a(i9, e, e2, e3, e4);
                                StringBuilder sb = new StringBuilder(String.valueOf(a20).length() + 50);
                                sb.append("Failed to decode frame: id=");
                                sb.append(a20);
                                sb.append(", frameSize=");
                                sb.append(i10);
                                str3 = str;
                                try {
                                    Log.w(str3, sb.toString());
                                } catch (UnsupportedEncodingException unused3) {
                                    i6 = i7;
                                    Log.w(str3, "Unsupported character encoding");
                                    utVar2.c(i6);
                                    return null;
                                }
                            }
                            utVar2.c(i7);
                            return kpVar;
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (UnsupportedEncodingException unused4) {
                    }
                } catch (UnsupportedEncodingException unused5) {
                }
            } catch (Throwable th6) {
                th = th6;
                i6 = i4;
                utVar2.c(i6);
                throw th;
            }
        } else {
            int i28 = i4;
            ?? r0 = str2;
            Log.w(str, "Skipping unsupported compressed or encrypted frame");
            utVar2.c(i28);
            return r0;
        }
    }

    private static int a(ut utVar, int i) {
        byte[] bArr = utVar.a;
        int d = utVar.d();
        while (true) {
            int i2 = d + 1;
            if (i2 >= i) {
                return i;
            }
            if ((bArr[d] & 255) == 255 && bArr[i2] == 0) {
                System.arraycopy(bArr, d + 2, bArr, i2, (i - d) - 2);
                i--;
            }
            d = i2;
        }
    }

    private static String a(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "ISO-8859-1";
                }
                return "UTF-8";
            }
            return "UTF-16BE";
        }
        return C.UTF16_NAME;
    }

    private static String a(int i, int i2, int i3, int i4, int i5) {
        return i == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
    }

    private static int a(byte[] bArr, int i, int i2) {
        int b = b(bArr, i);
        if (i2 == 0 || i2 == 3) {
            return b;
        }
        while (b < bArr.length - 1) {
            if (b % 2 == 0 && bArr[b + 1] == 0) {
                return b;
            }
            b = b(bArr, b + 1);
        }
        return bArr.length;
    }

    private static String a(byte[] bArr, int i, int i2, String str) throws UnsupportedEncodingException {
        if (i2 > i && i2 <= bArr.length) {
            return new String(bArr, i, i2 - i, str);
        }
        return "";
    }
}
