package a1;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class r implements Parcelable.Creator<o> {
    @Override // android.os.Parcelable.Creator
    public final o createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        IBinder iBinder = null;
        x0.b bVar = null;
        int i6 = 0;
        boolean z5 = false;
        boolean z6 = false;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i7 = 65535 & readInt;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 != 4) {
                            if (i7 != 5) {
                                b1.b.k(parcel, readInt);
                            } else {
                                z6 = b1.b.f(parcel, readInt);
                            }
                        } else {
                            z5 = b1.b.f(parcel, readInt);
                        }
                    } else {
                        bVar = (x0.b) b1.b.b(parcel, readInt, x0.b.CREATOR);
                    }
                } else {
                    iBinder = b1.b.g(parcel, readInt);
                }
            } else {
                i6 = b1.b.h(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new o(i6, iBinder, bVar, z5, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ o[] newArray(int i6) {
        return new o[i6];
    }
}
