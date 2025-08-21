package n1;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class gb implements Parcelable.Creator<hb> {
    @Override // android.os.Parcelable.Creator
    public final hb createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        long j6 = 0;
        long j7 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        Bundle bundle = null;
        boolean z5 = false;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 1:
                    j6 = b1.b.i(parcel, readInt);
                    break;
                case 2:
                    j7 = b1.b.i(parcel, readInt);
                    break;
                case 3:
                    z5 = b1.b.f(parcel, readInt);
                    break;
                case 4:
                    str = b1.b.c(parcel, readInt);
                    break;
                case 5:
                    str2 = b1.b.c(parcel, readInt);
                    break;
                case 6:
                    str3 = b1.b.c(parcel, readInt);
                    break;
                case 7:
                    bundle = b1.b.a(parcel, readInt);
                    break;
                default:
                    b1.b.k(parcel, readInt);
                    break;
            }
        }
        b1.b.e(parcel, l6);
        return new hb(j6, j7, z5, str, str2, str3, bundle);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ hb[] newArray(int i6) {
        return new hb[i6];
    }
}
