package n1;

import android.os.Bundle;
import android.os.Parcel;
import n1.jb;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class db extends e1 implements ab {
    public db() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // n1.e1
    public final boolean E(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            int a6 = ((jb.c) this).a();
            parcel2.writeNoException();
            parcel2.writeInt(a6);
        } else {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            jb.c cVar = (jb.c) this;
            cVar.s(parcel.readLong(), (Bundle) q.a(parcel, Bundle.CREATOR), readString, readString2);
            parcel2.writeNoException();
        }
        return true;
    }
}
