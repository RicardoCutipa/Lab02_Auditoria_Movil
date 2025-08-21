package com.google.ads.interactivemedia.v3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.IOException;
/* loaded from: classes2.dex */
final class hq {
    private static final int[] a = {vf.h("isom"), vf.h("iso2"), vf.h("iso3"), vf.h("iso4"), vf.h("iso5"), vf.h("iso6"), vf.h("avc1"), vf.h("hvc1"), vf.h("hev1"), vf.h("av01"), vf.h("mp41"), vf.h("mp42"), vf.h("3g2a"), vf.h("3g2b"), vf.h("3gr6"), vf.h("3gs6"), vf.h("3ge6"), vf.h("3gg6"), vf.h("M4V "), vf.h("M4A "), vf.h("f4v "), vf.h("kddi"), vf.h("M4VP"), vf.h("qt  "), vf.h("MSNV"), vf.h("dby1")};

    public static boolean a(fr frVar) throws IOException, InterruptedException {
        return a(frVar, true);
    }

    public static boolean b(fr frVar) throws IOException, InterruptedException {
        return a(frVar, false);
    }

    private static boolean a(fr frVar, boolean z) throws IOException, InterruptedException {
        boolean z2;
        int i;
        long d = frVar.d();
        long j = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j2 = -1;
        int i2 = (d > (-1L) ? 1 : (d == (-1L) ? 0 : -1));
        if (i2 != 0 && d <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j = d;
        }
        int i3 = (int) j;
        ut utVar = new ut(64);
        boolean z3 = false;
        int i4 = 0;
        boolean z4 = false;
        while (i4 < i3) {
            utVar.a(8);
            frVar.c(utVar.a, z3 ? 1 : 0, 8);
            long j3 = utVar.j();
            int l = utVar.l();
            if (j3 == 1) {
                frVar.c(utVar.a, 8, 8);
                utVar.b(16);
                j3 = utVar.m();
                i = 16;
            } else {
                if (j3 == 0) {
                    long d2 = frVar.d();
                    if (d2 != j2) {
                        j3 = (d2 - frVar.b()) + 8;
                    }
                }
                i = 8;
            }
            if (i2 != 0 && i4 + j3 > d) {
                return z3;
            }
            long j4 = i;
            if (j3 < j4) {
                return z3;
            }
            i4 += i;
            if (l == gu.O) {
                i3 += (int) j3;
                if (i2 != 0 && i3 > d) {
                    i3 = (int) d;
                }
                j2 = -1;
            } else if (l == gu.V || l == gu.X) {
                z2 = true;
                break;
            } else {
                int i5 = i2;
                if ((i4 + j3) - j4 >= i3) {
                    break;
                }
                int i6 = (int) (j3 - j4);
                i4 += i6;
                if (l == gu.a) {
                    if (i6 < 8) {
                        return false;
                    }
                    utVar.a(i6);
                    frVar.c(utVar.a, 0, i6);
                    int i7 = i6 / 4;
                    for (int i8 = 0; i8 < i7; i8++) {
                        if (i8 == 1) {
                            utVar.d(4);
                        } else {
                            int l2 = utVar.l();
                            if ((l2 >>> 8) != vf.h("3gp")) {
                                for (int i9 : a) {
                                    if (i9 != l2) {
                                    }
                                }
                                continue;
                            }
                            z4 = true;
                            break;
                        }
                    }
                    if (!z4) {
                        return false;
                    }
                } else if (i6 != 0) {
                    frVar.c(i6);
                }
                i2 = i5;
                j2 = -1;
                z3 = false;
            }
        }
        z2 = false;
        return z4 && z == z2;
    }
}
