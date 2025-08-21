package n1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class cb extends a implements ab {
    public cb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // n1.ab
    public final int a() {
        Parcel F = F(E(), 2);
        int readInt = F.readInt();
        F.recycle();
        return readInt;
    }

    @Override // n1.ab
    public final void s(long j6, Bundle bundle, String str, String str2) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        q.c(E, bundle);
        E.writeLong(j6);
        G(E, 1);
    }
}
