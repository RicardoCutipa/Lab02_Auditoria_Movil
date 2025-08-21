package o;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.Constants$CounterNames;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.NetworkRequestMetric;
import com.google.firebase.perf.v1.c;
import com.google.firebase.perf.v1.g;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import o.ur;
/* loaded from: classes2.dex */
public class b98 implements ur.b {
    public static final oh r = oh.e();
    public static final b98 s = new b98();
    public final Map a;
    public rj2 d;
    public FirebasePerformance e;
    public lk2 f;
    public b76 g;
    public gn2 h;
    public Context j;
    public h11 k;
    public wb6 l;
    public ur m;
    public c.b n;

    /* renamed from: o  reason: collision with root package name */
    public String f532o;
    public String p;
    public final ConcurrentLinkedQueue b = new ConcurrentLinkedQueue();
    public final AtomicBoolean c = new AtomicBoolean(false);
    public boolean q = false;
    public ExecutorService i = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public b98() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.a = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static b98 k() {
        return s;
    }

    public static String l(com.google.firebase.perf.v1.f fVar) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(fVar.t()), Integer.valueOf(fVar.q()), Integer.valueOf(fVar.p()));
    }

    public static String m(NetworkRequestMetric networkRequestMetric) {
        long j;
        String str;
        if (networkRequestMetric.P()) {
            j = networkRequestMetric.G();
        } else {
            j = 0;
        }
        if (networkRequestMetric.L()) {
            str = String.valueOf(networkRequestMetric.A());
        } else {
            str = "UNKNOWN";
        }
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %sms)", networkRequestMetric.I(), str, new DecimalFormat("#.####").format(j / 1000.0d));
    }

    public static String n(com.google.firebase.perf.v1.i iVar) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %sms)", iVar.E(), new DecimalFormat("#.####").format(iVar.B() / 1000.0d));
    }

    public static String o(ao5 ao5Var) {
        if (ao5Var.e()) {
            return n(ao5Var.f());
        }
        if (ao5Var.b()) {
            return m(ao5Var.c());
        }
        if (ao5Var.a()) {
            return l(ao5Var.g());
        }
        return "log";
    }

    public static String p(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (str == null) {
                return "";
            }
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public void A(final com.google.firebase.perf.v1.f fVar, final ApplicationProcessState applicationProcessState) {
        this.i.execute(new Runnable() { // from class: o.w88
            @Override // java.lang.Runnable
            public final void run() {
                b98.this.y(fVar, applicationProcessState);
            }
        });
    }

    public void B(final NetworkRequestMetric networkRequestMetric, final ApplicationProcessState applicationProcessState) {
        this.i.execute(new Runnable() { // from class: o.y88
            @Override // java.lang.Runnable
            public final void run() {
                b98.this.x(networkRequestMetric, applicationProcessState);
            }
        });
    }

    public void C(final com.google.firebase.perf.v1.i iVar, final ApplicationProcessState applicationProcessState) {
        this.i.execute(new Runnable() { // from class: o.x88
            @Override // java.lang.Runnable
            public final void run() {
                b98.this.w(iVar, applicationProcessState);
            }
        });
    }

    public final com.google.firebase.perf.v1.g D(g.b bVar, ApplicationProcessState applicationProcessState) {
        G();
        c.b l = this.n.l(applicationProcessState);
        if (bVar.e() || bVar.b()) {
            l = ((c.b) l.mo46clone()).i(j());
        }
        return (com.google.firebase.perf.v1.g) bVar.h(l).build();
    }

    public final void E() {
        Context j = this.d.j();
        this.j = j;
        this.f532o = j.getPackageName();
        this.k = h11.g();
        this.l = new wb6(this.j, new ub6(100L, 1L, TimeUnit.MINUTES), 500L);
        this.m = ur.b();
        this.h = new gn2(this.g, this.k.a());
        h();
    }

    public final void F(g.b bVar, ApplicationProcessState applicationProcessState) {
        if (!u()) {
            if (s(bVar)) {
                r.b("Transport is not initialized yet, %s will be queued for to be dispatched later", o(bVar));
                this.b.add(new zn5(bVar, applicationProcessState));
                return;
            }
            return;
        }
        com.google.firebase.perf.v1.g D = D(bVar, applicationProcessState);
        if (t(D)) {
            g(D);
            SessionManager.getInstance().updatePerfSessionIfExpired();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G() {
        /*
            r6 = this;
            r0 = 0
            r1 = 1
            o.h11 r2 = r6.k
            boolean r2 = r2.K()
            if (r2 == 0) goto L72
            com.google.firebase.perf.v1.c$b r2 = r6.n
            boolean r2 = r2.h()
            if (r2 == 0) goto L17
            boolean r2 = r6.q
            if (r2 != 0) goto L17
            return
        L17:
            o.lk2 r2 = r6.f     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            com.google.android.gms.tasks.Task r2 = r2.getId()     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            r4 = 60000(0xea60, double:2.9644E-319)
            java.lang.Object r2 = com.google.android.gms.tasks.Tasks.await(r2, r4, r3)     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.util.concurrent.TimeoutException -> L29 java.lang.InterruptedException -> L2b java.util.concurrent.ExecutionException -> L2d
            goto L5f
        L29:
            r2 = move-exception
            goto L2f
        L2b:
            r2 = move-exception
            goto L3f
        L2d:
            r2 = move-exception
            goto L4f
        L2f:
            o.oh r3 = o.b98.r
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = "Task to retrieve Installation Id is timed out: %s"
            r3.d(r0, r1)
            goto L5e
        L3f:
            o.oh r3 = o.b98.r
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = "Task to retrieve Installation Id is interrupted: %s"
            r3.d(r0, r1)
            goto L5e
        L4f:
            o.oh r3 = o.b98.r
            java.lang.String r2 = r2.getMessage()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r0] = r2
            java.lang.String r0 = "Unable to retrieve Installation Id: %s"
            r3.d(r0, r1)
        L5e:
            r2 = 0
        L5f:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L6b
            com.google.firebase.perf.v1.c$b r0 = r6.n
            r0.k(r2)
            goto L72
        L6b:
            o.oh r0 = o.b98.r
            java.lang.String r1 = "Firebase Installation Id is empty, contact Firebase Support for debugging."
            r0.j(r1)
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.b98.G():void");
    }

    public final void H() {
        if (this.e == null && u()) {
            this.e = FirebasePerformance.c();
        }
    }

    public final void g(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e()) {
            r.g("Logging %s. In a minute, visit the Firebase console to view your data: %s", o(gVar), i(gVar.f()));
        } else {
            r.g("Logging %s", o(gVar));
        }
        this.h.b(gVar);
    }

    public final void h() {
        this.m.k(new WeakReference(s));
        c.b u = com.google.firebase.perf.v1.c.u();
        this.n = u;
        u.m(this.d.m().c()).j(com.google.firebase.perf.v1.a.n().h(this.f532o).i(vd0.b).j(p(this.j)));
        this.c.set(true);
        while (!this.b.isEmpty()) {
            final zn5 zn5Var = (zn5) this.b.poll();
            if (zn5Var != null) {
                this.i.execute(new Runnable() { // from class: o.a98
                    @Override // java.lang.Runnable
                    public final void run() {
                        b98.this.v(zn5Var);
                    }
                });
            }
        }
    }

    public final String i(com.google.firebase.perf.v1.i iVar) {
        String E = iVar.E();
        if (E.startsWith("_st_")) {
            return w21.c(this.p, this.f532o, E);
        }
        return w21.a(this.p, this.f532o, E);
    }

    public final Map j() {
        H();
        FirebasePerformance firebasePerformance = this.e;
        if (firebasePerformance != null) {
            return firebasePerformance.b();
        }
        return Collections.emptyMap();
    }

    @Override // o.ur.b
    public void onUpdateAppState(ApplicationProcessState applicationProcessState) {
        boolean z;
        if (applicationProcessState == ApplicationProcessState.FOREGROUND) {
            z = true;
        } else {
            z = false;
        }
        this.q = z;
        if (u()) {
            this.i.execute(new Runnable() { // from class: o.v88
                @Override // java.lang.Runnable
                public final void run() {
                    b98.this.z();
                }
            });
        }
    }

    public final void q(com.google.firebase.perf.v1.g gVar) {
        if (gVar.e()) {
            this.m.d(Constants$CounterNames.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (gVar.b()) {
            this.m.d(Constants$CounterNames.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    public void r(rj2 rj2Var, lk2 lk2Var, b76 b76Var) {
        this.d = rj2Var;
        this.p = rj2Var.m().e();
        this.f = lk2Var;
        this.g = b76Var;
        this.i.execute(new Runnable() { // from class: o.z88
            @Override // java.lang.Runnable
            public final void run() {
                b98.this.E();
            }
        });
    }

    public final boolean s(ao5 ao5Var) {
        Integer num = (Integer) this.a.get("KEY_AVAILABLE_TRACES_FOR_CACHING");
        int intValue = num.intValue();
        Integer num2 = (Integer) this.a.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING");
        int intValue2 = num2.intValue();
        Integer num3 = (Integer) this.a.get("KEY_AVAILABLE_GAUGES_FOR_CACHING");
        int intValue3 = num3.intValue();
        if (ao5Var.e() && intValue > 0) {
            this.a.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(intValue - 1));
            return true;
        } else if (ao5Var.b() && intValue2 > 0) {
            this.a.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(intValue2 - 1));
            return true;
        } else if (ao5Var.a() && intValue3 > 0) {
            this.a.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(intValue3 - 1));
            return true;
        } else {
            r.b("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", o(ao5Var), num, num2, num3);
            return false;
        }
    }

    public final boolean t(com.google.firebase.perf.v1.g gVar) {
        if (!this.k.K()) {
            r.g("Performance collection is not enabled, dropping %s", o(gVar));
            return false;
        } else if (!gVar.l().q()) {
            r.k("App Instance ID is null or empty, dropping %s", o(gVar));
            return false;
        } else if (!bo5.b(gVar, this.j)) {
            r.k("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", o(gVar));
            return false;
        } else if (!this.l.h(gVar)) {
            q(gVar);
            r.g("Event dropped due to device sampling - %s", o(gVar));
            return false;
        } else if (!this.l.g(gVar)) {
            return true;
        } else {
            q(gVar);
            r.g("Rate limited (per device) - %s", o(gVar));
            return false;
        }
    }

    public boolean u() {
        return this.c.get();
    }

    public final /* synthetic */ void v(zn5 zn5Var) {
        F(zn5Var.a, zn5Var.b);
    }

    public final /* synthetic */ void w(com.google.firebase.perf.v1.i iVar, ApplicationProcessState applicationProcessState) {
        F(com.google.firebase.perf.v1.g.n().k(iVar), applicationProcessState);
    }

    public final /* synthetic */ void x(NetworkRequestMetric networkRequestMetric, ApplicationProcessState applicationProcessState) {
        F(com.google.firebase.perf.v1.g.n().j(networkRequestMetric), applicationProcessState);
    }

    public final /* synthetic */ void y(com.google.firebase.perf.v1.f fVar, ApplicationProcessState applicationProcessState) {
        F(com.google.firebase.perf.v1.g.n().i(fVar), applicationProcessState);
    }

    public final /* synthetic */ void z() {
        this.l.a(this.q);
    }
}
