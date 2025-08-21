package n1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class bb extends a implements za {
    public bb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // n1.za
    public final void f(Bundle bundle) {
        Parcel E = E();
        q.c(E, bundle);
        G(E, 1);
    }
}
