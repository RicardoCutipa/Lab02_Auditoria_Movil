package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.util.SparseArray;
/* loaded from: classes2.dex */
public final class st {
    private final Context a;
    private SparseArray<Long> b;
    private int c;
    private ua d;

    public st(Context context) {
        Context applicationContext;
        if (context == null) {
            applicationContext = null;
        } else {
            applicationContext = context.getApplicationContext();
        }
        this.a = applicationContext;
        int[] iArr = ss.a.get(vf.b(context));
        iArr = iArr == null ? new int[]{2, 2, 2, 2} : iArr;
        SparseArray<Long> sparseArray = new SparseArray<>(6);
        sparseArray.append(0, 1000000L);
        long[] jArr = ss.b;
        sparseArray.append(2, Long.valueOf(jArr[iArr[0]]));
        sparseArray.append(3, Long.valueOf(ss.c[iArr[1]]));
        sparseArray.append(4, Long.valueOf(ss.d[iArr[2]]));
        sparseArray.append(5, Long.valueOf(ss.e[iArr[3]]));
        sparseArray.append(7, Long.valueOf(jArr[iArr[0]]));
        this.b = sparseArray;
        this.c = 2000;
        this.d = ua.a;
    }

    public final ss a() {
        return new ss(this.a, this.b, this.c, this.d, false, (byte) 0);
    }
}
