package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import java.util.HashMap;
import x.h;
import y.a;
import y.c;
import y.j;
/* loaded from: classes.dex */
public class SystemJobService extends JobService implements a {

    /* renamed from: c  reason: collision with root package name */
    public static final String f283c = h.b("SystemJobService");

    /* renamed from: a  reason: collision with root package name */
    public j f284a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f285b = new HashMap();

    @Override // y.a
    public final void a(String str, boolean z5) {
        JobParameters jobParameters;
        h a6 = h.a();
        String.format("%s executed on JobScheduler", str);
        a6.getClass();
        synchronized (this.f285b) {
            jobParameters = (JobParameters) this.f285b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z5);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            j b6 = j.b(getApplicationContext());
            this.f284a = b6;
            b6.f4718f.b(this);
        } catch (IllegalStateException unused) {
            if (Application.class.equals(getApplication().getClass())) {
                h.a().c(f283c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        j jVar = this.f284a;
        if (jVar != null) {
            c cVar = jVar.f4718f;
            synchronized (cVar.f4694k) {
                cVar.f4693j.remove(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // android.app.job.JobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onStartJob(android.app.job.JobParameters r9) {
        /*
            r8 = this;
            y.j r0 = r8.f284a
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L11
            x.h r0 = x.h.a()
            r0.getClass()
            r8.jobFinished(r9, r1)
            return r2
        L11:
            java.lang.String r0 = "EXTRA_WORK_SPEC_ID"
            r3 = 0
            android.os.PersistableBundle r4 = r9.getExtras()     // Catch: java.lang.NullPointerException -> L25
            if (r4 == 0) goto L25
            boolean r5 = r4.containsKey(r0)     // Catch: java.lang.NullPointerException -> L25
            if (r5 == 0) goto L25
            java.lang.String r0 = r4.getString(r0)     // Catch: java.lang.NullPointerException -> L25
            goto L26
        L25:
            r0 = r3
        L26:
            boolean r4 = android.text.TextUtils.isEmpty(r0)
            if (r4 == 0) goto L34
            x.h r9 = x.h.a()
            r9.getClass()
            return r2
        L34:
            java.util.HashMap r4 = r8.f285b
            monitor-enter(r4)
            java.util.HashMap r5 = r8.f285b     // Catch: java.lang.Throwable -> L9f
            boolean r5 = r5.containsKey(r0)     // Catch: java.lang.Throwable -> L9f
            if (r5 == 0) goto L51
            x.h r9 = x.h.a()     // Catch: java.lang.Throwable -> L9f
            java.lang.String r3 = "Job is already being executed by SystemJobService: %s"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L9f
            r1[r2] = r0     // Catch: java.lang.Throwable -> L9f
            java.lang.String.format(r3, r1)     // Catch: java.lang.Throwable -> L9f
            r9.getClass()     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9f
            return r2
        L51:
            x.h r5 = x.h.a()     // Catch: java.lang.Throwable -> L9f
            java.lang.String r6 = "onStartJob for %s"
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L9f
            r7[r2] = r0     // Catch: java.lang.Throwable -> L9f
            java.lang.String.format(r6, r7)     // Catch: java.lang.Throwable -> L9f
            r5.getClass()     // Catch: java.lang.Throwable -> L9f
            java.util.HashMap r2 = r8.f285b     // Catch: java.lang.Throwable -> L9f
            r2.put(r0, r9)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9f
            int r2 = android.os.Build.VERSION.SDK_INT
            r4 = 24
            if (r2 < r4) goto L99
            androidx.work.WorkerParameters$a r3 = new androidx.work.WorkerParameters$a
            r3.<init>()
            android.net.Uri[] r4 = r9.getTriggeredContentUris()
            if (r4 == 0) goto L82
            android.net.Uri[] r4 = r9.getTriggeredContentUris()
            java.util.List r4 = java.util.Arrays.asList(r4)
            r3.f214b = r4
        L82:
            java.lang.String[] r4 = r9.getTriggeredContentAuthorities()
            if (r4 == 0) goto L92
            java.lang.String[] r4 = r9.getTriggeredContentAuthorities()
            java.util.List r4 = java.util.Arrays.asList(r4)
            r3.f213a = r4
        L92:
            r4 = 28
            if (r2 < r4) goto L99
            r9.getNetwork()
        L99:
            y.j r9 = r8.f284a
            r9.f(r0, r3)
            return r1
        L9f:
            r9 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9f
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.systemjob.SystemJobService.onStartJob(android.app.job.JobParameters):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    @Override // android.app.job.JobService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onStopJob(android.app.job.JobParameters r6) {
        /*
            r5 = this;
            y.j r0 = r5.f284a
            r1 = 1
            if (r0 != 0) goto Ld
            x.h r6 = x.h.a()
            r6.getClass()
            return r1
        Ld:
            java.lang.String r0 = "EXTRA_WORK_SPEC_ID"
            android.os.PersistableBundle r6 = r6.getExtras()     // Catch: java.lang.NullPointerException -> L20
            if (r6 == 0) goto L20
            boolean r2 = r6.containsKey(r0)     // Catch: java.lang.NullPointerException -> L20
            if (r2 == 0) goto L20
            java.lang.String r6 = r6.getString(r0)     // Catch: java.lang.NullPointerException -> L20
            goto L21
        L20:
            r6 = 0
        L21:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r2 = 0
            if (r0 == 0) goto L30
            x.h r6 = x.h.a()
            r6.getClass()
            return r2
        L30:
            x.h r0 = x.h.a()
            java.lang.String r3 = "onStopJob for %s"
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r4[r2] = r6
            java.lang.String.format(r3, r4)
            r0.getClass()
            java.util.HashMap r0 = r5.f285b
            monitor-enter(r0)
            java.util.HashMap r2 = r5.f285b     // Catch: java.lang.Throwable -> L61
            r2.remove(r6)     // Catch: java.lang.Throwable -> L61
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            y.j r0 = r5.f284a
            r0.g(r6)
            y.j r0 = r5.f284a
            y.c r0 = r0.f4718f
            java.lang.Object r2 = r0.f4694k
            monitor-enter(r2)
            java.util.HashSet r0 = r0.f4692i     // Catch: java.lang.Throwable -> L5e
            boolean r6 = r0.contains(r6)     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
            r6 = r6 ^ r1
            return r6
        L5e:
            r6 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L5e
            throw r6
        L61:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.systemjob.SystemJobService.onStopJob(android.app.job.JobParameters):boolean");
    }
}
