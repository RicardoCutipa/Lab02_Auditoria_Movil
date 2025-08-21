package r0;

import android.app.job.JobParameters;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.util.ArrayList;
import p1.c6;
import p1.e3;
import p1.e5;
import p1.e7;
import p1.f7;
import p1.l6;
import p1.m4;
import p1.n7;
import p1.q4;
import p1.s6;
import p1.u3;
import p1.v6;
import p1.x5;
import p1.y6;
import p1.z3;
import p1.z4;
import s1.p;
/* compiled from: JobInfoSchedulerService.java */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4219a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f4220b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f4221c;

    public /* synthetic */ e(int i6, Object obj, Object obj2) {
        this.f4219a = i6;
        this.f4220b = obj;
        this.f4221c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z4 z4Var;
        boolean z5 = false;
        switch (this.f4219a) {
            case 0:
                int i6 = JobInfoSchedulerService.f406a;
                ((JobInfoSchedulerService) this.f4220b).jobFinished((JobParameters) this.f4221c, false);
                return;
            case 1:
                ((q4) this.f4221c).f3883a.I();
                if (((n7) this.f4220b).f3831c.h() == null) {
                    v6 v6Var = ((q4) this.f4221c).f3883a;
                    n7 n7Var = (n7) this.f4220b;
                    v6Var.getClass();
                    e7 b6 = v6Var.b(n7Var.f3829a);
                    if (b6 != null) {
                        v6Var.z(n7Var, b6);
                        return;
                    }
                    return;
                }
                v6 v6Var2 = ((q4) this.f4221c).f3883a;
                n7 n7Var2 = (n7) this.f4220b;
                v6Var2.getClass();
                e7 b7 = v6Var2.b(n7Var2.f3829a);
                if (b7 != null) {
                    v6Var2.p(n7Var2, b7);
                    return;
                }
                return;
            case 2:
                e5 e5Var = (e5) this.f4221c;
                z4 z4Var2 = (z4) this.f4220b;
                e5Var.n();
                e5Var.d();
                e5Var.y();
                if (z4Var2 != null && z4Var2 != (z4Var = e5Var.e)) {
                    if (z4Var == null) {
                        z5 = true;
                    }
                    a1.n.i("EventInterceptor already set.", z5);
                }
                e5Var.e = z4Var2;
                return;
            case 3:
                e5 e5Var2 = (e5) this.f4221c;
                Bundle bundle = (Bundle) this.f4220b;
                e5Var2.n();
                e5Var2.y();
                a1.n.g(bundle);
                a1.n.d(bundle.getString("name"));
                if (!((m4) e5Var2.f98b).b()) {
                    e5Var2.k().f3775o.b("Conditional property not cleared since app measurement is disabled");
                    return;
                }
                try {
                    e5Var2.u().D(new n7(bundle.getString("app_id"), bundle.getString("origin"), new y6(bundle.getString("name"), null, 0L, null), bundle.getLong("creation_timestamp"), bundle.getBoolean("active"), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), e5Var2.p().F(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), bundle.getString("origin"), bundle.getLong("creation_timestamp"))));
                    return;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            case 4:
                synchronized (((l6) this.f4221c)) {
                    ((l6) this.f4221c).f3706a = false;
                    if (!((l6) this.f4221c).f3708c.E()) {
                        ((l6) this.f4221c).f3708c.k().f3774n.b("Connected to remote service");
                        c6 c6Var = ((l6) this.f4221c).f3708c;
                        e3 e3Var = (e3) this.f4220b;
                        c6Var.n();
                        a1.n.g(e3Var);
                        c6Var.e = e3Var;
                        c6Var.H();
                        c6Var.J();
                    }
                }
                return;
            case 5:
                ((v6) this.f4220b).I();
                v6 v6Var3 = (v6) this.f4220b;
                Runnable runnable = (Runnable) this.f4221c;
                v6Var3.K();
                if (v6Var3.f3998m == null) {
                    v6Var3.f3998m = new ArrayList();
                }
                v6Var3.f3998m.add(runnable);
                ((v6) this.f4220b).H();
                return;
            case 6:
                v6 v6Var4 = (v6) this.f4221c;
                v6Var4.f3994i.i().n();
                p1.d dVar = new p1.d(v6Var4);
                dVar.t();
                v6Var4.f3989c = dVar;
                v6Var4.f3994i.f3781g.f3856d = v6Var4.f3987a;
                f7 f7Var = new f7(v6Var4);
                f7Var.t();
                v6Var4.f3991f = f7Var;
                x5 x5Var = new x5(v6Var4);
                x5Var.t();
                v6Var4.f3993h = x5Var;
                s6 s6Var = new s6(v6Var4);
                s6Var.t();
                v6Var4.e = s6Var;
                v6Var4.f3990d = new u3(v6Var4);
                if (v6Var4.f3999n != v6Var4.f4000o) {
                    v6Var4.f3994i.k().f3767g.c("Not all upload components initialized", Integer.valueOf(v6Var4.f3999n), Integer.valueOf(v6Var4.f4000o));
                }
                v6Var4.f3995j = true;
                v6 v6Var5 = (v6) this.f4221c;
                v6Var5.f3994i.i().n();
                v6Var5.D().m0();
                if (v6Var5.f3994i.m().f4018f.a() == 0) {
                    z3 z3Var = v6Var5.f3994i.m().f4018f;
                    v6Var5.f3994i.f3788n.getClass();
                    z3Var.b(System.currentTimeMillis());
                }
                v6Var5.N();
                return;
            case 7:
                if (((s1.h) this.f4220b).l()) {
                    ((s1.l) this.f4221c).f4374c.q();
                    return;
                }
                try {
                    ((s1.l) this.f4221c).f4374c.s(((s1.a) ((s1.l) this.f4221c).f4375d).then((s1.h) this.f4220b));
                    return;
                } catch (s1.f e) {
                    if (e.getCause() instanceof Exception) {
                        ((s1.l) this.f4221c).f4374c.r((Exception) e.getCause());
                        return;
                    } else {
                        ((s1.l) this.f4221c).f4374c.r(e);
                        return;
                    }
                } catch (Exception e6) {
                    ((s1.l) this.f4221c).f4374c.r(e6);
                    return;
                }
            case 8:
                synchronized (((p) this.f4221c).f4386b) {
                    Object obj = this.f4221c;
                    if (((p) obj).f4387c != null) {
                        ((p) obj).f4387c.c(((s1.h) this.f4220b).i());
                    }
                }
                return;
            default:
                j2.e eVar = (j2.e) this.f4220b;
                IBinder iBinder = (IBinder) this.f4221c;
                synchronized (eVar) {
                    try {
                        if (iBinder == null) {
                            eVar.a(0, "Null service connection");
                            return;
                        }
                        try {
                            eVar.f2008c = new p.f(iBinder);
                            eVar.f2006a = 2;
                            eVar.f2010f.f2002b.execute(new j2.f(eVar, 1));
                            return;
                        } catch (RemoteException e7) {
                            eVar.a(0, e7.getMessage());
                            return;
                        }
                    } finally {
                    }
                }
        }
    }

    public /* synthetic */ e(Object obj, Object obj2, int i6) {
        this.f4219a = i6;
        this.f4221c = obj;
        this.f4220b = obj2;
    }

    public e(v6 v6Var, Runnable runnable) {
        this.f4219a = 5;
        this.f4220b = v6Var;
        this.f4221c = runnable;
    }
}
