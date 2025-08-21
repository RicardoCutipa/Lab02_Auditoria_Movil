package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
/* loaded from: classes2.dex */
public class rx implements Parcelable {
    public final String v;
    public final String w;
    public final boolean x;
    public final int y;
    public static final rx u = new rx();
    public static final Parcelable.Creator<rx> CREATOR = new ry();

    public rx() {
        this(null, null, false, 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            rx rxVar = (rx) obj;
            if (TextUtils.equals(this.v, rxVar.v) && TextUtils.equals(this.w, rxVar.w) && this.x == rxVar.x && this.y == rxVar.y) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String str = this.v;
        int i = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (hashCode + 31) * 31;
        String str2 = this.w;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return ((((i2 + i) * 31) + (this.x ? 1 : 0)) * 31) + this.y;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        vf.a(parcel, this.x);
        parcel.writeInt(this.y);
    }

    public rx(String str, String str2, boolean z, int i) {
        this.v = vf.b(str);
        this.w = vf.b(str2);
        this.x = z;
        this.y = i;
    }

    public rx(Parcel parcel) {
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = vf.a(parcel);
        this.y = parcel.readInt();
    }
}
