package p1;

import android.os.RemoteException;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import n1.za;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class g6 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3577a = 2;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ za f3578b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f3579c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f3580d;
    public final /* synthetic */ Object e;

    public g6(AppMeasurementDynamiteService appMeasurementDynamiteService, za zaVar, String str, String str2) {
        this.e = appMeasurementDynamiteService;
        this.f3578b = zaVar;
        this.f3580d = str;
        this.f3579c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3577a) {
            case 0:
                byte[] bArr = null;
                try {
                    try {
                        Object obj = this.e;
                        e3 e3Var = ((c6) obj).e;
                        if (e3Var == null) {
                            ((c6) obj).k().f3767g.b("Discarding data. Failed to send event to service to bundle");
                            ((c6) this.e).p().R(this.f3578b, null);
                        } else {
                            bArr = e3Var.z((k) this.f3579c, this.f3580d);
                            ((c6) this.e).H();
                            ((c6) this.e).p().R(this.f3578b, bArr);
                        }
                        return;
                    } catch (RemoteException e) {
                        ((c6) this.e).k().f3767g.a(e, "Failed to send event to the service to bundle");
                        ((c6) this.e).p().R(this.f3578b, bArr);
                        return;
                    }
                } catch (Throwable th) {
                    ((c6) this.e).p().R(this.f3578b, bArr);
                    throw th;
                }
            case 1:
                c6 r6 = ((AppMeasurementDynamiteService) this.e).f452a.r();
                za zaVar = this.f3578b;
                k kVar = (k) this.f3579c;
                String str = this.f3580d;
                r6.n();
                r6.y();
                c7 p2 = r6.p();
                p2.getClass();
                if (x0.f.f4649b.b(p2.l(), 12451000) != 0) {
                    r6.k().f3770j.b("Not bundling data. Service unavailable or out of date");
                    r6.p().R(zaVar, new byte[0]);
                    return;
                }
                r6.a(new g6(r6, kVar, str, zaVar));
                return;
            default:
                c6 r7 = ((AppMeasurementDynamiteService) this.e).f452a.r();
                za zaVar2 = this.f3578b;
                r7.n();
                r7.y();
                r7.a(new o5(r7, this.f3580d, (String) this.f3579c, r7.B(false), zaVar2));
                return;
        }
    }

    public g6(AppMeasurementDynamiteService appMeasurementDynamiteService, za zaVar, k kVar, String str) {
        this.e = appMeasurementDynamiteService;
        this.f3578b = zaVar;
        this.f3579c = kVar;
        this.f3580d = str;
    }

    public g6(c6 c6Var, k kVar, String str, za zaVar) {
        this.e = c6Var;
        this.f3579c = kVar;
        this.f3580d = str;
        this.f3578b = zaVar;
    }
}
