package n1;

import android.os.Bundle;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class ya extends e1 implements za {
    public ya() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // n1.e1
    public final boolean E(int i6, Parcel parcel, Parcel parcel2) {
        if (i6 == 1) {
            ((q8) this).f((Bundle) q.a(parcel, Bundle.CREATOR));
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
