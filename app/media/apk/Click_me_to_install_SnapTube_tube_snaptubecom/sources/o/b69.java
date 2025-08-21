package o;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
/* loaded from: classes.dex */
public class b69 implements Runnable {
    public static final String t = gb4.f("WorkerWrapper");
    public Context a;
    public String b;
    public List c;
    public WorkerParameters.a d;
    public p59 e;
    public ListenableWorker f;
    public rx7 g;
    public androidx.work.a i;
    public np2 j;
    public WorkDatabase k;
    public q59 l;
    public ok1 m;
    public u59 n;

    /* renamed from: o  reason: collision with root package name */
    public List f530o;
    public String p;
    public volatile boolean s;
    public ListenableWorker.a h = ListenableWorker.a.a();
    public j57 q = j57.t();
    public i44 r = null;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ i44 a;
        public final /* synthetic */ j57 b;

        public a(i44 i44Var, j57 j57Var) {
            this.a = i44Var;
            this.b = j57Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.get();
                gb4.c().a(b69.t, String.format("Starting work for %s", b69.this.e.c), new Throwable[0]);
                b69 b69Var = b69.this;
                b69Var.r = b69Var.f.startWork();
                this.b.r(b69.this.r);
            } catch (Throwable th) {
                this.b.q(th);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public final /* synthetic */ j57 a;
        public final /* synthetic */ String b;

        public b(j57 j57Var, String str) {
            this.a = j57Var;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.a.get();
                    if (aVar == null) {
                        gb4.c().b(b69.t, String.format("%s returned a null result. Treating it as a failure.", b69.this.e.c), new Throwable[0]);
                    } else {
                        gb4.c().a(b69.t, String.format("%s returned a %s result.", b69.this.e.c, aVar), new Throwable[0]);
                        b69.this.h = aVar;
                    }
                } catch (InterruptedException e) {
                    e = e;
                    gb4.c().b(b69.t, String.format("%s failed because it threw an exception/error", this.b), e);
                } catch (CancellationException e2) {
                    gb4.c().d(b69.t, String.format("%s was cancelled", this.b), e2);
                } catch (ExecutionException e3) {
                    e = e3;
                    gb4.c().b(b69.t, String.format("%s failed because it threw an exception/error", this.b), e);
                }
                b69.this.f();
            } catch (Throwable th) {
                b69.this.f();
                throw th;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public Context a;
        public ListenableWorker b;
        public np2 c;
        public rx7 d;
        public androidx.work.a e;
        public WorkDatabase f;
        public String g;
        public List h;
        public WorkerParameters.a i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, rx7 rx7Var, np2 np2Var, WorkDatabase workDatabase, String str) {
            this.a = context.getApplicationContext();
            this.d = rx7Var;
            this.c = np2Var;
            this.e = aVar;
            this.f = workDatabase;
            this.g = str;
        }

        public b69 a() {
            return new b69(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.h = list;
            return this;
        }
    }

    public b69(c cVar) {
        this.a = cVar.a;
        this.g = cVar.d;
        this.j = cVar.c;
        this.b = cVar.g;
        this.c = cVar.h;
        this.d = cVar.i;
        this.f = cVar.b;
        this.i = cVar.e;
        WorkDatabase workDatabase = cVar.f;
        this.k = workDatabase;
        this.l = workDatabase.r();
        this.m = this.k.j();
        this.n = this.k.s();
    }

    public final String a(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.b);
        sb.append(", tags={ ");
        Iterator it2 = list.iterator();
        boolean z = true;
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    public i44 b() {
        return this.q;
    }

