package com.google.ads.interactivemedia.v3.internal;

import android.util.Log;
/* loaded from: classes2.dex */
public class nj {
    private final int[] a;
    private final mq[] b;

    public nj(int[] iArr, mq[] mqVarArr) {
        this.a = iArr;
        this.b = mqVarArr;
    }

    public gc a(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return this.b[i2];
                }
                i2++;
            } else {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i);
                Log.e("BaseMediaChunkOutput", sb.toString());
                return new fp();
            }
        }
    }

    public int[] a() {
        int[] iArr = new int[this.b.length];
        int i = 0;
        while (true) {
            mq[] mqVarArr = this.b;
            if (i >= mqVarArr.length) {
                return iArr;
            }
            mq mqVar = mqVarArr[i];
            if (mqVar != null) {
                iArr[i] = mqVar.c();
            }
            i++;
        }
    }

    public void a(long j) {
        mq[] mqVarArr;
        for (mq mqVar : this.b) {
            if (mqVar != null) {
                mqVar.a(j);
            }
        }
    }
}
