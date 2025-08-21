package p1;

import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class p7 implements Parcelable.Creator<n7> {
    @Override // android.os.Parcelable.Creator
    public final n7 createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        String str = null;
        String str2 = null;
        y6 y6Var = null;
        String str3 = null;
        k kVar = null;
        k kVar2 = null;
        k kVar3 = null;
        boolean z5 = false;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            switch (65535 & readInt) {
                case 2:
                    str = b1.b.c(parcel, readInt);
                    break;
                case 3:
                    str2 = b1.b.c(parcel, readInt);
                    break;
                case 4:
                    y6Var = (y6) b1.b.b(parcel, readInt, y6.CREATOR);
                    break;
                case 5:
                    j6 = b1.b.i(parcel, readInt);
                    break;
                case 6:
                    z5 = b1.b.f(parcel, readInt);
                    break;
                case 7:
                    str3 = b1.b.c(parcel, readInt);
                    break;
                case 8:
                    kVar = (k) b1.b.b(parcel, readInt, k.CREATOR);
                    break;
                case 9:
                    j7 = b1.b.i(parcel, readInt);
                    break;
                case 10:
                    kVar2 = (k) b1.b.b(parcel, readInt, k.CREATOR);
                    break;
                case 11:
                    j8 = b1.b.i(parcel, readInt);
                    break;
                case 12:
                    kVar3 = (k) b1.b.b(parcel, readInt, k.CREATOR);
                    break;
                default:
                    b1.b.k(parcel, readInt);
                    break;
            }
        }
        b1.b.e(parcel, l6);
        return new n7(str, str2, y6Var, j6, z5, str3, kVar, j7, kVar2, j8, kVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ n7[] newArray(int i6) {
        return new n7[i6];
    }
}
