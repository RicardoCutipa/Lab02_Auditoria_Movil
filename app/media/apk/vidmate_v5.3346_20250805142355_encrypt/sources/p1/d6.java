package p1;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class d6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f3499a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e7 f3500b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f3501c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c6 f3502d;

    public d6(c6 c6Var, AtomicReference atomicReference, e7 e7Var, boolean z5) {
        this.f3502d = c6Var;
        this.f3499a = atomicReference;
        this.f3500b = e7Var;
        this.f3501c = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c6 c6Var;
        e3 e3Var;
        synchronized (this.f3499a) {
            try {
                c6Var = this.f3502d;
                e3Var = c6Var.e;
            } catch (RemoteException e) {
                this.f3502d.k().f3767g.a(e, "Failed to get all user properties; remote exception");
                this.f3499a.notify();
            }
            if (e3Var == null) {
                c6Var.k().f3767g.b("Failed to get all user properties; not connected to service");
                this.f3499a.notify();
                return;
            }
            this.f3499a.set(e3Var.p(this.f3500b, this.f3501c));
            this.f3502d.H();
            this.f3499a.notify();
        }
    }
}
