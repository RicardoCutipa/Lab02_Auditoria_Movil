package x0;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class l implements Parcelable.Creator<b> {
    @Override // android.os.Parcelable.Creator
    public final b createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        PendingIntent pendingIntent = null;
        String str = null;
        int i6 = 0;
        int i7 = 0;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i8 = 65535 & readInt;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            b1.b.k(parcel, readInt);
                        } else {
                            str = b1.b.c(parcel, readInt);
                        }
                    } else {
                        pendingIntent = (PendingIntent) b1.b.b(parcel, readInt, PendingIntent.CREATOR);
                    }
                } else {
                    i7 = b1.b.h(parcel, readInt);
                }
            } else {
                i6 = b1.b.h(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new b(i6, i7, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b[] newArray(int i6) {
        return new b[i6];
    }
}
