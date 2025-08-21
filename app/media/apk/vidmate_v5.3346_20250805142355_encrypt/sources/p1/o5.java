package p1;

import android.os.Bundle;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import n1.za;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class o5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3850a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f3851b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f3852c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3853d;
    public final /* synthetic */ Object e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ o4 f3854f;

    public o5(e5 e5Var, AtomicReference atomicReference, String str, String str2) {
        this.f3850a = 0;
        this.f3854f = e5Var;
        this.f3853d = atomicReference;
        this.f3851b = null;
        this.f3852c = str;
        this.e = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3850a) {
            case 0:
                c6 r6 = ((m4) ((e5) this.f3854f).f98b).r();
                r6.n();
                r6.y();
                r6.a(new j6(r6, (AtomicReference) this.f3853d, this.f3851b, this.f3852c, (String) this.e, r6.B(false)));
                return;
            default:
                ArrayList<Bundle> arrayList = new ArrayList<>();
                try {
                    o4 o4Var = this.f3854f;
                    e3 e3Var = ((c6) o4Var).e;
                    if (e3Var == null) {
                        ((c6) o4Var).k().f3767g.c("Failed to get conditional properties; not connected to service", this.f3851b, this.f3852c);
                    } else {
                        arrayList = c7.i0(e3Var.n(this.f3851b, this.f3852c, (e7) this.f3853d));
                        ((c6) this.f3854f).H();
                        ((c6) this.f3854f).p().P((za) this.e, arrayList);
                    }
                    return;
                } catch (RemoteException e) {
                    ((c6) this.f3854f).k().f3767g.d("Failed to get conditional properties; remote exception", this.f3851b, this.f3852c, e);
                    return;
                } finally {
                    ((c6) this.f3854f).p().P((za) this.e, arrayList);
                }
        }
    }

    public o5(c6 c6Var, String str, String str2, e7 e7Var, za zaVar) {
        this.f3850a = 1;
        this.f3854f = c6Var;
        this.f3851b = str;
        this.f3852c = str2;
        this.f3853d = e7Var;
        this.e = zaVar;
    }
}
