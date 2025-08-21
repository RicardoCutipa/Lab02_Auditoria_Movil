package p1;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n implements Parcelable.Creator<k> {
    @Override // android.os.Parcelable.Creator
    public final k createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        String str = null;
        j jVar = null;
        String str2 = null;
        long j6 = 0;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i6 = 65535 & readInt;
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            b1.b.k(parcel, readInt);
                        } else {
                            j6 = b1.b.i(parcel, readInt);
                        }
                    } else {
                        str2 = b1.b.c(parcel, readInt);
                    }
                } else {
                    jVar = (j) b1.b.b(parcel, readInt, j.CREATOR);
                }
            } else {
                str = b1.b.c(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new k(str, jVar, str2, j6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ k[] newArray(int i6) {
        return new k[i6];
    }
}
