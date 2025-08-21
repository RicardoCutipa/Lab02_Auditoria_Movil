package com.google.android.gms.measurement.internal;

import a1.n;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.util.DynamiteApi;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import n1.ab;
import n1.fb;
import n1.hb;
import n1.sa;
import n1.za;
import p1.b5;
import p1.c5;
import p1.c7;
import p1.d5;
import p1.e5;
import p1.f5;
import p1.g6;
import p1.i5;
import p1.j;
import p1.k;
import p1.l5;
import p1.m4;
import p1.m5;
import p1.p5;
import p1.q5;
import p1.t5;
import p1.x3;
import p1.y5;
import p1.z4;
import p1.z5;
import r0.e;
/* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.4.0 */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends sa {

    /* renamed from: a  reason: collision with root package name */
    public m4 f452a = null;

    /* renamed from: b  reason: collision with root package name */
    public d.b f453b = new d.b();

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.4.0 */
    /* loaded from: classes.dex */
    public class a implements b5 {

        /* renamed from: a  reason: collision with root package name */
        public ab f454a;

        public a(ab abVar) {
            this.f454a = abVar;
        }

        @Override // p1.b5
        public final void a(long j6, Bundle bundle, String str, String str2) {
            try {
                this.f454a.s(j6, bundle, str, str2);
            } catch (RemoteException e) {
                AppMeasurementDynamiteService.this.f452a.k().f3770j.a(e, "Event listener threw exception");
            }
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-sdk@@17.4.0 */
    /* loaded from: classes.dex */
    public class b implements z4 {

        /* renamed from: a  reason: collision with root package name */
        public ab f456a;

        public b(ab abVar) {
            this.f456a = abVar;
        }
    }

    public final void F() {
        if (this.f452a != null) {
            return;
        }
        throw new IllegalStateException("Attempting to perform action before initialize.");
    }

    @Override // n1.p7
    public void beginAdUnitExposure(String str, long j6) {
        F();
        this.f452a.u().z(j6, str);
    }

    @Override // n1.p7
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        F();
        e5 n6 = this.f452a.n();
        n6.d();
        ((u1.a) n6.j()).getClass();
        long currentTimeMillis = System.currentTimeMillis();
        n.d(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", currentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        n6.i().a(new e(n6, bundle2, 3));
    }

    @Override // n1.p7
    public void endAdUnitExposure(String str, long j6) {
        F();
        this.f452a.u().D(j6, str);
    }

    @Override // n1.p7
    public void generateEventId(za zaVar) {
        F();
        this.f452a.o().N(zaVar, this.f452a.o().t0());
    }

    @Override // n1.p7
    public void getAppInstanceId(za zaVar) {
        F();
        this.f452a.i().a(new c5(this, zaVar, 0));
    }

    @Override // n1.p7
    public void getCachedAppInstanceId(za zaVar) {
        F();
        e5 n6 = this.f452a.n();
        n6.d();
        this.f452a.o().L(n6.f3511h.get(), zaVar);
    }

    @Override // n1.p7
    public void getConditionalUserProperties(String str, String str2, za zaVar) {
        F();
        this.f452a.i().a(new g6(this, zaVar, str, str2));
    }

    @Override // n1.p7
    public void getCurrentScreenClass(za zaVar) {
        String str;
        F();
        y5 q6 = ((m4) this.f452a.n().f98b).q();
        q6.d();
        z5 z5Var = q6.e;
        if (z5Var != null) {
            str = z5Var.f4085b;
        } else {
            str = null;
        }
        this.f452a.o().L(str, zaVar);
    }

    @Override // n1.p7
    public void getCurrentScreenName(za zaVar) {
        String str;
        F();
        y5 q6 = ((m4) this.f452a.n().f98b).q();
        q6.d();
        z5 z5Var = q6.e;
        if (z5Var != null) {
            str = z5Var.f4084a;
        } else {
            str = null;
        }
        this.f452a.o().L(str, zaVar);
    }

    @Override // n1.p7
    public void getGmpAppId(za zaVar) {
        F();
        this.f452a.o().L(this.f452a.n().M(), zaVar);
    }

    @Override // n1.p7
    public void getMaxUserProperties(String str, za zaVar) {
        F();
        this.f452a.n();
        n.d(str);
        this.f452a.o().M(zaVar, 25);
    }

    @Override // n1.p7
    public void getTestFlag(za zaVar, int i6) {
        F();
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 == 4) {
                            c7 o6 = this.f452a.o();
                            e5 n6 = this.f452a.n();
                            n6.getClass();
                            AtomicReference atomicReference = new AtomicReference();
                            o6.Q(zaVar, ((Boolean) n6.i().v(atomicReference, 15000L, "boolean test flag value", new f5(n6, atomicReference, 0))).booleanValue());
                            return;
                        }
                        return;
                    }
                    c7 o7 = this.f452a.o();
                    e5 n7 = this.f452a.n();
                    n7.getClass();
                    AtomicReference atomicReference2 = new AtomicReference();
                    o7.M(zaVar, ((Integer) n7.i().v(atomicReference2, 15000L, "int test flag value", new m5(n7, atomicReference2, 1))).intValue());
                    return;
                }
                c7 o8 = this.f452a.o();
                e5 n8 = this.f452a.n();
                n8.getClass();
                AtomicReference atomicReference3 = new AtomicReference();
                double doubleValue = ((Double) n8.i().v(atomicReference3, 15000L, "double test flag value", new f5(n8, atomicReference3, 2))).doubleValue();
                Bundle bundle = new Bundle();
                bundle.putDouble("r", doubleValue);
                try {
                    zaVar.f(bundle);
                    return;
                } catch (RemoteException e) {
                    ((m4) o8.f98b).k().f3770j.a(e, "Error returning double value to wrapper");
                    return;
                }
            }
            c7 o9 = this.f452a.o();
            e5 n9 = this.f452a.n();
            n9.getClass();
            AtomicReference atomicReference4 = new AtomicReference();
            o9.N(zaVar, ((Long) n9.i().v(atomicReference4, 15000L, "long test flag value", new f5(n9, atomicReference4, 1))).longValue());
            return;
        }
        c7 o10 = this.f452a.o();
        e5 n10 = this.f452a.n();
        n10.getClass();
        AtomicReference atomicReference5 = new AtomicReference();
        o10.L((String) n10.i().v(atomicReference5, 15000L, "String test flag value", new m5(n10, atomicReference5, 0)), zaVar);
    }

    @Override // n1.p7
    public void getUserProperties(String str, String str2, boolean z5, za zaVar) {
        F();
        this.f452a.i().a(new t5(this, zaVar, str, str2, z5));
    }

    @Override // n1.p7
    public void initForTests(Map map) {
        F();
    }

    @Override // n1.p7
    public void initialize(h1.a aVar, hb hbVar, long j6) {
        Context context = (Context) h1.b.G(aVar);
        m4 m4Var = this.f452a;
        if (m4Var == null) {
            this.f452a = m4.a(context, hbVar, Long.valueOf(j6));
        } else {
            m4Var.k().f3770j.b("Attempting to initialize multiple times");
        }
    }

    @Override // n1.p7
    public void isDataCollectionEnabled(za zaVar) {
        F();
        this.f452a.i().a(new c5(this, zaVar, 1));
    }

    @Override // n1.p7
    public void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j6) {
        F();
        this.f452a.n().E(str, str2, bundle, z5, z6, j6);
    }

    @Override // n1.p7
    public void logEventAndBundle(String str, String str2, Bundle bundle, za zaVar, long j6) {
        Bundle bundle2;
        F();
        n.d(str2);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putString("_o", "app");
        this.f452a.i().a(new g6(this, zaVar, new k(str2, new j(bundle), "app", j6), str));
    }

    @Override // n1.p7
    public void logHealthData(int i6, String str, h1.a aVar, h1.a aVar2, h1.a aVar3) {
        Object G;
        Object G2;
        F();
        Object obj = null;
        if (aVar == null) {
            G = null;
        } else {
            G = h1.b.G(aVar);
        }
        if (aVar2 == null) {
            G2 = null;
        } else {
            G2 = h1.b.G(aVar2);
        }
        if (aVar3 != null) {
            obj = h1.b.G(aVar3);
        }
        this.f452a.k().y(i6, true, false, str, G, G2, obj);
    }

    @Override // n1.p7
    public void onActivityCreated(h1.a aVar, Bundle bundle, long j6) {
        F();
        q5 q5Var = this.f452a.n().f3508d;
        if (q5Var != null) {
            this.f452a.n().K();
            q5Var.onActivityCreated((Activity) h1.b.G(aVar), bundle);
        }
    }

    @Override // n1.p7
    public void onActivityDestroyed(h1.a aVar, long j6) {
        F();
        q5 q5Var = this.f452a.n().f3508d;
        if (q5Var != null) {
            this.f452a.n().K();
            q5Var.onActivityDestroyed((Activity) h1.b.G(aVar));
        }
    }

    @Override // n1.p7
    public void onActivityPaused(h1.a aVar, long j6) {
        F();
        q5 q5Var = this.f452a.n().f3508d;
        if (q5Var != null) {
            this.f452a.n().K();
            q5Var.onActivityPaused((Activity) h1.b.G(aVar));
        }
    }

    @Override // n1.p7
    public void onActivityResumed(h1.a aVar, long j6) {
        F();
        q5 q5Var = this.f452a.n().f3508d;
        if (q5Var != null) {
            this.f452a.n().K();
            q5Var.onActivityResumed((Activity) h1.b.G(aVar));
        }
    }

    @Override // n1.p7
    public void onActivitySaveInstanceState(h1.a aVar, za zaVar, long j6) {
        F();
        q5 q5Var = this.f452a.n().f3508d;
        Bundle bundle = new Bundle();
        if (q5Var != null) {
            this.f452a.n().K();
            q5Var.onActivitySaveInstanceState((Activity) h1.b.G(aVar), bundle);
        }
        try {
            zaVar.f(bundle);
        } catch (RemoteException e) {
            this.f452a.k().f3770j.a(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // n1.p7
    public void onActivityStarted(h1.a aVar, long j6) {
        F();
        if (this.f452a.n().f3508d != null) {
            this.f452a.n().K();
            Activity activity = (Activity) h1.b.G(aVar);
        }
    }

    @Override // n1.p7
    public void onActivityStopped(h1.a aVar, long j6) {
        F();
        if (this.f452a.n().f3508d != null) {
            this.f452a.n().K();
            Activity activity = (Activity) h1.b.G(aVar);
        }
    }

    @Override // n1.p7
    public void performAction(Bundle bundle, za zaVar, long j6) {
        F();
        zaVar.f(null);
    }

    @Override // n1.p7
    public void registerOnMeasurementEventListener(ab abVar) {
        F();
        b5 b5Var = (b5) this.f453b.get(Integer.valueOf(abVar.a()));
        if (b5Var == null) {
            b5Var = new a(abVar);
            this.f453b.put(Integer.valueOf(abVar.a()), b5Var);
        }
        this.f452a.n().I(b5Var);
    }

    @Override // n1.p7
    public void resetAnalyticsData(long j6) {
        F();
        e5 n6 = this.f452a.n();
        n6.f3511h.set(null);
        n6.i().a(new l5(n6, j6, 0));
    }

    @Override // n1.p7
    public void setConditionalUserProperty(Bundle bundle, long j6) {
        F();
        if (bundle == null) {
            this.f452a.k().f3767g.b("Conditional user property must not be null");
        } else {
            this.f452a.n().B(bundle, j6);
        }
    }

    @Override // n1.p7
    public void setCurrentScreen(h1.a aVar, String str, String str2, long j6) {
        F();
        this.f452a.q().D((Activity) h1.b.G(aVar), str, str2);
    }

    @Override // n1.p7
    public void setDataCollectionEnabled(boolean z5) {
        F();
        e5 n6 = this.f452a.n();
        n6.y();
        n6.d();
        n6.i().a(new p5(n6, z5, 0));
    }

    @Override // n1.p7
    public void setDefaultEventParameters(Bundle bundle) {
        Bundle bundle2;
        F();
        e5 n6 = this.f452a.n();
        if (bundle == null) {
            bundle2 = null;
        } else {
            bundle2 = new Bundle(bundle);
        }
        n6.i().a(new d5(n6, bundle2, 0));
    }

    @Override // n1.p7
    public void setEventInterceptor(ab abVar) {
        F();
        e5 n6 = this.f452a.n();
        b bVar = new b(abVar);
        n6.d();
        n6.y();
        n6.i().a(new e(n6, bVar, 2));
    }

    @Override // n1.p7
    public void setInstanceIdProvider(fb fbVar) {
        F();
    }

    @Override // n1.p7
    public void setMeasurementEnabled(boolean z5, long j6) {
        F();
        e5 n6 = this.f452a.n();
        n6.y();
        n6.d();
        n6.i().a(new x3(n6, z5, 1));
    }

    @Override // n1.p7
    public void setMinimumSessionDuration(long j6) {
        F();
        e5 n6 = this.f452a.n();
        n6.d();
        n6.i().a(new i5(n6, j6, 1));
    }

    @Override // n1.p7
    public void setSessionTimeoutDuration(long j6) {
        F();
        e5 n6 = this.f452a.n();
        n6.d();
        n6.i().a(new i5(n6, j6, 0));
    }

    @Override // n1.p7
    public void setUserId(String str, long j6) {
        F();
        this.f452a.n().G(null, "_id", str, true, j6);
    }

    @Override // n1.p7
    public void setUserProperty(String str, String str2, h1.a aVar, boolean z5, long j6) {
        F();
        this.f452a.n().G(str, str2, h1.b.G(aVar), z5, j6);
    }

    @Override // n1.p7
    public void unregisterOnMeasurementEventListener(ab abVar) {
        F();
        Object obj = (b5) this.f453b.remove(Integer.valueOf(abVar.a()));
        if (obj == null) {
            obj = new a(abVar);
        }
        e5 n6 = this.f452a.n();
        n6.d();
        n6.y();
        if (!n6.f3509f.remove(obj)) {
            n6.k().f3770j.b("OnEventListener had not been registered");
        }
    }
}
