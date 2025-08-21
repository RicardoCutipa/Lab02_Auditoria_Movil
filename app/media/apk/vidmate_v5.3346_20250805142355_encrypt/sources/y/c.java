package y;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import g.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import y.m;
/* compiled from: Processor.java */
/* loaded from: classes.dex */
public final class c implements y.a, f0.a {

    /* renamed from: b  reason: collision with root package name */
    public Context f4686b;

    /* renamed from: c  reason: collision with root package name */
    public androidx.work.a f4687c;

    /* renamed from: d  reason: collision with root package name */
    public j0.a f4688d;
    public WorkDatabase e;

    /* renamed from: h  reason: collision with root package name */
    public List<d> f4691h;

    /* renamed from: g  reason: collision with root package name */
    public HashMap f4690g = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public HashMap f4689f = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public HashSet f4692i = new HashSet();

    /* renamed from: j  reason: collision with root package name */
    public final ArrayList f4693j = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public PowerManager.WakeLock f4685a = null;

    /* renamed from: k  reason: collision with root package name */
    public final Object f4694k = new Object();

    /* compiled from: Processor.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public y.a f4695a;

        /* renamed from: b  reason: collision with root package name */
        public String f4696b;

        /* renamed from: c  reason: collision with root package name */
        public t1.a<Boolean> f4697c;

        public a(y.a aVar, String str, i0.c cVar) {
            this.f4695a = aVar;
            this.f4696b = str;
            this.f4697c = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z5;
            try {
                z5 = ((Boolean) ((i0.a) this.f4697c).get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                z5 = true;
            }
            this.f4695a.a(this.f4696b, z5);
        }
    }

    static {
        x.h.b("Processor");
    }

    public c(Context context, androidx.work.a aVar, j0.b bVar, WorkDatabase workDatabase, List list) {
        this.f4686b = context;
        this.f4687c = aVar;
        this.f4688d = bVar;
        this.e = workDatabase;
        this.f4691h = list;
    }

    public static boolean c(String str, m mVar) {
        boolean z5;
        if (mVar != null) {
            mVar.f4745r = true;
            mVar.i();
            t1.a<ListenableWorker.a> aVar = mVar.f4744q;
            if (aVar != null) {
                z5 = ((i0.a) aVar).isDone();
                ((i0.a) mVar.f4744q).cancel(true);
            } else {
                z5 = false;
            }
            ListenableWorker listenableWorker = mVar.e;
            if (listenableWorker != null && !z5) {
                listenableWorker.f();
            } else {
                String.format("WorkSpec %s is already done. Not interrupting.", mVar.f4732d);
                x.h.a().getClass();
            }
            x.h a6 = x.h.a();
            String.format("WorkerWrapper interrupted for %s", str);
            a6.getClass();
            return true;
        }
        x.h a7 = x.h.a();
        String.format("WorkerWrapper could not be found for %s", str);
        a7.getClass();
        return false;
    }

    @Override // y.a
    public final void a(String str, boolean z5) {
        synchronized (this.f4694k) {
            this.f4690g.remove(str);
            x.h a6 = x.h.a();
            String.format("%s %s executed; reschedule = %s", c.class.getSimpleName(), str, Boolean.valueOf(z5));
            a6.getClass();
            Iterator it = this.f4693j.iterator();
            while (it.hasNext()) {
                ((y.a) it.next()).a(str, z5);
            }
        }
    }

    public final void b(y.a aVar) {
        synchronized (this.f4694k) {
            this.f4693j.add(aVar);
        }
    }

    public final boolean d(String str) {
        boolean z5;
        synchronized (this.f4694k) {
            if (!this.f4690g.containsKey(str) && !this.f4689f.containsKey(str)) {
                z5 = false;
            }
            z5 = true;
        }
        return z5;
    }

    public final void e(String str, x.d dVar) {
        synchronized (this.f4694k) {
            x.h a6 = x.h.a();
            String.format("Moving WorkSpec (%s) to the foreground", str);
            a6.getClass();
            m mVar = (m) this.f4690g.remove(str);
            if (mVar != null) {
                if (this.f4685a == null) {
                    PowerManager.WakeLock a7 = h0.l.a(this.f4686b, "ProcessorForegroundLck");
                    this.f4685a = a7;
                    a7.acquire();
                }
                this.f4689f.put(str, mVar);
                Intent d2 = androidx.work.impl.foreground.a.d(this.f4686b, str, dVar);
                Context context = this.f4686b;
                Object obj = g.a.f1429a;
                if (Build.VERSION.SDK_INT >= 26) {
                    a.d.b(context, d2);
                } else {
                    context.startService(d2);
                }
            }
        }
    }

    public final boolean f(String str, WorkerParameters.a aVar) {
        synchronized (this.f4694k) {
            if (d(str)) {
                x.h a6 = x.h.a();
                String.format("Work %s is already enqueued for processing", str);
                a6.getClass();
                return false;
            }
            m.a aVar2 = new m.a(this.f4686b, this.f4687c, this.f4688d, this, this.e, str);
            aVar2.f4751g = this.f4691h;
            if (aVar != null) {
                aVar2.f4752h = aVar;
            }
            m mVar = new m(aVar2);
            i0.c<Boolean> cVar = mVar.f4743p;
            cVar.b(new a(this, str, cVar), ((j0.b) this.f4688d).f1988c);
            this.f4690g.put(str, mVar);
            ((j0.b) this.f4688d).f1986a.execute(mVar);
            x.h a7 = x.h.a();
            String.format("%s: processing %s", c.class.getSimpleName(), str);
            a7.getClass();
            return true;
        }
    }

    public final void g() {
        synchronized (this.f4694k) {
            if (!(!this.f4689f.isEmpty())) {
                Context context = this.f4686b;
                int i6 = androidx.work.impl.foreground.a.f289k;
                Intent intent = new Intent(context, SystemForegroundService.class);
                intent.setAction("ACTION_STOP_FOREGROUND");
                this.f4686b.startService(intent);
                PowerManager.WakeLock wakeLock = this.f4685a;
                if (wakeLock != null) {
                    wakeLock.release();
                    this.f4685a = null;
                }
            }
        }
    }

    public final boolean h(String str) {
        boolean c6;
        synchronized (this.f4694k) {
            x.h a6 = x.h.a();
            String.format("Processor stopping foreground work %s", str);
            a6.getClass();
            c6 = c(str, (m) this.f4689f.remove(str));
        }
        return c6;
    }

    public final boolean i(String str) {
        boolean c6;
        synchronized (this.f4694k) {
            x.h a6 = x.h.a();
            String.format("Processor stopping background work %s", str);
            a6.getClass();
            c6 = c(str, (m) this.f4690g.remove(str));
        }
        return c6;
    }
}
