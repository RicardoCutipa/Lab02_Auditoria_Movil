package p1;

import android.content.Intent;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class t4 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3949a;

    /* renamed from: b  reason: collision with root package name */
    public final Parcelable f3950b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3951c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3952d;

    public /* synthetic */ t4(Object obj, Object obj2, e7 e7Var, int i6) {
        this.f3949a = i6;
        this.f3952d = obj;
        this.f3951c = obj2;
        this.f3950b = e7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar;
        Object obj;
        e3 e3Var;
        switch (this.f3949a) {
            case 0:
                q4 q4Var = (q4) this.f3952d;
                k kVar = (k) this.f3951c;
                e7 e7Var = (e7) this.f3950b;
                q4Var.getClass();
                boolean z5 = false;
                if ("_cmp".equals(kVar.f3670a) && (jVar = kVar.f3671b) != null && jVar.f3637a.size() != 0) {
                    String string = kVar.f3671b.f3637a.getString("_cis");
                    if (!TextUtils.isEmpty(string) && (("referrer broadcast".equals(string) || "referrer API".equals(string)) && q4Var.f3883a.f3994i.f3781g.x(e7Var.f3518a, m.S))) {
                        z5 = true;
                    }
                }
                if (z5) {
                    q4Var.f3883a.k().f3773m.a(kVar.toString(), "Event has been filtered ");
                    kVar = new k("_cmpx", kVar.f3671b, kVar.f3672c, kVar.f3673d);
                }
                ((q4) this.f3952d).f3883a.I();
                ((q4) this.f3952d).f3883a.m(kVar, (e7) this.f3950b);
                return;
            case 1:
                synchronized (((AtomicReference) this.f3951c)) {
                    try {
                        obj = this.f3952d;
                        e3Var = ((c6) obj).e;
                    } catch (RemoteException e) {
                        ((c6) this.f3952d).k().f3767g.a(e, "Failed to get app instance id");
                        ((AtomicReference) this.f3951c).notify();
                    }
                    if (e3Var == null) {
                        ((c6) obj).k().f3767g.b("Failed to get app instance id");
                        ((AtomicReference) this.f3951c).notify();
                        return;
                    }
                    ((AtomicReference) this.f3951c).set(e3Var.h((e7) this.f3950b));
                    String str = (String) ((AtomicReference) this.f3951c).get();
                    if (str != null) {
                        ((c6) this.f3952d).s().f3511h.set(str);
                        ((c6) this.f3952d).q().f4025m.b(str);
                    }
                    ((c6) this.f3952d).H();
                    ((AtomicReference) this.f3951c).notify();
                    return;
                }
            default:
                r2.h hVar = (r2.h) this.f3951c;
                Intent intent = (Intent) this.f3950b;
                s1.i iVar = (s1.i) this.f3952d;
                try {
                    hVar.c(intent);
                    return;
                } finally {
                    iVar.a(null);
                }
        }
    }

    public t4(r2.h hVar, Intent intent, s1.i iVar) {
        this.f3949a = 2;
        this.f3951c = hVar;
        this.f3950b = intent;
        this.f3952d = iVar;
    }
}
