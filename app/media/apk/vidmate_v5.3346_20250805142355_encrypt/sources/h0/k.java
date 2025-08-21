package h0;

import androidx.work.impl.WorkDatabase;
/* compiled from: StopWorkRunnable.java */
/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final y.j f1796a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1797b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1798c;

    static {
        x.h.b("StopWorkRunnable");
    }

    public k(y.j jVar, String str, boolean z5) {
        this.f1796a = jVar;
        this.f1797b = str;
        this.f1798c = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean containsKey;
        boolean i6;
        y.j jVar = this.f1796a;
        WorkDatabase workDatabase = jVar.f4716c;
        y.c cVar = jVar.f4718f;
        g0.p n6 = workDatabase.n();
        workDatabase.c();
        try {
            String str = this.f1797b;
            synchronized (cVar.f4694k) {
                containsKey = cVar.f4689f.containsKey(str);
            }
            if (this.f1798c) {
                i6 = this.f1796a.f4718f.h(this.f1797b);
            } else {
                if (!containsKey) {
                    g0.q qVar = (g0.q) n6;
                    if (qVar.f(this.f1797b) == x.m.RUNNING) {
                        qVar.o(x.m.ENQUEUED, this.f1797b);
                    }
                }
                i6 = this.f1796a.f4718f.i(this.f1797b);
            }
            x.h a6 = x.h.a();
            String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f1797b, Boolean.valueOf(i6));
            a6.getClass();
            workDatabase.h();
        } finally {
            workDatabase.f();
        }
    }
}
