package n1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class e3 extends a implements v1 {
    public e3(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // n1.v1
    public final Bundle f(Bundle bundle) {
        Parcel E = E();
        q.c(E, bundle);
        Parcel F = F(E, 1);
        Bundle bundle2 = (Bundle) q.a(F, Bundle.CREATOR);
        F.recycle();
        return bundle2;
    }
}