    public final void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            gb4.c().d(t, String.format("Worker result SUCCESS for %s", this.p), new Throwable[0]);
            if (this.e.d()) {
                h();
            } else {
                m();
            }
        } else if (aVar instanceof ListenableWorker.a.b) {
            gb4.c().d(t, String.format("Worker result RETRY for %s", this.p), new Throwable[0]);
            g();
        } else {
            gb4.c().d(t, String.format("Worker result FAILURE for %s", this.p), new Throwable[0]);
            if (this.e.d()) {
                h();
            } else {
                l();
            }
        }
    }

    public void d() {
        boolean z;
        this.s = true;
        n();
        i44 i44Var = this.r;
        if (i44Var != null) {
            z = i44Var.isDone();
            this.r.cancel(true);
        } else {
            z = false;
        }
        ListenableWorker listenableWorker = this.f;
        if (listenableWorker != null && !z) {
            listenableWorker.stop();
        } else {
            gb4.c().a(t, String.format("WorkSpec %s is already done. Not interrupting.", this.e), new Throwable[0]);
        }
    }

    public final void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.l.f(str2) != WorkInfo.State.CANCELLED) {
                this.l.b(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.m.a(str2));
        }
    }

    public void f() {
        if (!n()) {
            this.k.beginTransaction();
            try {
                WorkInfo.State f = this.l.f(this.b);
                this.k.q().delete(this.b);
                if (f == null) {
                    i(false);
                } else if (f == WorkInfo.State.RUNNING) {
                    c(this.h);
                } else if (!f.isFinished()) {
                    g();
                }
                this.k.setTransactionSuccessful();
                this.k.endTransaction();
            } catch (Throwable th) {
                this.k.endTransaction();
                throw th;
            }
        }
        List<ju6> list = this.c;
        if (list != null) {
            for (ju6 ju6Var : list) {
                ju6Var.c(this.b);
            }
            qu6.b(this.i, this.k, this.c);
        }
    }

    public final void g() {
        this.k.beginTransaction();
        try {
            this.l.b(WorkInfo.State.ENQUEUED, this.b);
            this.l.t(this.b, System.currentTimeMillis());
            this.l.l(this.b, -1L);
            this.k.setTransactionSuccessful();
        } finally {
            this.k.endTransaction();
            i(true);
        }
    }

    public final void h() {
        this.k.beginTransaction();
        try {
            this.l.t(this.b, System.currentTimeMillis());
            this.l.b(WorkInfo.State.ENQUEUED, this.b);
            this.l.r(this.b);
            this.l.l(this.b, -1L);
            this.k.setTransactionSuccessful();
        } finally {
            this.k.endTransaction();
            i(false);
        }
    }

    public final void i(boolean z) {
        ListenableWorker listenableWorker;
        this.k.beginTransaction();
        try {
            if (!this.k.r().q()) {
                yk5.a(this.a, RescheduleReceiver.class, false);
            }
            if (z) {
                this.l.b(WorkInfo.State.ENQUEUED, this.b);
                this.l.l(this.b, -1L);
            }
            if (this.e != null && (listenableWorker = this.f) != null && listenableWorker.isRunInForeground()) {
                this.j.b(this.b);
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            this.q.p(Boolean.valueOf(z));
        } catch (Throwable th) {
            this.k.endTransaction();
            throw th;
        }
    }

    public final void j() {
        WorkInfo.State f = this.l.f(this.b);
        if (f == WorkInfo.State.RUNNING) {
            gb4.c().a(t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.b), new Throwable[0]);
            i(true);
            return;
        }
        gb4.c().a(t, String.format("Status for %s is %s; not doing any work", this.b, f), new Throwable[0]);
        i(false);
    }

    public final void k() {
        androidx.work.b b2;
        if (n()) {
            return;
        }
        this.k.beginTransaction();
        try {
            p59 g = this.l.g(this.b);
            this.e = g;
            if (g == null) {
                gb4.c().b(t, String.format("Didn't find WorkSpec for id %s", this.b), new Throwable[0]);
                i(false);
                this.k.setTransactionSuccessful();
            } else if (g.b != WorkInfo.State.ENQUEUED) {
                j();
                this.k.setTransactionSuccessful();
                gb4.c().a(t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.e.c), new Throwable[0]);
            } else {
                if (g.d() || this.e.c()) {
                    long currentTimeMillis = System.currentTimeMillis();
                    p59 p59Var = this.e;
                    if (p59Var.n != 0 && currentTimeMillis < p59Var.a()) {
                        gb4.c().a(t, String.format("Delaying execution for %s because it is being executed before schedule.", this.e.c), new Throwable[0]);
                        i(true);
                        this.k.setTransactionSuccessful();
                        return;
                    }
                }
                this.k.setTransactionSuccessful();
                this.k.endTransaction();
                if (this.e.d()) {
                    b2 = this.e.e;
                } else {
                    vm3 b3 = this.i.f().b(this.e.d);
                    if (b3 == null) {
                        gb4.c().b(t, String.format("Could not create Input Merger %s", this.e.d), new Throwable[0]);
                        l();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.e.e);
                    arrayList.addAll(this.l.h(this.b));
                    b2 = b3.b(arrayList);
                }
                WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.b), b2, this.f530o, this.d, this.e.k, this.i.e(), this.g, this.i.m(), new l59(this.k, this.g), new v49(this.k, this.j, this.g));
                if (this.f == null) {
                    this.f = this.i.m().b(this.a, this.e.c, workerParameters);
                }
                ListenableWorker listenableWorker = this.f;
                if (listenableWorker == null) {
                    gb4.c().b(t, String.format("Could not create Worker %s", this.e.c), new Throwable[0]);
                    l();
                } else if (listenableWorker.isUsed()) {
                    gb4.c().b(t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.e.c), new Throwable[0]);
                    l();
                } else {
                    this.f.setUsed();
                    if (o()) {
                        if (n()) {
                            return;
                        }
                        j57 t2 = j57.t();
                        u49 u49Var = new u49(this.a, this.e, this.f, workerParameters.b(), this.g);
                        this.g.a().execute(u49Var);
                        i44 a2 = u49Var.a();
                        a2.a(new a(a2, t2), this.g.a());
                        t2.a(new b(t2, this.p), this.g.getBackgroundExecutor());
                        return;
                    }
                    j();
                }
            }
        } finally {
            this.k.endTransaction();
        }
    }

    public void l() {
        this.k.beginTransaction();
        try {
            e(this.b);
            this.l.o(this.b, ((ListenableWorker.a.C0054a) this.h).e());
            this.k.setTransactionSuccessful();
        } finally {
            this.k.endTransaction();
            i(false);
        }
    }

    public final void m() {
        this.k.beginTransaction();
        try {
            this.l.b(WorkInfo.State.SUCCEEDED, this.b);
            this.l.o(this.b, ((ListenableWorker.a.c) this.h).e());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.m.a(this.b)) {
                if (this.l.f(str) == WorkInfo.State.BLOCKED && this.m.b(str)) {
                    gb4.c().d(t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.l.b(WorkInfo.State.ENQUEUED, str);
                    this.l.t(str, currentTimeMillis);
                }
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            i(false);
        } catch (Throwable th) {
            this.k.endTransaction();
            i(false);
            throw th;
        }
    }

    public final boolean n() {
        if (!this.s) {
            return false;
        }
        gb4.c().a(t, String.format("Work interrupted for %s", this.p), new Throwable[0]);
        WorkInfo.State f = this.l.f(this.b);
        if (f == null) {
            i(false);
        } else {
            i(!f.isFinished());
        }
        return true;
    }

    public final boolean o() {
        boolean z;
        this.k.beginTransaction();
        try {
            if (this.l.f(this.b) == WorkInfo.State.ENQUEUED) {
                this.l.b(WorkInfo.State.RUNNING, this.b);
                this.l.s(this.b);
                z = true;
            } else {
                z = false;
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            return z;
        } catch (Throwable th) {
            this.k.endTransaction();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List b2 = this.n.b(this.b);
        this.f530o = b2;
        this.p = a(b2);
        k();
    }
}
