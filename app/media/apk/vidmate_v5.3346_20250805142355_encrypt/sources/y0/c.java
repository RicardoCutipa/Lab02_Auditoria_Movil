package y0;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final Status createFromParcel(Parcel parcel) {
        int l6 = b1.b.l(parcel);
        String str = null;
        PendingIntent pendingIntent = null;
        int i6 = 0;
        int i7 = 0;
        while (parcel.dataPosition() < l6) {
            int readInt = parcel.readInt();
            int i8 = 65535 & readInt;
            if (i8 != 1) {
                if (i8 != 2) {
                    if (i8 != 3) {
                        if (i8 != 1000) {
                            b1.b.k(parcel, readInt);
                        } else {
                            i6 = b1.b.h(parcel, readInt);
                        }
                    } else {
                        pendingIntent = (PendingIntent) b1.b.b(parcel, readInt, PendingIntent.CREATOR);
                    }
                } else {
                    str = b1.b.c(parcel, readInt);
                }
            } else {
                i7 = b1.b.h(parcel, readInt);
            }
        }
        b1.b.e(parcel, l6);
        return new Status(i6, i7, pendingIntent, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i6) {
        return new Status[i6];
    }
}
