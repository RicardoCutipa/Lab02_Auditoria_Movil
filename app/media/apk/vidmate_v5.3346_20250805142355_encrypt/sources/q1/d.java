package q1;

import a1.o;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator<c> {
    @Override // android.os.Parcelable.Creator
    public final c createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        x0.b bVar = null;
        o oVar = null;
        int i6 = 0;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i7 = 65535 & readInt;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        b1.b.k(parcel, readInt);
                    } else {
                        oVar = (o) b1.b.b(parcel, readInt, o.CREATOR);
                    }
                } else {
                    bVar = (x0.b) b1.b.b(parcel, readInt, x0.b.CREATOR);
                }
            } else {
                i6 = b1.b.h(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new c(i6, bVar, oVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ c[] newArray(int i6) {
        return new c[i6];
    }
}
