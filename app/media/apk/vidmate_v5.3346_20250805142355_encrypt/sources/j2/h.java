package j2;

import android.os.Bundle;
import android.util.Log;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class h extends j {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(int i6, Bundle bundle, int i7) {
        super(i6, 2, bundle);
        this.e = i7;
        if (i7 != 1) {
        } else {
            super(i6, 1, bundle);
        }
    }

    @Override // j2.j
    public final void a(Bundle bundle) {
        switch (this.e) {
            case 0:
                if (bundle.getBoolean("ack", false)) {
                    Log.isLoggable("MessengerIpcClient", 3);
                    this.f2031b.a(null);
                    return;
                }
                b(new i(4, "Invalid response to one way request"));
                return;
            default:
                Bundle bundle2 = bundle.getBundle("data");
                if (bundle2 == null) {
                    bundle2 = Bundle.EMPTY;
                }
                Log.isLoggable("MessengerIpcClient", 3);
                this.f2031b.a(bundle2);
                return;
        }
    }

    @Override // j2.j
    public final boolean c() {
        switch (this.e) {
            case 0:
                return true;
            default:
                return false;
        }
    }
}
