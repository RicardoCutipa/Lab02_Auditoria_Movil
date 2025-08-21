package x0;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class m implements Parcelable.Creator<d> {
    @Override // android.os.Parcelable.Creator
    public final d createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        String str = null;
        int i6 = 0;
        long j6 = -1;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i7 = 65535 & readInt;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        b1.b.k(parcel, readInt);
                    } else {
                        j6 = b1.b.i(parcel, readInt);
                    }
                } else {
                    i6 = b1.b.h(parcel, readInt);
                }
            } else {
                str = b1.b.c(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new d(str, i6, j6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ d[] newArray(int i6) {
        return new d[i6];
    }
}
