package o;

import com.google.firebase.perf.metrics.Counter;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.v1.i;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes2.dex */
public class l68 {
    public final Trace a;

    public l68(Trace trace) {
        this.a = trace;
    }

    public com.google.firebase.perf.v1.i a() {
        i.b p = com.google.firebase.perf.v1.i.M().q(this.a.e()).o(this.a.h().f()).p(this.a.h().d(this.a.d()));
        for (Counter counter : this.a.c().values()) {
            p.n(counter.b(), counter.a());
        }
        List<Trace> i = this.a.i();
        if (!i.isEmpty()) {
            for (Trace trace : i) {
                p.k(new l68(trace).a());
            }
        }
        p.m(this.a.getAttributes());
        com.google.firebase.perf.v1.h[] b = PerfSession.b(this.a.f());
        if (b != null) {
            p.h(Arrays.asList(b));
        }
        return (com.google.firebase.perf.v1.i) p.build();
    }
}
