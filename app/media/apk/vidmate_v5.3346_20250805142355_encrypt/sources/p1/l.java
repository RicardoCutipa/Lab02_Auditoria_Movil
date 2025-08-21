package p1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class l implements Parcelable.Creator<j> {
    @Override // android.os.Parcelable.Creator
    public final j createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            if ((65535 & readInt) != 2) {
                b1.b.k(parcel, readInt);
            } else {
                bundle = b1.b.a(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new j(bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ j[] newArray(int i6) {
        return new j[i6];
    }
}
