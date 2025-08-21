package y;

import android.content.Context;
import android.database.Cursor;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import g0.n;
import g0.o;
import g0.p;
import g0.q;
import g0.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: s  reason: collision with root package name */
    public static final /* synthetic */ int f4728s = 0;

    /* renamed from: a  reason: collision with root package name */
    public Context f4729a;

    /* renamed from: b  reason: collision with root package name */
    public String f4730b;

    /* renamed from: c  reason: collision with root package name */
    public List<d> f4731c;

    /* renamed from: d  reason: collision with root package name */
    public o f4732d;
    public ListenableWorker e;

    /* renamed from: f  reason: collision with root package name */
    public j0.a f4733f;

    /* renamed from: h  reason: collision with root package name */
    public androidx.work.a f4735h;

    /* renamed from: i  reason: collision with root package name */
    public f0.a f4736i;

    /* renamed from: j  reason: collision with root package name */
    public WorkDatabase f4737j;

    /* renamed from: k  reason: collision with root package name */
    public p f4738k;

    /* renamed from: l  reason: collision with root package name */
    public g0.b f4739l;

    /* renamed from: m  reason: collision with root package name */
    public s f4740m;

    /* renamed from: n  reason: collision with root package name */
    public ArrayList f4741n;

    /* renamed from: o  reason: collision with root package name */
    public String f4742o;

    /* renamed from: r  reason: collision with root package name */
    public volatile boolean f4745r;

    /* renamed from: g  reason: collision with root package name */
    public ListenableWorker.a f4734g = new ListenableWorker.a.C0002a();

    /* renamed from: p  reason: collision with root package name */
    public i0.c<Boolean> f4743p = new i0.c<>();

    /* renamed from: q  reason: collision with root package name */
    public t1.a<ListenableWorker.a> f4744q = null;

    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public Context f4746a;

        /* renamed from: b  reason: collision with root package name */
        public f0.a f4747b;

        /* renamed from: c  reason: collision with root package name */
        public j0.a f4748c;

        /* renamed from: d  reason: collision with root package name */
        public androidx.work.a f4749d;
        public WorkDatabase e;

        /* renamed from: f  reason: collision with root package name */
        public String f4750f;

        /* renamed from: g  reason: collision with root package name */
        public List<d> f4751g;

        /* renamed from: h  reason: collision with root package name */
        public WorkerParameters.a f4752h = new WorkerParameters.a();

        public a(Context context, androidx.work.a aVar, j0.a aVar2, f0.a aVar3, WorkDatabase workDatabase, String str) {
            this.f4746a = context.getApplicationContext();
            this.f4748c = aVar2;
            this.f4747b = aVar3;
            this.f4749d = aVar;
            this.e = workDatabase;
            this.f4750f = str;
        }
    }

    static {
        x.h.b("WorkerWrapper");
    }

    public m(a aVar) {
        this.f4729a = aVar.f4746a;
        this.f4733f = aVar.f4748c;
        this.f4736i = aVar.f4747b;
        this.f4730b = aVar.f4750f;
        this.f4731c = aVar.f4751g;
        WorkerParameters.a aVar2 = aVar.f4752h;
        this.e = null;
        this.f4735h = aVar.f4749d;
        WorkDatabase workDatabase = aVar.e;
        this.f4737j = workDatabase;
        this.f4738k = workDatabase.n();
        this.f4739l = this.f4737j.i();
        this.f4740m = this.f4737j.o();
    }

    public final void a(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            x.h a6 = x.h.a();
            String.format("Worker result SUCCESS for %s", this.f4742o);
            a6.getClass();
            if (this.f4732d.c()) {
                e();
                return;
            }
            this.f4737j.c();
            try {
                ((q) this.f4738k).o(x.m.SUCCEEDED, this.f4730b);
                ((q) this.f4738k).m(this.f4730b, ((ListenableWorker.a.c) this.f4734g).f207a);
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it = ((g0.c) this.f4739l).a(this.f4730b).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (((q) this.f4738k).f(str) == x.m.BLOCKED && ((g0.c) this.f4739l).b(str)) {
                        x.h a7 = x.h.a();
                        String.format("Setting status to enqueued for %s", str);
                        a7.getClass();
                        ((q) this.f4738k).o(x.m.ENQUEUED, str);
                        ((q) this.f4738k).n(currentTimeMillis, str);
                    }
                }
                this.f4737j.h();
            } finally {
                this.f4737j.f();
                f(false);
            }
        } else if (aVar instanceof ListenableWorker.a.b) {
            x.h a8 = x.h.a();
            String.format("Worker result RETRY for %s", this.f4742o);
            a8.getClass();
            d();
        } else {
            x.h a9 = x.h.a();
            String.format("Worker result FAILURE for %s", this.f4742o);
            a9.getClass();
            if (this.f4732d.c()) {
                e();
            } else {
                h();
            }
        }
    }

    public final void b(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (((q) this.f4738k).f(str2) != x.m.CANCELLED) {
                ((q) this.f4738k).o(x.m.FAILED, str2);
            }
            linkedList.addAll(((g0.c) this.f4739l).a(str2));
        }
    }

    public final void c() {
        if (!i()) {
            this.f4737j.c();
            try {
                x.m f6 = ((q) this.f4738k).f(this.f4730b);
                ((n) this.f4737j.m()).a(this.f4730b);
                if (f6 == null) {
                    f(false);
                } else if (f6 == x.m.RUNNING) {
                    a(this.f4734g);
                } else if (!f6.f()) {
                    d();
                }
                this.f4737j.h();
            } finally {
                this.f4737j.f();
            }
        }
        List<d> list = this.f4731c;
        if (list != null) {
            for (d dVar : list) {
                dVar.b(this.f4730b);
            }
            e.a(this.f4735h, this.f4737j, this.f4731c);
        }
    }

    public final void d() {
        this.f4737j.c();
        try {
            ((q) this.f4738k).o(x.m.ENQUEUED, this.f4730b);
            ((q) this.f4738k).n(System.currentTimeMillis(), this.f4730b);
            ((q) this.f4738k).k(-1L, this.f4730b);
            this.f4737j.h();
        } finally {
            this.f4737j.f();
            f(true);
        }
    }

    public final void e() {
        this.f4737j.c();
        try {
            ((q) this.f4738k).n(System.currentTimeMillis(), this.f4730b);
            ((q) this.f4738k).o(x.m.ENQUEUED, this.f4730b);
            ((q) this.f4738k).l(this.f4730b);
            ((q) this.f4738k).k(-1L, this.f4730b);
            this.f4737j.h();
        } finally {
            this.f4737j.f();
            f(false);
        }
    }

    public final void f(boolean z5) {
        boolean z6;
        ListenableWorker listenableWorker;
        this.f4737j.c();
        try {
            q qVar = (q) this.f4737j.n();
            qVar.getClass();
            p.k a6 = p.k.a(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1");
            qVar.f1470a.b();
            Cursor g6 = qVar.f1470a.g(a6);
            if (g6.moveToFirst() && g6.getInt(0) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            g6.close();
            a6.I();
            if (!z6) {
                h0.f.a(this.f4729a, RescheduleReceiver.class, false);
            }
            if (z5) {
                ((q) this.f4738k).o(x.m.ENQUEUED, this.f4730b);
                ((q) this.f4738k).k(-1L, this.f4730b);
            }
            if (this.f4732d != null && (listenableWorker = this.e) != null && listenableWorker.a()) {
                f0.a aVar = this.f4736i;
                String str = this.f4730b;
                c cVar = (c) aVar;
                synchronized (cVar.f4694k) {
                    cVar.f4689f.remove(str);
                    cVar.g();
                }
            }
            this.f4737j.h();
            this.f4737j.f();
            this.f4743p.i(Boolean.valueOf(z5));
        } catch (Throwable th) {
            this.f4737j.f();
            throw th;
        }
    }

    public final void g() {
        x.m f6 = ((q) this.f4738k).f(this.f4730b);
        if (f6 == x.m.RUNNING) {
            x.h a6 = x.h.a();
            String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f4730b);
            a6.getClass();
            f(true);
            return;
        }
        x.h a7 = x.h.a();
        String.format("Status for %s is %s; not doing any work", this.f4730b, f6);
        a7.getClass();
        f(false);
    }

    public final void h() {
        this.f4737j.c();
        try {
            b(this.f4730b);
            androidx.work.b bVar = ((ListenableWorker.a.C0002a) this.f4734g).f206a;
            ((q) this.f4738k).m(this.f4730b, bVar);
            this.f4737j.h();
        } finally {
            this.f4737j.f();
            f(false);
        }
    }

    public final boolean i() {
        if (!this.f4745r) {
            return false;
        }
        x.h a6 = x.h.a();
        String.format("Work interrupted for %s", this.f4742o);
        a6.getClass();
        x.m f6 = ((q) this.f4738k).f(this.f4730b);
        if (f6 == null) {
            f(false);
        } else {
            f(!f6.f());
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
        if (r1 != false) goto L95;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.m.run():void");
    }
}
