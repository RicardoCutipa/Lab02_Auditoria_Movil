package p1;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;
import n1.za;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class n5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3820a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3821b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3822c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f3823d;
    public final /* synthetic */ Object e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f3824f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o4 f3825g;

    public n5(e5 e5Var, AtomicReference atomicReference, String str, String str2, boolean z5) {
        this.f3820a = 0;
        this.f3825g = e5Var;
        this.e = atomicReference;
        this.f3821b = null;
        this.f3822c = str;
        this.f3824f = str2;
        this.f3823d = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3820a) {
            case 0:
                c6 r6 = ((m4) ((e5) this.f3825g).f98b).r();
                boolean z5 = this.f3823d;
                r6.n();
                r6.y();
                r6.a(new k6(r6, (AtomicReference) this.e, this.f3821b, this.f3822c, (String) this.f3824f, z5, r6.B(false)));
                return;
            default:
                Bundle bundle = new Bundle();
                try {
                    try {
                        o4 o4Var = this.f3825g;
                        e3 e3Var = ((c6) o4Var).e;
                        if (e3Var == null) {
                            ((c6) o4Var).k().f3767g.c("Failed to get user properties; not connected to service", this.f3821b, this.f3822c);
                            ((c6) this.f3825g).p().O((za) this.f3824f, bundle);
                        } else {
                            bundle = c7.C(e3Var.y(this.f3821b, this.f3822c, this.f3823d, (e7) this.e));
                            ((c6) this.f3825g).H();
                            ((c6) this.f3825g).p().O((za) this.f3824f, bundle);
                        }
                        return;
                    } catch (RemoteException e) {
                        ((c6) this.f3825g).k().f3767g.c("Failed to get user properties; remote exception", this.f3821b, e);
                        ((c6) this.f3825g).p().O((za) this.f3824f, bundle);
                        return;
                    }
                } catch (Throwable th) {
                    ((c6) this.f3825g).p().O((za) this.f3824f, bundle);
                    throw th;
                }
        }
    }

    public n5(c6 c6Var, String str, String str2, boolean z5, e7 e7Var, za zaVar) {
        this.f3820a = 1;
        this.f3825g = c6Var;
        this.f3821b = str;
        this.f3822c = str2;
        this.f3823d = z5;
        this.e = e7Var;
        this.f3824f = zaVar;
    }
}
