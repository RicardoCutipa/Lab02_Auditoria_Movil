package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ChapterTocFrame;
import java.util.Arrays;
/* loaded from: classes2.dex */
public final class kg extends kp {
    public static final Parcelable.Creator<kg> CREATOR = new kh();
    private final String a;
    private final boolean b;
    private final boolean d;
    private final String[] e;
    private final kp[] f;

    public kg(String str, boolean z, boolean z2, String[] strArr, kp[] kpVarArr) {
        super(ChapterTocFrame.ID);
        this.a = str;
        this.b = z;
        this.d = z2;
        this.e = strArr;
        this.f = kpVarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kg.class == obj.getClass()) {
            kg kgVar = (kg) obj;
            if (this.b == kgVar.b && this.d == kgVar.d && vf.a((Object) this.a, (Object) kgVar.a) && Arrays.equals(this.e, kgVar.e) && Arrays.equals(this.f, kgVar.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = ((((this.b ? 1 : 0) + 527) * 31) + (this.d ? 1 : 0)) * 31;
        String str = this.a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return i2 + i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.e);
        parcel.writeInt(this.f.length);
        for (kp kpVar : this.f) {
            parcel.writeParcelable(kpVar, 0);
        }
    }

    public kg(Parcel parcel) {
        super(ChapterTocFrame.ID);
        this.a = (String) vf.a(parcel.readString());
        this.b = parcel.readByte() != 0;
        this.d = parcel.readByte() != 0;
        this.e = (String[]) vf.a(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f = new kp[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f[i] = (kp) parcel.readParcelable(kp.class.getClassLoader());
        }
    }
}
