package p1;

import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class f6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3556a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e7 f3557b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ c6 f3558c;

    public /* synthetic */ f6(c6 c6Var, e7 e7Var, int i6) {
        this.f3556a = i6;
        this.f3558c = c6Var;
        this.f3557b = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3556a) {
            case 0:
                c6 c6Var = this.f3558c;
                e3 e3Var = c6Var.e;
                if (e3Var == null) {
                    c6Var.k().f3767g.b("Discarding data. Failed to send app launch");
                    return;
                }
                try {
                    e3Var.v(this.f3557b);
                    this.f3558c.w().E();
                    this.f3558c.C(e3Var, null, this.f3557b);
                    this.f3558c.H();
                    return;
                } catch (RemoteException e) {
                    this.f3558c.k().f3767g.a(e, "Failed to send app launch to the service");
                    return;
                }
            default:
                c6 c6Var2 = this.f3558c;
                e3 e3Var2 = c6Var2.e;
                if (e3Var2 == null) {
                    c6Var2.k().f3767g.b("Failed to send measurementEnabled to service");
                    return;
                }
                try {
                    e3Var2.D(this.f3557b);
                    this.f3558c.H();
                    return;
                } catch (RemoteException e6) {
                    this.f3558c.k().f3767g.a(e6, "Failed to send measurementEnabled to the service");
                    return;
                }
        }
    }
}
