package y;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.a;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.utils.ForceStopRunnable;
import b.a;
import com.video.fun.app.R;
import g0.q;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p.h;
import s.c;
import x.h;
import x.n;
import x.o;
/* compiled from: WorkManagerImpl.java */
/* loaded from: classes.dex */
public final class j extends n {

    /* renamed from: j  reason: collision with root package name */
    public static j f4711j;

    /* renamed from: k  reason: collision with root package name */
    public static j f4712k;

    /* renamed from: l  reason: collision with root package name */
    public static final Object f4713l;

    /* renamed from: a  reason: collision with root package name */
    public Context f4714a;

    /* renamed from: b  reason: collision with root package name */
    public androidx.work.a f4715b;

    /* renamed from: c  reason: collision with root package name */
    public WorkDatabase f4716c;

    /* renamed from: d  reason: collision with root package name */
    public j0.a f4717d;
    public List<d> e;

    /* renamed from: f  reason: collision with root package name */
    public c f4718f;

    /* renamed from: g  reason: collision with root package name */
    public h0.g f4719g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4720h;

    /* renamed from: i  reason: collision with root package name */
    public BroadcastReceiver.PendingResult f4721i;

    static {
        x.h.b("WorkManagerImpl");
        f4711j = null;
        f4712k = null;
        f4713l = new Object();
    }

