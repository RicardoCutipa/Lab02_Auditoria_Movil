package x0;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class x implements Parcelable.Creator<u> {
    @Override // android.os.Parcelable.Creator
    public final u createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        boolean z5 = false;
        String str = null;
        IBinder iBinder = null;
        boolean z6 = false;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i6 = 65535 & readInt;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            b1.b.k(parcel, readInt);
                        } else {
                            z6 = b1.b.f(parcel, readInt);
                        }
                    } else {
                        z5 = b1.b.f(parcel, readInt);
                    }
                } else {
                    iBinder = b1.b.g(parcel, readInt);
                }
            } else {
                str = b1.b.c(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new u(str, iBinder, z5, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ u[] newArray(int i6) {
        return new u[i6];
    }
}
