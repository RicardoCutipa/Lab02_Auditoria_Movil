package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.video.spherical.Projection;
import java.util.ArrayList;
import java.util.zip.Inflater;
import o.dm5;
import o.em5;
import o.ni8;
/* loaded from: classes2.dex */
public abstract class a {
    public static Projection a(byte[] bArr, int i) {
        ArrayList arrayList;
        em5 em5Var = new em5(bArr);
        try {
            if (c(em5Var)) {
                arrayList = f(em5Var);
            } else {
                arrayList = e(em5Var);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                return null;
            }
            return new Projection((Projection.a) arrayList.get(0), (Projection.a) arrayList.get(1), i);
        }
        return new Projection((Projection.a) arrayList.get(0), i);
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    public static boolean c(em5 em5Var) {
        em5Var.N(4);
        int k = em5Var.k();
        em5Var.M(0);
        if (k != 1886547818) {
            return false;
        }
        return true;
    }

    public static Projection.a d(em5 em5Var) {
        int k = em5Var.k();
        if (k > 10000) {
            return null;
        }
        float[] fArr = new float[k];
        for (int i = 0; i < k; i++) {
            fArr[i] = em5Var.j();
        }
        int k2 = em5Var.k();
        if (k2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double log = Math.log(2.0d);
        int ceil = (int) Math.ceil(Math.log(k * 2.0d) / log);
        dm5 dm5Var = new dm5(em5Var.a);
        int i2 = 8;
        dm5Var.o(em5Var.c() * 8);
        float[] fArr2 = new float[k2 * 5];
        int i3 = 5;
        int[] iArr = new int[5];
        int i4 = 0;
        int i5 = 0;
        while (i4 < k2) {
            int i6 = 0;
            while (i6 < i3) {
                int b = iArr[i6] + b(dm5Var.h(ceil));
                if (b >= k || b < 0) {
                    return null;
                }
                fArr2[i5] = fArr[b];
                iArr[i6] = b;
                i6++;
                i5++;
                i3 = 5;
            }
            i4++;
            i3 = 5;
        }
        dm5Var.o((dm5Var.e() + 7) & (-8));
        int i7 = 32;
        int h = dm5Var.h(32);
        Projection.b[] bVarArr = new Projection.b[h];
        int i8 = 0;
        while (i8 < h) {
            int h2 = dm5Var.h(i2);
            int h3 = dm5Var.h(i2);
            int h4 = dm5Var.h(i7);
            if (h4 > 128000) {
                return null;
            }
            int ceil2 = (int) Math.ceil(Math.log(k2 * d) / log);
            float[] fArr3 = new float[h4 * 3];
            float[] fArr4 = new float[h4 * 2];
            int i9 = 0;
            for (int i10 = 0; i10 < h4; i10++) {
                i9 += b(dm5Var.h(ceil2));
                if (i9 < 0 || i9 >= k2) {
                    return null;
                }
                int i11 = i10 * 3;
                int i12 = i9 * 5;
                fArr3[i11] = fArr2[i12];
                fArr3[i11 + 1] = fArr2[i12 + 1];
                fArr3[i11 + 2] = fArr2[i12 + 2];
                int i13 = i10 * 2;
                fArr4[i13] = fArr2[i12 + 3];
                fArr4[i13 + 1] = fArr2[i12 + 4];
            }
            bVarArr[i8] = new Projection.b(h2, fArr3, fArr4, h3);
            i8++;
            i7 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new Projection.a(bVarArr);
    }

    public static ArrayList e(em5 em5Var) {
        if (em5Var.z() != 0) {
            return null;
        }
        em5Var.N(7);
        int k = em5Var.k();
        if (k == 1684433976) {
            em5 em5Var2 = new em5();
            Inflater inflater = new Inflater(true);
            try {
                if (!ni8.j0(em5Var, em5Var2, inflater)) {
                    return null;
                }
                inflater.end();
                em5Var = em5Var2;
            } finally {
                inflater.end();
            }
        } else if (k != 1918990112) {
            return null;
        }
        return g(em5Var);
    }

    public static ArrayList f(em5 em5Var) {
        int k;
        em5Var.N(8);
        int c = em5Var.c();
        int d = em5Var.d();
        while (c < d && (k = em5Var.k() + c) > c && k <= d) {
            int k2 = em5Var.k();
            if (k2 != 2037673328 && k2 != 1836279920) {
                em5Var.M(k);
                c = k;
            } else {
                em5Var.L(k);
                return e(em5Var);
            }
        }
        return null;
    }

    public static ArrayList g(em5 em5Var) {
        ArrayList arrayList = new ArrayList();
        int c = em5Var.c();
        int d = em5Var.d();
        while (c < d) {
            int k = em5Var.k() + c;
            if (k <= c || k > d) {
                return null;
            }
            if (em5Var.k() == 1835365224) {
                Projection.a d2 = d(em5Var);
                if (d2 == null) {
                    return null;
                }
                arrayList.add(d2);
            }
            em5Var.M(k);
            c = k;
        }
        return arrayList;
    }
}
