package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.CommentFrame;
/* loaded from: classes2.dex */
public final class ki extends kp {
    public static final Parcelable.Creator<ki> CREATOR = new kj();
    public final String a;
    public final String b;
    private final String d;

    public ki(String str, String str2, String str3) {
        super(CommentFrame.ID);
        this.d = str;
        this.a = str2;
        this.b = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ki.class == obj.getClass()) {
            ki kiVar = (ki) obj;
            if (vf.a((Object) this.a, (Object) kiVar.a) && vf.a((Object) this.d, (Object) kiVar.d) && vf.a((Object) this.b, (Object) kiVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.d;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = (i + 527) * 31;
        String str2 = this.a;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.b;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i5 + i3;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.kp
    public final String toString() {
        String str = this.c;
        String str2 = this.d;
        String str3 = this.a;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 25 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": language=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.b);
    }

    public ki(Parcel parcel) {
        super(CommentFrame.ID);
        this.d = (String) vf.a(parcel.readString());
        this.a = (String) vf.a(parcel.readString());
        this.b = (String) vf.a(parcel.readString());
    }
}
