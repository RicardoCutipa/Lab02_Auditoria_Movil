package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.ads.interactivemedia.v3.internal.ri;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes2.dex */
public final class rl extends rx {
    private final SparseBooleanArray A;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final int i;
    public final int j;
    public final boolean k;
    public final int l;
    public final int m;
    public final boolean n;

    /* renamed from: o  reason: collision with root package name */
    public final boolean f173o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final int t;
    private final SparseArray<Map<mz, ri.a>> z;
    public static final rl a = new rl();
    public static final Parcelable.Creator<rl> CREATOR = new rm();

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private rl() {
        /*
            r26 = this;
            r0 = r26
            com.google.ads.interactivemedia.v3.internal.rx r1 = com.google.ads.interactivemedia.v3.internal.rx.u
            java.lang.String r11 = r1.v
            java.lang.String r2 = r1.w
            r17 = r2
            boolean r2 = r1.x
            r18 = r2
            int r1 = r1.y
            r19 = r1
            android.util.SparseArray r1 = new android.util.SparseArray
            r24 = r1
            r1.<init>()
            android.util.SparseBooleanArray r1 = new android.util.SparseBooleanArray
            r25 = r1
            r1.<init>()
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 2147483647(0x7fffffff, float:NaN)
            r5 = 1
            r6 = 0
            r7 = 1
            r8 = 2147483647(0x7fffffff, float:NaN)
            r9 = 2147483647(0x7fffffff, float:NaN)
            r10 = 1
            r12 = 2147483647(0x7fffffff, float:NaN)
            r13 = 2147483647(0x7fffffff, float:NaN)
            r14 = 1
            r15 = 0
            r16 = 0
            r20 = 0
            r21 = 0
            r22 = 1
            r23 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.ads.interactivemedia.v3.internal.rl.<init>():void");
    }

    public final boolean a(int i) {
        return this.A.get(i);
    }

    public final ri.a b(int i, mz mzVar) {
        Map<mz, ri.a> map = this.z.get(i);
        if (map != null) {
            return map.get(mzVar);
        }
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rx, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rx
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rl.class == obj.getClass()) {
            rl rlVar = (rl) obj;
            if (super.equals(obj) && this.b == rlVar.b && this.c == rlVar.c && this.d == rlVar.d && this.e == rlVar.e && this.f == rlVar.f && this.g == rlVar.g && this.h == rlVar.h && this.k == rlVar.k && this.i == rlVar.i && this.j == rlVar.j && this.l == rlVar.l && this.m == rlVar.m && this.n == rlVar.n && this.f173o == rlVar.f173o && this.p == rlVar.p && this.q == rlVar.q && this.r == rlVar.r && this.s == rlVar.s && this.t == rlVar.t) {
                SparseBooleanArray sparseBooleanArray = this.A;
                SparseBooleanArray sparseBooleanArray2 = rlVar.A;
                int size = sparseBooleanArray.size();
                if (sparseBooleanArray2.size() == size) {
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i)) < 0) {
                                break;
                            }
                            i++;
                        } else {
                            SparseArray<Map<mz, ri.a>> sparseArray = this.z;
                            SparseArray<Map<mz, ri.a>> sparseArray2 = rlVar.z;
                            int size2 = sparseArray.size();
                            if (sparseArray2.size() == size2) {
                                for (int i2 = 0; i2 < size2; i2++) {
                                    int indexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i2));
                                    if (indexOfKey >= 0) {
                                        Map<mz, ri.a> valueAt = sparseArray.valueAt(i2);
                                        Map<mz, ri.a> valueAt2 = sparseArray2.valueAt(indexOfKey);
                                        if (valueAt2.size() == valueAt.size()) {
                                            for (Map.Entry<mz, ri.a> entry : valueAt.entrySet()) {
                                                mz key = entry.getKey();
                                                if (valueAt2.containsKey(key)) {
                                                    if (!vf.a(entry.getValue(), valueAt2.get(key))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rx
    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((((super.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31) + this.l) * 31) + this.m) * 31) + (this.n ? 1 : 0)) * 31) + (this.f173o ? 1 : 0)) * 31) + (this.p ? 1 : 0)) * 31) + (this.q ? 1 : 0)) * 31) + (this.r ? 1 : 0)) * 31) + (this.s ? 1 : 0)) * 31) + this.t;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.rx, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        vf.a(parcel, this.f);
        vf.a(parcel, this.g);
        vf.a(parcel, this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        vf.a(parcel, this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        vf.a(parcel, this.n);
        vf.a(parcel, this.f173o);
        vf.a(parcel, this.p);
        vf.a(parcel, this.q);
        vf.a(parcel, this.r);
        vf.a(parcel, this.s);
        parcel.writeInt(this.t);
        SparseArray<Map<mz, ri.a>> sparseArray = this.z;
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            int keyAt = sparseArray.keyAt(i2);
            Map<mz, ri.a> valueAt = sparseArray.valueAt(i2);
            int size2 = valueAt.size();
            parcel.writeInt(keyAt);
            parcel.writeInt(size2);
            for (Map.Entry<mz, ri.a> entry : valueAt.entrySet()) {
                parcel.writeParcelable(entry.getKey(), 0);
                parcel.writeParcelable(entry.getValue(), 0);
            }
        }
        parcel.writeSparseBooleanArray(this.A);
    }

    private rl(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, int i5, int i6, boolean z4, String str, int i7, int i8, boolean z5, boolean z6, boolean z7, String str2, boolean z8, int i9, boolean z9, boolean z10, boolean z11, int i10, SparseArray<Map<mz, ri.a>> sparseArray, SparseBooleanArray sparseBooleanArray) {
        super(str, str2, z8, i9);
        this.b = Integer.MAX_VALUE;
        this.c = Integer.MAX_VALUE;
        this.d = Integer.MAX_VALUE;
        this.e = Integer.MAX_VALUE;
        this.f = true;
        this.g = false;
        this.h = true;
        this.i = Integer.MAX_VALUE;
        this.j = Integer.MAX_VALUE;
        this.k = true;
        this.l = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.n = true;
        this.f173o = false;
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = true;
        this.t = 0;
        this.z = sparseArray;
        this.A = sparseBooleanArray;
    }

    public final boolean a(int i, mz mzVar) {
        Map<mz, ri.a> map = this.z.get(i);
        return map != null && map.containsKey(mzVar);
    }

    public rl(Parcel parcel) {
        super(parcel);
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = vf.a(parcel);
        this.g = vf.a(parcel);
        this.h = vf.a(parcel);
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = vf.a(parcel);
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        this.n = vf.a(parcel);
        this.f173o = vf.a(parcel);
        this.p = vf.a(parcel);
        this.q = vf.a(parcel);
        this.r = vf.a(parcel);
        this.s = vf.a(parcel);
        this.t = parcel.readInt();
        int readInt = parcel.readInt();
        SparseArray<Map<mz, ri.a>> sparseArray = new SparseArray<>(readInt);
        for (int i = 0; i < readInt; i++) {
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            HashMap hashMap = new HashMap(readInt3);
            for (int i2 = 0; i2 < readInt3; i2++) {
                hashMap.put((mz) parcel.readParcelable(mz.class.getClassLoader()), (ri.a) parcel.readParcelable(ri.a.class.getClassLoader()));
            }
            sparseArray.put(readInt2, hashMap);
        }
        this.z = sparseArray;
        this.A = (SparseBooleanArray) vf.a(parcel.readSparseBooleanArray());
    }
}
