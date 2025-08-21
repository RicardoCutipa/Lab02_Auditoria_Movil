package com.google.ads.interactivemedia.v3.internal;
/* loaded from: classes2.dex */
final class hu {
    public final hr a;
    public final int b;
    public final long[] c;
    public final int[] d;
    public final int e;
    public final long[] f;
    public final int[] g;
    public final long h;

    public hu(hr hrVar, long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
        boolean z;
        boolean z2;
        if (iArr.length == jArr2.length) {
            z = true;
        } else {
            z = false;
        }
        qi.b(z);
        if (jArr.length == jArr2.length) {
            z2 = true;
        } else {
            z2 = false;
        }
        qi.b(z2);
        qi.b(iArr2.length == jArr2.length);
        this.a = hrVar;
        this.c = jArr;
        this.d = iArr;
        this.e = i;
        this.f = jArr2;
        this.g = iArr2;
        this.h = j;
        this.b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public final int a(long j) {
        for (int a = vf.a(this.f, j, true, false); a >= 0; a--) {
            if ((this.g[a] & 1) != 0) {
                return a;
            }
        }
        return -1;
    }

    public final int b(long j) {
        for (int b = vf.b(this.f, j, true, false); b < this.f.length; b++) {
            if ((this.g[b] & 1) != 0) {
                return b;
            }
        }
        return -1;
    }
}
