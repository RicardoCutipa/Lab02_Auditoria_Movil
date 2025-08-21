package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
import android.util.Pair;
import androidx.fragment.app.FragmentTransaction;
import com.google.ads.interactivemedia.v3.internal.js;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class gx {
    private static final int a = vf.h("vide");
    private static final int b = vf.h("soun");
    private static final int c = vf.h("text");
    private static final int d = vf.h("sbtl");
    private static final int e = vf.h("subt");
    private static final int f = vf.h("clcp");
    private static final int g = vf.h("meta");
    private static final int h = vf.h("mdta");
    private static final byte[] i = vf.c("OpusHead");

    /* JADX WARN: Removed duplicated region for block: B:211:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0574  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.ads.interactivemedia.v3.internal.hr a(com.google.ads.interactivemedia.v3.internal.gv r46, com.google.ads.interactivemedia.v3.internal.gw r47, long r48, com.google.ads.interactivemedia.v3.internal.fa r50, boolean r51, boolean r52) throws com.google.ads.interactivemedia.v3.internal.ca {
        /*
            Method dump skipped, instructions count: 2118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.gx.a(com.google.ads.interactivemedia.v3.internal.gv, com.google.ads.interactivemedia.v3.internal.gw, long, com.google.ads.interactivemedia.v3.internal.fa, boolean, boolean):com.google.ads.interactivemedia.v3.internal.hr");
    }

    private static int b(ut utVar) {
        int e2 = utVar.e();
        int i2 = e2 & 127;
        while ((e2 & 128) == 128) {
            e2 = utVar.e();
            i2 = (i2 << 7) | (e2 & 127);
        }
        return i2;
    }

    public static hu a(hr hrVar, gv gvVar, fu fuVar) throws ca {
        gy hbVar;
        boolean z;
        int i2;
        int i3;
        hr hrVar2;
        long[] jArr;
        int[] iArr;
        int i4;
        long j;
        int i5;
        int[] iArr2;
        long[] jArr2;
        int[] iArr3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z2;
        int i13;
        int i14;
        int i15;
        gw d2 = gvVar.d(gu.aA);
        if (d2 != null) {
            hbVar = new ha(d2);
        } else {
            gw d3 = gvVar.d(gu.aB);
            if (d3 != null) {
                hbVar = new hb(d3);
            } else {
                throw new ca("Track has no sample table size information");
            }
        }
        int a2 = hbVar.a();
        if (a2 == 0) {
            return new hu(hrVar, new long[0], new int[0], 0, new long[0], new int[0], C.TIME_UNSET);
        }
        gw d4 = gvVar.d(gu.aC);
        if (d4 == null) {
            d4 = gvVar.d(gu.aD);
            z = true;
        } else {
            z = false;
        }
        ut utVar = d4.be;
        ut utVar2 = gvVar.d(gu.az).be;
        ut utVar3 = gvVar.d(gu.aw).be;
        gw d5 = gvVar.d(gu.ax);
        ut utVar4 = null;
        ut utVar5 = d5 != null ? d5.be : null;
        gw d6 = gvVar.d(gu.ay);
        ut utVar6 = d6 != null ? d6.be : null;
        he heVar = new he(utVar2, utVar, z);
        utVar3.c(12);
        int p = utVar3.p() - 1;
        int p2 = utVar3.p();
        int p3 = utVar3.p();
        if (utVar6 != null) {
            utVar6.c(12);
            i2 = utVar6.p();
        } else {
            i2 = 0;
        }
        int i16 = -1;
        if (utVar5 != null) {
            utVar5.c(12);
            i3 = utVar5.p();
            if (i3 > 0) {
                i16 = utVar5.p() - 1;
                utVar4 = utVar5;
            }
        } else {
            utVar4 = utVar5;
            i3 = 0;
        }
        long j2 = 0;
        if (!(hbVar.c() && MimeTypes.AUDIO_RAW.equals(hrVar.f.h) && p == 0 && i2 == 0 && i3 == 0)) {
            long[] jArr3 = new long[a2];
            int[] iArr4 = new int[a2];
            long[] jArr4 = new long[a2];
            int i17 = i3;
            iArr = new int[a2];
            int i18 = i16;
            long j3 = 0;
            long j4 = 0;
            int i19 = 0;
            i4 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = i2;
            int i24 = p3;
            int i25 = p2;
            int i26 = p;
            int i27 = i17;
            while (true) {
                i9 = i26;
                if (i19 >= a2) {
                    i10 = i25;
                    i11 = i20;
                    i12 = i21;
                    break;
                }
                long j5 = j4;
                int i28 = i21;
                boolean z3 = true;
                while (i28 == 0) {
                    z3 = heVar.a();
                    if (!z3) {
                        break;
                    }
                    int i29 = i25;
                    long j6 = heVar.d;
                    i28 = heVar.c;
                    j5 = j6;
                    i25 = i29;
                    i24 = i24;
                    a2 = a2;
                }
                int i30 = a2;
                i10 = i25;
                int i31 = i24;
                if (!z3) {
                    Log.w("AtomParsers", "Unexpected end of chunk data");
                    jArr3 = Arrays.copyOf(jArr3, i19);
                    iArr4 = Arrays.copyOf(iArr4, i19);
                    jArr4 = Arrays.copyOf(jArr4, i19);
                    iArr = Arrays.copyOf(iArr, i19);
                    a2 = i19;
                    i11 = i20;
                    i12 = i28;
                    break;
                }
                if (utVar6 != null) {
                    while (i22 == 0 && i23 > 0) {
                        i22 = utVar6.p();
                        i20 = utVar6.l();
                        i23--;
                    }
                    i22--;
                }
                int i32 = i20;
                jArr3[i19] = j5;
                int b2 = hbVar.b();
                iArr4[i19] = b2;
                if (b2 > i4) {
                    i4 = b2;
                }
                jArr4[i19] = j3 + i32;
                iArr[i19] = utVar4 == null ? 1 : 0;
                if (i19 == i18) {
                    iArr[i19] = 1;
                    i27--;
                    if (i27 > 0) {
                        i18 = utVar4.p() - 1;
                    }
                }
                int i33 = i18;
                j3 += i31;
                int i34 = i10 - 1;
                if (i34 != 0 || i9 <= 0) {
                    i14 = i31;
                    i15 = i9;
                } else {
                    i34 = utVar3.p();
                    i14 = utVar3.l();
                    i15 = i9 - 1;
                }
                int i35 = i34;
                i21 = i28 - 1;
                i19++;
                j4 = j5 + iArr4[i19];
                i18 = i33;
                i24 = i14;
                a2 = i30;
                i20 = i32;
                i26 = i15;
                i25 = i35;
            }
            j = j3 + i11;
            while (true) {
                if (i23 <= 0) {
                    z2 = true;
                    break;
                } else if (utVar6.p() != 0) {
                    z2 = false;
                    break;
                } else {
                    utVar6.l();
                    i23--;
                }
            }
            if (i27 == 0 && i10 == 0 && i12 == 0 && i9 == 0) {
                i13 = i22;
                if (i13 == 0 && z2) {
                    hrVar2 = hrVar;
                    i5 = a2;
                    jArr2 = jArr3;
                    jArr = jArr4;
                    iArr2 = iArr4;
                }
            } else {
                i13 = i22;
            }
            hrVar2 = hrVar;
            int i36 = hrVar2.a;
            String str = !z2 ? ", ctts invalid" : "";
            StringBuilder sb = new StringBuilder(str.length() + 262);
            sb.append("Inconsistent stbl box for track ");
            sb.append(i36);
            sb.append(": remainingSynchronizationSamples ");
            sb.append(i27);
            sb.append(", remainingSamplesAtTimestampDelta ");
            sb.append(i10);
            sb.append(", remainingSamplesInChunk ");
            sb.append(i12);
            sb.append(", remainingTimestampDeltaChanges ");
            sb.append(i9);
            sb.append(", remainingSamplesAtTimestampOffset ");
            sb.append(i13);
            sb.append(str);
            Log.w("AtomParsers", sb.toString());
            i5 = a2;
            jArr2 = jArr3;
            jArr = jArr4;
            iArr2 = iArr4;
        } else {
            hrVar2 = hrVar;
            int i37 = heVar.a;
            long[] jArr5 = new long[i37];
            int[] iArr5 = new int[i37];
            while (heVar.a()) {
                int i38 = heVar.b;
                jArr5[i38] = heVar.d;
                iArr5[i38] = heVar.c;
            }
            bs bsVar = hrVar2.f;
            int b3 = vf.b(bsVar.u, bsVar.s);
            long j7 = p3;
            int i39 = FragmentTransaction.TRANSIT_EXIT_MASK / b3;
            int i40 = 0;
            for (int i41 = 0; i41 < i37; i41++) {
                i40 += vf.a(iArr5[i41], i39);
            }
            long[] jArr6 = new long[i40];
            int[] iArr6 = new int[i40];
            long[] jArr7 = new long[i40];
            int[] iArr7 = new int[i40];
            int i42 = 0;
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            while (i42 < i37) {
                int i46 = iArr5[i42];
                long j8 = jArr5[i42];
                int i47 = i37;
                int i48 = i45;
                while (i46 > 0) {
                    int min = Math.min(i39, i46);
                    jArr6[i44] = j8;
                    long[] jArr8 = jArr5;
                    int i49 = b3 * min;
                    iArr6[i44] = i49;
                    int max = Math.max(i48, i49);
                    jArr7[i44] = i43 * j7;
                    iArr7[i44] = 1;
                    j8 += iArr6[i44];
                    i43 += min;
                    i46 -= min;
                    i44++;
                    i48 = max;
                    jArr5 = jArr8;
                }
                i42++;
                i45 = i48;
                i37 = i47;
            }
            hf hfVar = new hf(jArr6, iArr6, i45, jArr7, iArr7, j7 * i43, (byte) 0);
            long[] jArr9 = hfVar.a;
            int[] iArr8 = hfVar.b;
            int i50 = hfVar.c;
            jArr = hfVar.d;
            iArr = hfVar.e;
            i4 = i50;
            j = hfVar.f;
            i5 = a2;
            iArr2 = iArr8;
            jArr2 = jArr9;
        }
        long c2 = vf.c(j, 1000000L, hrVar2.c);
        if (hrVar2.h != null && !fuVar.a()) {
            long[] jArr10 = hrVar2.h;
            if (jArr10.length == 1 && hrVar2.b == 1 && jArr.length >= 2) {
                long j9 = hrVar2.i[0];
                long c3 = vf.c(jArr10[0], hrVar2.c, hrVar2.d) + j9;
                int length = jArr.length - 1;
                int a3 = vf.a(3, 0, length);
                int a4 = vf.a(jArr.length - 3, 0, length);
                long j10 = jArr[0];
                if (j10 <= j9 && j9 < jArr[a3] && jArr[a4] < c3 && c3 <= j) {
                    long j11 = j - c3;
                    long c4 = vf.c(j9 - j10, hrVar2.f.t, hrVar2.c);
                    long c5 = vf.c(j11, hrVar2.f.t, hrVar2.c);
                    if ((c4 != 0 || c5 != 0) && c4 <= 2147483647L && c5 <= 2147483647L) {
                        fuVar.a = (int) c4;
                        fuVar.b = (int) c5;
                        vf.a(jArr, 1000000L, hrVar2.c);
                        return new hu(hrVar, jArr2, iArr2, i4, jArr, iArr, vf.c(hrVar2.h[0], 1000000L, hrVar2.d));
                    }
                }
            }
            long[] jArr11 = hrVar2.h;
            if (jArr11.length == 1 && jArr11[0] == 0) {
                long j12 = hrVar2.i[0];
                for (int i51 = 0; i51 < jArr.length; i51++) {
                    jArr[i51] = vf.c(jArr[i51] - j12, 1000000L, hrVar2.c);
                }
                return new hu(hrVar, jArr2, iArr2, i4, jArr, iArr, vf.c(j - j12, 1000000L, hrVar2.c));
            }
            boolean z4 = hrVar2.b == 1;
            int[] iArr9 = new int[jArr11.length];
            int[] iArr10 = new int[jArr11.length];
            int i52 = 0;
            boolean z5 = false;
            int i53 = 0;
            int i54 = 0;
            while (true) {
                long[] jArr12 = hrVar2.h;
                if (i52 >= jArr12.length) {
                    break;
                }
                long[] jArr13 = jArr2;
                int[] iArr11 = iArr2;
                long j13 = hrVar2.i[i52];
                if (j13 != -1) {
                    i6 = i4;
                    boolean z6 = z5;
                    long c6 = vf.c(jArr12[i52], hrVar2.c, hrVar2.d);
                    iArr9[i52] = vf.b(jArr, j13, true, true);
                    iArr10[i52] = vf.b(jArr, j13 + c6, z4, false);
                    while (true) {
                        i7 = iArr9[i52];
                        i8 = iArr10[i52];
                        if (i7 >= i8 || (iArr[i7] & 1) != 0) {
                            break;
                        }
                        iArr9[i52] = i7 + 1;
                    }
                    i53 += i8 - i7;
                    z5 = z6 | (i54 != i7);
                    i54 = i8;
                } else {
                    i6 = i4;
                }
                i52++;
                jArr2 = jArr13;
                iArr2 = iArr11;
                i4 = i6;
            }
            long[] jArr14 = jArr2;
            int[] iArr12 = iArr2;
            int i55 = i4;
            int i56 = 0;
            boolean z7 = z5 | (i53 != i5);
            long[] jArr15 = z7 ? new long[i53] : jArr14;
            int[] iArr13 = z7 ? new int[i53] : iArr12;
            if (z7) {
                i55 = 0;
            }
            int[] iArr14 = z7 ? new int[i53] : iArr;
            long[] jArr16 = new long[i53];
            int i57 = 0;
            while (i56 < hrVar2.h.length) {
                long j14 = hrVar2.i[i56];
                int i58 = iArr9[i56];
                int i59 = iArr10[i56];
                if (z7) {
                    int i60 = i59 - i58;
                    System.arraycopy(jArr14, i58, jArr15, i57, i60);
                    iArr3 = iArr12;
                    System.arraycopy(iArr3, i58, iArr13, i57, i60);
                    System.arraycopy(iArr, i58, iArr14, i57, i60);
                } else {
                    iArr3 = iArr12;
                }
                int i61 = i55;
                while (i58 < i59) {
                    int[] iArr15 = iArr;
                    int[] iArr16 = iArr9;
                    int[] iArr17 = iArr10;
                    int i62 = i58;
                    int i63 = i61;
                    long[] jArr17 = jArr14;
                    int i64 = i59;
                    int[] iArr18 = iArr3;
                    jArr16[i57] = vf.c(j2, 1000000L, hrVar2.d) + vf.c(jArr[i62] - j14, 1000000L, hrVar2.c);
                    if (z7 && iArr13[i57] > i63) {
                        i63 = iArr18[i62];
                    }
                    i61 = i63;
                    i57++;
                    i58 = i62 + 1;
                    iArr = iArr15;
                    iArr9 = iArr16;
                    iArr10 = iArr17;
                    jArr14 = jArr17;
                    iArr3 = iArr18;
                    i59 = i64;
                }
                j2 += hrVar2.h[i56];
                i56++;
                i55 = i61;
                iArr = iArr;
                iArr10 = iArr10;
                iArr12 = iArr3;
            }
            return new hu(hrVar, jArr15, iArr13, i55, jArr16, iArr14, vf.c(j2, 1000000L, hrVar2.d));
        }
        long[] jArr18 = jArr2;
        int[] iArr19 = iArr2;
        int[] iArr20 = iArr;
        int i65 = i4;
        vf.a(jArr, 1000000L, hrVar2.c);
        return new hu(hrVar, jArr18, iArr19, i65, jArr, iArr20, c2);
    }

    public static js a(gw gwVar, boolean z) {
        if (z) {
            return null;
        }
        ut utVar = gwVar.be;
        utVar.c(8);
        while (utVar.b() >= 8) {
            int d2 = utVar.d();
            int l = utVar.l();
            if (utVar.l() == gu.aL) {
                utVar.c(d2);
                int i2 = d2 + l;
                utVar.d(12);
                while (true) {
                    if (utVar.d() >= i2) {
                        break;
                    }
                    int d3 = utVar.d();
                    int l2 = utVar.l();
                    if (utVar.l() == gu.aN) {
                        utVar.c(d3);
                        int i3 = d3 + l2;
                        utVar.d(8);
                        ArrayList arrayList = new ArrayList();
                        while (utVar.d() < i3) {
                            js.a a2 = hl.a(utVar);
                            if (a2 != null) {
                                arrayList.add(a2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            return new js(arrayList);
                        }
                    } else {
                        utVar.c(d3 + l2);
                    }
                }
                return null;
            }
            utVar.c(d2 + l);
        }
        return null;
    }

    public static js a(gv gvVar) {
        gw d2 = gvVar.d(gu.ad);
        gw d3 = gvVar.d(gu.aM);
        gw d4 = gvVar.d(gu.aN);
        if (d2 == null || d3 == null || d4 == null || a(d2.be) != h) {
            return null;
        }
        ut utVar = d3.be;
        utVar.c(12);
        int l = utVar.l();
        String[] strArr = new String[l];
        for (int i2 = 0; i2 < l; i2++) {
            int l2 = utVar.l();
            utVar.d(4);
            strArr[i2] = utVar.e(l2 - 8);
        }
        ut utVar2 = d4.be;
        utVar2.c(8);
        ArrayList arrayList = new ArrayList();
        while (utVar2.b() > 8) {
            int d5 = utVar2.d();
            int l3 = utVar2.l();
            int l4 = utVar2.l() - 1;
            if (l4 >= 0 && l4 < l) {
                hj a2 = hl.a(utVar2, d5 + l3, strArr[l4]);
                if (a2 != null) {
                    arrayList.add(a2);
                }
            } else {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(l4);
                Log.w("AtomParsers", sb.toString());
            }
            utVar2.c(d5 + l3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new js(arrayList);
    }

    private static int a(ut utVar) {
        utVar.c(16);
        return utVar.l();
    }

    private static Pair<String, byte[]> a(ut utVar, int i2) {
        utVar.c(i2 + 12);
        utVar.d(1);
        b(utVar);
        utVar.d(2);
        int e2 = utVar.e();
        if ((e2 & 128) != 0) {
            utVar.d(2);
        }
        if ((e2 & 64) != 0) {
            utVar.d(utVar.f());
        }
        if ((e2 & 32) != 0) {
            utVar.d(2);
        }
        utVar.d(1);
        b(utVar);
        String a2 = un.a(utVar.e());
        if (!MimeTypes.AUDIO_MPEG.equals(a2) && !MimeTypes.AUDIO_DTS.equals(a2) && !MimeTypes.AUDIO_DTS_HD.equals(a2)) {
            utVar.d(12);
            utVar.d(1);
            int b2 = b(utVar);
            byte[] bArr = new byte[b2];
            utVar.a(bArr, 0, b2);
            return Pair.create(a2, bArr);
        }
        return Pair.create(a2, null);
    }

    private static Pair<Integer, hs> a(ut utVar, int i2, int i3) {
        Integer num;
        hs hsVar;
        Pair<Integer, hs> create;
        int i4;
        int i5;
        byte[] bArr;
        int d2 = utVar.d();
        while (d2 - i2 < i3) {
            utVar.c(d2);
            int l = utVar.l();
            qi.a(l > 0, "childAtomSize should be positive");
            if (utVar.l() == gu.ag) {
                int i6 = d2 + 8;
                int i7 = -1;
                int i8 = 0;
                String str = null;
                Integer num2 = null;
                while (i6 - d2 < l) {
                    utVar.c(i6);
                    int l2 = utVar.l();
                    int l3 = utVar.l();
                    if (l3 == gu.am) {
                        num2 = Integer.valueOf(utVar.l());
                    } else if (l3 == gu.ah) {
                        utVar.d(4);
                        str = utVar.e(4);
                    } else if (l3 == gu.ai) {
                        i7 = i6;
                        i8 = l2;
                    }
                    i6 += l2;
                }
                if (C.CENC_TYPE_cenc.equals(str) || C.CENC_TYPE_cbc1.equals(str) || C.CENC_TYPE_cens.equals(str) || C.CENC_TYPE_cbcs.equals(str)) {
                    qi.a(num2 != null, "frma atom is mandatory");
                    qi.a(i7 != -1, "schi atom is mandatory");
                    int i9 = i7 + 8;
                    while (true) {
                        if (i9 - i7 >= i8) {
                            num = num2;
                            hsVar = null;
                            break;
                        }
                        utVar.c(i9);
                        int l4 = utVar.l();
                        if (utVar.l() == gu.aj) {
                            int a2 = gu.a(utVar.l());
                            utVar.d(1);
                            if (a2 == 0) {
                                utVar.d(1);
                                i4 = 0;
                                i5 = 0;
                            } else {
                                int e2 = utVar.e();
                                i4 = e2 & 15;
                                i5 = (e2 & 240) >> 4;
                            }
                            boolean z = utVar.e() == 1;
                            int e3 = utVar.e();
                            byte[] bArr2 = new byte[16];
                            utVar.a(bArr2, 0, 16);
                            if (z && e3 == 0) {
                                int e4 = utVar.e();
                                byte[] bArr3 = new byte[e4];
                                utVar.a(bArr3, 0, e4);
                                bArr = bArr3;
                            } else {
                                bArr = null;
                            }
                            num = num2;
                            hsVar = new hs(z, str, e3, bArr2, i5, i4, bArr);
                        } else {
                            i9 += l4;
                        }
                    }
                    qi.a(hsVar != null, "tenc atom is mandatory");
                    create = Pair.create(num, hsVar);
                } else {
                    create = null;
                }
                if (create != null) {
                    return create;
                }
            }
            d2 += l;
        }
        return null;
    }
}
