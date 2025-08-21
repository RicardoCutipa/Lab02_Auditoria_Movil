package o;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import o.cu7;
/* loaded from: classes2.dex */
public class ze8 {
    public final Context a;
    public final pz b;
    public final n52 c;
    public final o59 d;
    public final Executor e;
    public final cu7 f;
    public final xt0 g;
    public final xt0 h;
    public final ft0 i;

    public ze8(Context context, pz pzVar, n52 n52Var, o59 o59Var, Executor executor, cu7 cu7Var, xt0 xt0Var, xt0 xt0Var2, ft0 ft0Var) {
        this.a = context;
        this.b = pzVar;
        this.c = n52Var;
        this.d = o59Var;
        this.e = executor;
        this.f = cu7Var;
        this.g = xt0Var;
        this.h = xt0Var2;
        this.i = ft0Var;
    }

    public x42 j(o88 o88Var) {
        cu7 cu7Var = this.f;
        final ft0 ft0Var = this.i;
        Objects.requireNonNull(ft0Var);
        return o88Var.b(x42.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new e32(k32.b("proto"), ((ht0) cu7Var.a(new cu7.a() { // from class: o.pe8
            @Override // o.cu7.a
            public final Object execute() {
                return ft0.this.c();
            }
        })).f())).d());
    }

    public boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ Boolean l(p88 p88Var) {
        return Boolean.valueOf(this.c.v0(p88Var));
    }

    public final /* synthetic */ Iterable m(p88 p88Var) {
        return this.c.u0(p88Var);
    }

    public final /* synthetic */ Object n(Iterable iterable, p88 p88Var, long j) {
        this.c.R(iterable);
        this.c.V(p88Var, this.g.a() + j);
        return null;
    }

    public final /* synthetic */ Object o(Iterable iterable) {
        this.c.E(iterable);
        return null;
    }

    public final /* synthetic */ Object p() {
        this.i.b();
        return null;
    }

    public final /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.i.d(((Integer) entry.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    public final /* synthetic */ Object r(p88 p88Var, long j) {
        this.c.V(p88Var, this.g.a() + j);
        return null;
    }

    public final /* synthetic */ Object s(p88 p88Var, int i) {
        this.d.b(p88Var, i + 1);
        return null;
    }

    public final /* synthetic */ void t(final p88 p88Var, final int i, Runnable runnable) {
        try {
            try {
                cu7 cu7Var = this.f;
                final n52 n52Var = this.c;
                Objects.requireNonNull(n52Var);
                cu7Var.a(new cu7.a() { // from class: o.qe8
                    @Override // o.cu7.a
                    public final Object execute() {
                        return Integer.valueOf(n52.this.C());
                    }
                });
                if (!k()) {
                    this.f.a(new cu7.a() { // from class: o.re8
                        @Override // o.cu7.a
                        public final Object execute() {
                            Object s;
                            s = ze8.this.s(p88Var, i);
                            return s;
                        }
                    });
                } else {
                    u(p88Var, i);
                }
            } catch (SynchronizationException unused) {
                this.d.b(p88Var, i + 1);
            }
            runnable.run();
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    public BackendResponse u(final p88 p88Var, int i) {
        BackendResponse a;
        o88 a2 = this.b.a(p88Var.b());
        long j = 0;
        BackendResponse e = BackendResponse.e(0L);
        while (true) {
            final long j2 = j;
            while (((Boolean) this.f.a(new cu7.a() { // from class: o.se8
                @Override // o.cu7.a
                public final Object execute() {
                    Boolean l;
                    l = ze8.this.l(p88Var);
                    return l;
                }
            })).booleanValue()) {
                final Iterable<qo5> iterable = (Iterable) this.f.a(new cu7.a() { // from class: o.te8
                    @Override // o.cu7.a
                    public final Object execute() {
                        Iterable m;
                        m = ze8.this.m(p88Var);
                        return m;
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return e;
                }
                if (a2 == null) {
                    pb4.b("Uploader", "Unknown backend for %s, deleting event batch for it...", p88Var);
                    a = BackendResponse.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (qo5 qo5Var : iterable) {
                        arrayList.add(qo5Var.b());
                    }
                    if (p88Var.e()) {
                        arrayList.add(j(a2));
                    }
                    a = a2.a(qz.a().b(arrayList).c(p88Var.c()).a());
                }
                e = a;
                if (e.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                    this.f.a(new cu7.a() { // from class: o.ue8
                        @Override // o.cu7.a
                        public final Object execute() {
                            Object n;
                            n = ze8.this.n(iterable, p88Var, j2);
                            return n;
                        }
                    });
                    this.d.a(p88Var, i + 1, true);
                    return e;
                }
                this.f.a(new cu7.a() { // from class: o.ve8
                    @Override // o.cu7.a
                    public final Object execute() {
                        Object o2;
                        o2 = ze8.this.o(iterable);
                        return o2;
                    }
                });
                if (e.c() == BackendResponse.Status.OK) {
                    j = Math.max(j2, e.b());
                    if (p88Var.e()) {
                        this.f.a(new cu7.a() { // from class: o.we8
                            @Override // o.cu7.a
                            public final Object execute() {
                                Object p;
                                p = ze8.this.p();
                                return p;
                            }
                        });
                    }
                } else if (e.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                    final HashMap hashMap = new HashMap();
                    for (qo5 qo5Var2 : iterable) {
                        String j3 = qo5Var2.b().j();
                        if (!hashMap.containsKey(j3)) {
                            hashMap.put(j3, 1);
                        } else {
                            hashMap.put(j3, Integer.valueOf(((Integer) hashMap.get(j3)).intValue() + 1));
                        }
                    }
                    this.f.a(new cu7.a() { // from class: o.xe8
                        @Override // o.cu7.a
                        public final Object execute() {
                            Object q;
                            q = ze8.this.q(hashMap);
                            return q;
                        }
                    });
                }
            }
            this.f.a(new cu7.a() { // from class: o.ye8
                @Override // o.cu7.a
                public final Object execute() {
                    Object r;
                    r = ze8.this.r(p88Var, j2);
                    return r;
                }
            });
            return e;
        }
    }

    public void v(final p88 p88Var, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: o.oe8
            @Override // java.lang.Runnable
            public final void run() {
                ze8.this.t(p88Var, i, runnable);
            }
        });
    }
}
