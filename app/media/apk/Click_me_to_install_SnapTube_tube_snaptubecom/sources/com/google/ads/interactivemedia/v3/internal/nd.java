package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class nd {
    public final int a;
    public final int[] b;
    public final long[] c;
    private final Uri[] d;

    public nd() {
        this(-1, new int[0], new Uri[0], new long[0]);
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.b;
            if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nd.class == obj.getClass()) {
            nd ndVar = (nd) obj;
            if (this.a == ndVar.a && Arrays.equals(this.d, ndVar.d) && Arrays.equals(this.b, ndVar.b) && Arrays.equals(this.c, ndVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.c);
    }

    private nd(int i, int[] iArr, Uri[] uriArr, long[] jArr) {
        qi.b(iArr.length == uriArr.length);
        this.a = -1;
        this.b = iArr;
        this.d = uriArr;
        this.c = jArr;
    }

    public final boolean a() {
        return this.a == -1 || a(-1) < this.a;
    }
}
