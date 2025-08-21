package y0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class b implements Parcelable.Creator<Scope> {
    @Override // android.os.Parcelable.Creator
    public final Scope createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        int i6 = 0;
        String str = null;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i7 = 65535 & readInt;
            if (i7 != 1) {
                if (i7 != 2) {
                    b1.b.k(parcel, readInt);
                } else {
                    str = b1.b.c(parcel, readInt);
                }
            } else {
                i6 = b1.b.h(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new Scope(i6, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Scope[] newArray(int i6) {
        return new Scope[i6];
    }
}
