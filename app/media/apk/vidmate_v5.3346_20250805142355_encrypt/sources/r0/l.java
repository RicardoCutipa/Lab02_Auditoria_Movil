package r0;

import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.messaging.FirebaseMessaging;
import j2.x;
/* compiled from: WorkInitializer.java */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4250a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4251b;

    public /* synthetic */ l(int i6, Object obj) {
        this.f4250a = i6;
        this.f4251b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = false;
        switch (this.f4250a) {
            case 0:
                m mVar = (m) this.f4251b;
                mVar.f4255d.a(new a2.b(6, mVar));
                return;
            case 1:
                x xVar = (x) this.f4251b;
                String action = xVar.f2069a.getAction();
                StringBuilder sb = new StringBuilder(k3.e.c(action, 61));
                sb.append("Service took too long to process intent: ");
                sb.append(action);
                sb.append(" App may get closed.");
                Log.w("FirebaseInstanceId", sb.toString());
                xVar.f2070b.c(null);
                return;
            case 2:
                FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) this.f4251b;
                if (firebaseInstanceId.f994h.a()) {
                    firebaseInstanceId.i();
                    return;
                }
                return;
            case 3:
                Object obj = m2.b.f2479l;
                ((m2.b) this.f4251b).b(false);
                return;
            default:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f4251b;
                if (firebaseMessaging.f1003a.f994h.a()) {
                    r2.m mVar2 = firebaseMessaging.f1004b;
                    synchronized (mVar2) {
                        synchronized (mVar2) {
                            if (mVar2.e() != null) {
                                z5 = true;
                            }
                        }
                        return;
                    }
                    if (z5) {
                        synchronized (mVar2) {
                            if (!mVar2.f4292f) {
                                mVar2.b(0L);
                            }
                        }
                    }
                    return;
                }
                return;
        }
    }
}
