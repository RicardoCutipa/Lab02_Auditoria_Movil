package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes2.dex */
public final class js implements Parcelable {
    public static final Parcelable.Creator<js> CREATOR = new jt();
    private final a[] a;

    /* loaded from: classes2.dex */
    public interface a extends Parcelable {
    }

    public js(a... aVarArr) {
        this.a = aVarArr == null ? new a[0] : aVarArr;
    }

    public final int a() {
        return this.a.length;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && js.class == obj.getClass()) {
            return Arrays.equals(this.a, ((js) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a.length);
        for (a aVar : this.a) {
            parcel.writeParcelable(aVar, 0);
        }
    }

    public final a a(int i) {
        return this.a[i];
    }

    public js(List<? extends a> list) {
        a[] aVarArr = new a[list.size()];
        this.a = aVarArr;
        list.toArray(aVarArr);
    }

    public final js a(a... aVarArr) {
        a[] aVarArr2 = this.a;
        a[] aVarArr3 = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length + aVarArr.length);
        System.arraycopy(aVarArr, 0, aVarArr3, this.a.length, aVarArr.length);
        return new js((a[]) vf.a((Object[]) aVarArr3));
    }

    public js(Parcel parcel) {
        this.a = new a[parcel.readInt()];
        int i = 0;
        while (true) {
            a[] aVarArr = this.a;
            if (i >= aVarArr.length) {
                return;
            }
            aVarArr[i] = (a) parcel.readParcelable(a.class.getClassLoader());
            i++;
        }
    }
}
