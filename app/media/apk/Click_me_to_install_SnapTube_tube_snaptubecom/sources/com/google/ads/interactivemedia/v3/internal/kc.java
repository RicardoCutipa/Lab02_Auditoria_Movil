package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class kc extends kp {
    public static final Parcelable.Creator<kc> CREATOR = new kd();
    private final byte[] a;

    public kc(String str, byte[] bArr) {
        super(str);
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kc.class == obj.getClass()) {
            kc kcVar = (kc) obj;
            if (this.c.equals(kcVar.c) && Arrays.equals(this.a, kcVar.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.c.hashCode() + 527) * 31) + Arrays.hashCode(this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeByteArray(this.a);
    }

    public kc(Parcel parcel) {
        super((String) vf.a(parcel.readString()));
        this.a = (byte[]) vf.a(parcel.createByteArray());
    }
}
