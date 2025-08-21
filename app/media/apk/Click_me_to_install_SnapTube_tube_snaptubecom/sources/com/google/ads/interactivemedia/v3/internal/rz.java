package com.google.ads.interactivemedia.v3.internal;

import android.util.Pair;
/* loaded from: classes2.dex */
public abstract class rz {
    private sh a;

    public rz() {
    }

    public abstract Pair<ck[], rt[]> a(rp rpVar, int[][][] iArr, int[] iArr2) throws aw;

    public void a(Object obj) {
    }

    public rz(byte b) {
        this();
    }

    public final void a(sa saVar, sh shVar) {
        this.a = shVar;
    }

    public sb a(cj[] cjVarArr, mz mzVar) throws aw {
        int[] iArr = new int[cjVarArr.length + 1];
        int length = cjVarArr.length + 1;
        mx[][] mxVarArr = new mx[length];
        int[][][] iArr2 = new int[cjVarArr.length + 1][];
        for (int i = 0; i < length; i++) {
            int i2 = mzVar.b;
            mxVarArr[i] = new mx[i2];
            iArr2[i] = new int[i2];
        }
        int[] a = a(cjVarArr);
        for (int i3 = 0; i3 < mzVar.b; i3++) {
            mx a2 = mzVar.a(i3);
            int a3 = a(cjVarArr, a2);
            int[] a4 = a3 == cjVarArr.length ? new int[a2.a] : a(cjVarArr[a3], a2);
            int i4 = iArr[a3];
            mxVarArr[a3][i4] = a2;
            iArr2[a3][i4] = a4;
            iArr[a3] = i4 + 1;
        }
        mz[] mzVarArr = new mz[cjVarArr.length];
        int[] iArr3 = new int[cjVarArr.length];
        for (int i5 = 0; i5 < cjVarArr.length; i5++) {
            int i6 = iArr[i5];
            mzVarArr[i5] = new mz((mx[]) vf.a(mxVarArr[i5], i6));
            iArr2[i5] = (int[][]) vf.a(iArr2[i5], i6);
            iArr3[i5] = cjVarArr[i5].a();
        }
        rp rpVar = new rp(iArr3, mzVarArr, a, iArr2, new mz((mx[]) vf.a(mxVarArr[cjVarArr.length], iArr[cjVarArr.length])));
        Pair<ck[], rt[]> a5 = a(rpVar, iArr2, a);
        return new sb((ck[]) a5.first, (rt[]) a5.second, rpVar);
    }

    public final sh a() {
        return (sh) qi.a(this.a);
    }

    private static int a(cj[] cjVarArr, mx mxVar) throws aw {
        int length = cjVarArr.length;
        int i = 0;
        for (int i2 = 0; i2 < cjVarArr.length; i2++) {
            cj cjVar = cjVarArr[i2];
            for (int i3 = 0; i3 < mxVar.a; i3++) {
                int a = cjVar.a(mxVar.a(i3)) & 7;
                if (a > i) {
                    if (a == 4) {
                        return i2;
                    }
                    length = i2;
                    i = a;
                }
            }
        }
        return length;
    }

    private static int[] a(cj cjVar, mx mxVar) throws aw {
        int[] iArr = new int[mxVar.a];
        for (int i = 0; i < mxVar.a; i++) {
            iArr[i] = cjVar.a(mxVar.a(i));
        }
        return iArr;
    }

    private static int[] a(cj[] cjVarArr) throws aw {
        int length = cjVarArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = cjVarArr[i].s();
        }
        return iArr;
    }
}
