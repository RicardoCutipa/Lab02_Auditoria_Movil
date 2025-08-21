package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class mz implements Parcelable {
    public final int b;
    private final mx[] c;
    private int d;
    public static final mz a = new mz(new mx[0]);
    public static final Parcelable.Creator<mz> CREATOR = new na();

    public mz(mx... mxVarArr) {
        this.c = mxVarArr;
        this.b = mxVarArr.length;
    }

    public final mx a(int i) {
        return this.c[i];
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mz.class == obj.getClass()) {
            mz mzVar = (mz) obj;
            if (this.b == mzVar.b && Arrays.equals(this.c, mzVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = Arrays.hashCode(this.c);
        }
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        for (int i2 = 0; i2 < this.b; i2++) {
            parcel.writeParcelable(this.c[i2], 0);
        }
    }

    public final int a(mx mxVar) {
        for (int i = 0; i < this.b; i++) {
            if (this.c[i] == mxVar) {
                return i;
            }
        }
        return -1;
    }

    public mz(Parcel parcel) {
        int readInt = parcel.readInt();
        this.b = readInt;
        this.c = new mx[readInt];
        for (int i = 0; i < this.b; i++) {
            this.c[i] = (mx) parcel.readParcelable(mx.class.getClassLoader());
        }
    }
}
