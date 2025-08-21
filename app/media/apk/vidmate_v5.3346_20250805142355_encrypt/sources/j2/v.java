package j2;

import android.os.Binder;
import android.os.Process;
import android.util.Log;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class v extends Binder {

    /* renamed from: a  reason: collision with root package name */
    public final s0.h f2065a;

    public v(s0.h hVar) {
        this.f2065a = hVar;
    }

    public final void a(x xVar) {
        if (Binder.getCallingUid() == Process.myUid()) {
            Log.isLoggable("FirebaseInstanceId", 3);
            this.f2065a.a(xVar.f2069a).c(z.f2076a, new a2.b(10, xVar));
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