    public j(Context context, androidx.work.a aVar, j0.b bVar) {
        h.a aVar2;
        Executor executor;
        int i6;
        String str;
        boolean z5;
        d dVar;
        char c6;
        boolean z6 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        h0.i iVar = bVar.f1986a;
        int i7 = WorkDatabase.f227k;
        if (z6) {
            aVar2 = new h.a(applicationContext, null);
            aVar2.f3377h = true;
        } else {
            String str2 = i.f4709a;
            aVar2 = new h.a(applicationContext, "androidx.work.workdb");
            aVar2.f3376g = new g(applicationContext);
        }
        aVar2.e = iVar;
        h hVar = new h();
        if (aVar2.f3374d == null) {
            aVar2.f3374d = new ArrayList<>();
        }
        aVar2.f3374d.add(hVar);
        aVar2.a(androidx.work.impl.a.f237a);
        aVar2.a(new a.h(applicationContext, 2, 3));
        aVar2.a(androidx.work.impl.a.f238b);
        aVar2.a(androidx.work.impl.a.f239c);
        aVar2.a(new a.h(applicationContext, 5, 6));
        aVar2.a(androidx.work.impl.a.f240d);
        aVar2.a(androidx.work.impl.a.e);
        aVar2.a(androidx.work.impl.a.f241f);
        aVar2.a(new a.i(applicationContext));
        aVar2.a(new a.h(applicationContext, 10, 11));
        aVar2.a(androidx.work.impl.a.f242g);
        aVar2.f3378i = false;
        aVar2.f3379j = true;
        Context context2 = aVar2.f3373c;
        if (context2 != null) {
            if (aVar2.f3371a != null) {
                Executor executor2 = aVar2.e;
                if (executor2 == null && aVar2.f3375f == null) {
                    a.ExecutorC0007a executorC0007a = b.a.f309c;
                    aVar2.f3375f = executorC0007a;
                    aVar2.e = executorC0007a;
                } else if (executor2 != null && aVar2.f3375f == null) {
                    aVar2.f3375f = executor2;
                } else if (executor2 == null && (executor = aVar2.f3375f) != null) {
                    aVar2.e = executor;
                }
                if (aVar2.f3376g == null) {
                    aVar2.f3376g = new t.c();
                }
                String str3 = aVar2.f3372b;
                c.InterfaceC0055c interfaceC0055c = aVar2.f3376g;
                h.c cVar = aVar2.f3380k;
                ArrayList<h.b> arrayList = aVar2.f3374d;
                boolean z7 = aVar2.f3377h;
                ActivityManager activityManager = (ActivityManager) context2.getSystemService("activity");
                if (activityManager != null && !activityManager.isLowRamDevice()) {
                    i6 = 3;
                } else {
                    i6 = 2;
                }
                Executor executor3 = aVar2.e;
                p.a aVar3 = new p.a(context2, str3, interfaceC0055c, cVar, arrayList, z7, i6, executor3, aVar2.f3375f, aVar2.f3378i, aVar2.f3379j);
                Class<T> cls = aVar2.f3371a;
                String name = cls.getPackage().getName();
                String canonicalName = cls.getCanonicalName();
                canonicalName = name.isEmpty() ? canonicalName : canonicalName.substring(name.length() + 1);
                String str4 = canonicalName.replace('.', '_') + "_Impl";
                try {
                    if (name.isEmpty()) {
                        str = str4;
                    } else {
                        str = name + "." + str4;
                    }
                    p.h hVar2 = (p.h) Class.forName(str).newInstance();
                    s.c e = hVar2.e(aVar3);
                    hVar2.f3365c = e;
                    if (e instanceof p.l) {
                        ((p.l) e).f3397a = aVar3;
                    }
                    if (i6 == 3) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    e.setWriteAheadLoggingEnabled(z5);
                    hVar2.f3368g = arrayList;
                    hVar2.f3364b = executor3;
                    new ArrayDeque();
                    hVar2.e = z7;
                    hVar2.f3367f = z5;
                    WorkDatabase workDatabase = (WorkDatabase) hVar2;
                    Context applicationContext2 = context.getApplicationContext();
                    h.a aVar4 = new h.a(aVar.f219f);
                    synchronized (x.h.class) {
                        x.h.f4609a = aVar4;
                    }
                    d[] dVarArr = new d[2];
                    int i8 = e.f4698a;
                    if (Build.VERSION.SDK_INT >= 23) {
                        dVar = new b0.b(applicationContext2, this);
                        c6 = 1;
                        h0.f.a(applicationContext2, SystemJobService.class, true);
                        x.h.a().getClass();
                    } else {
                        try {
                            dVar = (d) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(applicationContext2);
                            x.h a6 = x.h.a();
                            String.format("Created %s", "androidx.work.impl.background.gcm.GcmScheduler");
                            a6.getClass();
                        } catch (Throwable unused) {
                            x.h.a().getClass();
                            dVar = null;
                        }
                        if (dVar == null) {
                            dVar = new a0.b(applicationContext2);
                            c6 = 1;
                            h0.f.a(applicationContext2, SystemAlarmService.class, true);
                            x.h.a().getClass();
                        } else {
                            c6 = 1;
                        }
                    }
                    dVarArr[0] = dVar;
                    dVarArr[c6] = new z.c(applicationContext2, aVar, bVar, this);
                    List<d> asList = Arrays.asList(dVarArr);
                    c cVar2 = new c(context, aVar, bVar, workDatabase, asList);
                    Context applicationContext3 = context.getApplicationContext();
                    this.f4714a = applicationContext3;
                    this.f4715b = aVar;
                    this.f4717d = bVar;
                    this.f4716c = workDatabase;
                    this.e = asList;
                    this.f4718f = cVar2;
                    this.f4719g = new h0.g(workDatabase);
                    this.f4720h = false;
                    if (Build.VERSION.SDK_INT >= 24 && applicationContext3.isDeviceProtectedStorage()) {
                        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
                    }
                    ((j0.b) this.f4717d).a(new ForceStopRunnable(applicationContext3, this));
                    return;
                } catch (ClassNotFoundException unused2) {
                    StringBuilder c7 = c.b.c("cannot find implementation for ");
                    c7.append(cls.getCanonicalName());
                    c7.append(". ");
                    c7.append(str4);
                    c7.append(" does not exist");
                    throw new RuntimeException(c7.toString());
                } catch (IllegalAccessException unused3) {
                    StringBuilder c8 = c.b.c("Cannot access the constructor");
                    c8.append(cls.getCanonicalName());
                    throw new RuntimeException(c8.toString());
                } catch (InstantiationException unused4) {
                    StringBuilder c9 = c.b.c("Failed to create an instance of ");
                    c9.append(cls.getCanonicalName());
                    throw new RuntimeException(c9.toString());
                }
            }
            throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
        }
        throw new IllegalArgumentException("Cannot provide null context for the database.");
    }

