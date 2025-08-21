package o;

import net.pubnative.mediation.adapter.network.SnaptubeNetworkAdapter;
import o.qd0;
/* loaded from: classes5.dex */
public abstract class le9 {
    public static final byte[] a = ne9.a("0123456789abcdef");

    public static final qd0.c a(qd0 qd0Var, qd0.c cVar) {
        boolean z;
        cr3.f(qd0Var, "<this>");
        cr3.f(cVar, "unsafeCursor");
        qd0.c f = qe9.f(cVar);
        if (f.a == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f.a = qd0Var;
            f.b = true;
            return f;
        }
        throw new IllegalStateException("already attached to a buffer".toString());
    }

    public static final byte[] b() {
        return a;
    }

    public static final boolean c(k17 k17Var, int i, byte[] bArr, int i2, int i3) {
        cr3.f(k17Var, SnaptubeNetworkAdapter.SEGMENT);
        cr3.f(bArr, "bytes");
        int i4 = k17Var.c;
        byte[] bArr2 = k17Var.a;
        while (i2 < i3) {
            if (i == i4) {
                k17Var = k17Var.f;
                cr3.c(k17Var);
                byte[] bArr3 = k17Var.a;
                bArr2 = bArr3;
                i = k17Var.b;
                i4 = k17Var.c;
            }
            if (bArr2[i] != bArr[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public static final String d(qd0 qd0Var, long j) {
        cr3.f(qd0Var, "<this>");
        if (j > 0) {
            long j2 = j - 1;
            if (qd0Var.m(j2) == ((byte) 13)) {
                String readUtf8 = qd0Var.readUtf8(j2);
                qd0Var.skip(2L);
                return readUtf8;
            }
        }
        String readUtf82 = qd0Var.readUtf8(j);
        qd0Var.skip(1L);
        return readUtf82;
    }

    public static final int e(qd0 qd0Var, qj5 qj5Var, boolean z) {
        int i;
        int i2;
        boolean z2;
        k17 k17Var;
        int i3;
        int i4;
        cr3.f(qd0Var, "<this>");
        cr3.f(qj5Var, "options");
        k17 k17Var2 = qd0Var.a;
        if (k17Var2 == null) {
            if (z) {
                return -2;
            }
            return -1;
        }
        byte[] bArr = k17Var2.a;
        int i5 = k17Var2.b;
        int i6 = k17Var2.c;
        int[] e = qj5Var.e();
        k17 k17Var3 = k17Var2;
        int i7 = 0;
        int i8 = -1;
        loop0: while (true) {
            int i9 = i7 + 1;
            int i10 = e[i7];
            int i11 = i7 + 2;
            int i12 = e[i9];
            if (i12 != -1) {
                i8 = i12;
            }
            if (k17Var3 == null) {
                break;
            }
            if (i10 < 0) {
                int i13 = i11 + (i10 * (-1));
                while (true) {
                    int i14 = i5 + 1;
                    int i15 = i11 + 1;
                    if ((bArr[i5] & 255) != e[i11]) {
                        return i8;
                    }
                    if (i15 == i13) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (i14 == i6) {
                        cr3.c(k17Var3);
                        k17 k17Var4 = k17Var3.f;
                        cr3.c(k17Var4);
                        i4 = k17Var4.b;
                        byte[] bArr2 = k17Var4.a;
                        i3 = k17Var4.c;
                        if (k17Var4 == k17Var2) {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr2;
                            k17Var = null;
                        } else {
                            k17Var = k17Var4;
                            bArr = bArr2;
                        }
                    } else {
                        k17Var = k17Var3;
                        i3 = i6;
                        i4 = i14;
                    }
                    if (z2) {
                        i2 = e[i15];
                        i = i4;
                        i6 = i3;
                        k17Var3 = k17Var;
                        break;
                    }
                    i5 = i4;
                    i6 = i3;
                    k17Var3 = k17Var;
                    i11 = i15;
                }
            } else {
                i = i5 + 1;
                int i16 = bArr[i5] & 255;
                int i17 = i11 + i10;
                while (i11 != i17) {
                    if (i16 == e[i11]) {
                        i2 = e[i11 + i10];
                        if (i == i6) {
                            k17Var3 = k17Var3.f;
                            cr3.c(k17Var3);
                            i = k17Var3.b;
                            bArr = k17Var3.a;
                            i6 = k17Var3.c;
                            if (k17Var3 == k17Var2) {
                                k17Var3 = null;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
                return i8;
            }
            if (i2 >= 0) {
                return i2;
            }
            i7 = -i2;
            i5 = i;
        }
        if (z) {
            return -2;
        }
        return i8;
    }

    public static /* synthetic */ int f(qd0 qd0Var, qj5 qj5Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return e(qd0Var, qj5Var, z);
    }
}
