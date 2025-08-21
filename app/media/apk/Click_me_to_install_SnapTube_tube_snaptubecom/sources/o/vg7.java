package o;

import android.support.v4.media.session.PlaybackStateCompat;
/* loaded from: classes2.dex */
public abstract class vg7 {
    public static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean a(int i) {
        if ((i >>> 8) == 3368816) {
            return true;
        }
        for (int i2 : a) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean b(mb2 mb2Var) {
        return c(mb2Var, true);
    }

    public static boolean c(mb2 mb2Var, boolean z) {
        boolean z2;
        boolean z3;
        int i;
        long length = mb2Var.getLength();
        long j = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        long j2 = -1;
        int i2 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        if (i2 != 0 && length <= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            j = length;
        }
        int i3 = (int) j;
        em5 em5Var = new em5(64);
        boolean z4 = false;
        int i4 = 0;
        boolean z5 = false;
        while (i4 < i3) {
            em5Var.I(8);
            if (!mb2Var.peekFully(em5Var.a, z4 ? 1 : 0, 8, true)) {
                break;
            }
            long B = em5Var.B();
            int k = em5Var.k();
            if (B == 1) {
                mb2Var.peekFully(em5Var.a, 8, 8);
                em5Var.L(16);
                B = em5Var.s();
                i = 16;
            } else {
                if (B == 0) {
                    long length2 = mb2Var.getLength();
                    if (length2 != j2) {
                        B = (length2 - mb2Var.getPeekPosition()) + 8;
                    }
                }
                i = 8;
            }
            long j3 = i;
            if (B < j3) {
                return z4;
            }
            i4 += i;
            if (k == 1836019574) {
                i3 += (int) B;
                if (i2 != 0 && i3 > length) {
                    i3 = (int) length;
                }
                j2 = -1;
            } else if (k == 1836019558 || k == 1836475768) {
                z2 = true;
                z3 = true;
                break;
            } else {
                int i5 = i2;
                if ((i4 + B) - j3 >= i3) {
                    break;
                }
                int i6 = (int) (B - j3);
                i4 += i6;
                if (k == 1718909296) {
                    if (i6 < 8) {
                        return false;
                    }
                    em5Var.I(i6);
                    mb2Var.peekFully(em5Var.a, 0, i6);
                    int i7 = i6 / 4;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= i7) {
                            break;
                        }
                        if (i8 == 1) {
                            em5Var.N(4);
                        } else if (a(em5Var.k())) {
                            z5 = true;
                            break;
                        }
                        i8++;
                    }
                    if (!z5) {
                        return false;
                    }
                } else if (i6 != 0) {
                    mb2Var.advancePeekPosition(i6);
                }
                i2 = i5;
                j2 = -1;
                z4 = false;
            }
        }
        z2 = true;
        z3 = false;
        if (!z5 || z != z3) {
            return false;
        }
        return z2;
    }

    public static boolean d(mb2 mb2Var) {
        return c(mb2Var, false);
    }
}