    public static j b(Context context) {
        j jVar;
        Object obj = f4713l;
        synchronized (obj) {
            synchronized (obj) {
                jVar = f4711j;
                if (jVar == null) {
                    jVar = f4712k;
                }
            }
            return jVar;
        }
        if (jVar == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof a.b) {
                c(applicationContext, ((a.b) applicationContext).a());
                jVar = b(applicationContext);
            } else {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
        }
        return jVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0016, code lost:
        r4 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
        if (y.j.f4712k != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
        y.j.f4712k = new y.j(r4, r5, new j0.b(r5.f216b));
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        y.j.f4711j = y.j.f4712k;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r4, androidx.work.a r5) {
        /*
            java.lang.Object r0 = y.j.f4713l
            monitor-enter(r0)
            y.j r1 = y.j.f4711j     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L14
            y.j r2 = y.j.f4712k     // Catch: java.lang.Throwable -> L32
            if (r2 != 0) goto Lc
            goto L14
        Lc:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L32
            java.lang.String r5 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L32
            throw r4     // Catch: java.lang.Throwable -> L32
        L14:
            if (r1 != 0) goto L30
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L32
            y.j r1 = y.j.f4712k     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L2c
            y.j r1 = new y.j     // Catch: java.lang.Throwable -> L32
            j0.b r2 = new j0.b     // Catch: java.lang.Throwable -> L32
            java.util.concurrent.ExecutorService r3 = r5.f216b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L32
            r1.<init>(r4, r5, r2)     // Catch: java.lang.Throwable -> L32
            y.j.f4712k = r1     // Catch: java.lang.Throwable -> L32
        L2c:
            y.j r4 = y.j.f4712k     // Catch: java.lang.Throwable -> L32
            y.j.f4711j = r4     // Catch: java.lang.Throwable -> L32
        L30:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return
        L32:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y.j.c(android.content.Context, androidx.work.a):void");
    }

    public final x.k a(List<? extends o> list) {
        if (!list.isEmpty()) {
            return new f(this, null, 2, list).a();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    public final void d() {
        synchronized (f4713l) {
            this.f4720h = true;
            BroadcastReceiver.PendingResult pendingResult = this.f4721i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f4721i = null;
            }
        }
    }

    public final void e() {
        ArrayList e;
        if (Build.VERSION.SDK_INT >= 23) {
            Context context = this.f4714a;
            String str = b0.b.e;
            JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
            if (jobScheduler != null && (e = b0.b.e(context, jobScheduler)) != null && !e.isEmpty()) {
                Iterator it = e.iterator();
                while (it.hasNext()) {
                    b0.b.a(jobScheduler, ((JobInfo) it.next()).getId());
                }
            }
        }
        q qVar = (q) this.f4716c.n();
        qVar.f1470a.b();
        t.e a6 = qVar.f1477i.a();
        qVar.f1470a.c();
        try {
            a6.H();
            qVar.f1470a.h();
            qVar.f1470a.f();
            qVar.f1477i.c(a6);
            e.a(this.f4715b, this.f4716c, this.e);
        } catch (Throwable th) {
            qVar.f1470a.f();
            qVar.f1477i.c(a6);
            throw th;
        }
    }

    public final void f(String str, WorkerParameters.a aVar) {
        ((j0.b) this.f4717d).a(new h0.j(this, str, aVar));
    }

    public final void g(String str) {
        ((j0.b) this.f4717d).a(new h0.k(this, str, false));
    }
}
