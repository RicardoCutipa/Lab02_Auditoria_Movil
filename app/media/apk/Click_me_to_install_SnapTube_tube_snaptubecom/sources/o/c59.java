package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.R$bool;
import androidx.work.WorkerParameters;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import o.gb4;
/* loaded from: classes.dex */
public class c59 extends a59 {
    public static final String j = gb4.f("WorkManagerImpl");
    public static c59 k = null;
    public static c59 l = null;
    public static final Object m = new Object();
    public Context a;
    public androidx.work.a b;
    public WorkDatabase c;
    public rx7 d;
    public List e;
    public s46 f;
    public q26 g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;

    public c59(Context context, androidx.work.a aVar, rx7 rx7Var) {
        this(context, aVar, rx7Var, context.getResources().getBoolean(R$bool.workmanager_test_configuration));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0018, code lost:
        r4 = r4.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
        if (o.c59.l != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0020, code lost:
        o.c59.l = new o.c59(r4, r5, new o.d59(r5.l()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        o.c59.k = o.c59.l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j(android.content.Context r4, androidx.work.a r5) {
        /*
            java.lang.Object r0 = o.c59.m
            monitor-enter(r0)
            o.c59 r1 = o.c59.k     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            o.c59 r2 = o.c59.l     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r5 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L14
            throw r4     // Catch: java.lang.Throwable -> L14
        L14:
            r4 = move-exception
            goto L36
        L16:
            if (r1 != 0) goto L34
            android.content.Context r4 = r4.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            o.c59 r1 = o.c59.l     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L30
            o.c59 r1 = new o.c59     // Catch: java.lang.Throwable -> L14
            o.d59 r2 = new o.d59     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.Executor r3 = r5.l()     // Catch: java.lang.Throwable -> L14
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L14
            r1.<init>(r4, r5, r2)     // Catch: java.lang.Throwable -> L14
            o.c59.l = r1     // Catch: java.lang.Throwable -> L14
        L30:
            o.c59 r4 = o.c59.l     // Catch: java.lang.Throwable -> L14
            o.c59.k = r4     // Catch: java.lang.Throwable -> L14
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L36:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o.c59.j(android.content.Context, androidx.work.a):void");
    }

    public static c59 p() {
        synchronized (m) {
            try {
                c59 c59Var = k;
                if (c59Var != null) {
                    return c59Var;
                }
                return l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c59 q(Context context) {
        c59 p;
        synchronized (m) {
            try {
                p = p();
                if (p == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext instanceof a.c) {
                        j(applicationContext, ((a.c) applicationContext).a());
                        p = q(applicationContext);
                    } else {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return p;
    }

    public void A(String str) {
        B(str, null);
    }

    public void B(String str, WorkerParameters.a aVar) {
        this.d.b(new zm7(this, str, aVar));
    }

    public void C(String str) {
        this.d.b(new yo7(this, str, true));
    }

    public void D(String str) {
        this.d.b(new yo7(this, str, false));
    }

    @Override // o.a59
    public r49 b(String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        if (!list.isEmpty()) {
            return new s49(this, str, existingWorkPolicy, list);
        }
        throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
    }

    @Override // o.a59
    public fi5 d(List list) {
        if (!list.isEmpty()) {
            return new s49(this, list).a();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @Override // o.a59
    public fi5 e(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.d dVar) {
        return m(str, existingPeriodicWorkPolicy, dVar).a();
    }

    @Override // o.a59
    public fi5 g(String str, ExistingWorkPolicy existingWorkPolicy, List list) {
        return new s49(this, str, existingWorkPolicy, list).a();
    }

    @Override // o.a59
    public i44 i(String str) {
        oo7 a = oo7.a(this, str);
        this.d.getBackgroundExecutor().execute(a);
        return a.b();
    }

    public fi5 k(UUID uuid) {
        eh0 b = eh0.b(uuid, this);
        this.d.b(b);
        return b.d();
    }

    public List l(Context context, androidx.work.a aVar, rx7 rx7Var) {
        return Arrays.asList(qu6.a(context, this), new sz2(context, aVar, rx7Var, this));
    }

    public s49 m(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, androidx.work.d dVar) {
        ExistingWorkPolicy existingWorkPolicy;
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP) {
            existingWorkPolicy = ExistingWorkPolicy.KEEP;
        } else {
            existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        }
        return new s49(this, str, existingWorkPolicy, Collections.singletonList(dVar));
    }

    public Context n() {
        return this.a;
    }

    public androidx.work.a o() {
        return this.b;
    }

    public q26 r() {
        return this.g;
    }

    public s46 s() {
        return this.f;
    }

    public List t() {
        return this.e;
    }

    public WorkDatabase u() {
        return this.c;
    }

    public rx7 v() {
        return this.d;
    }

    public final void w(Context context, androidx.work.a aVar, rx7 rx7Var, WorkDatabase workDatabase, List list, s46 s46Var) {
        boolean isDeviceProtectedStorage;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = aVar;
        this.d = rx7Var;
        this.c = workDatabase;
        this.e = list;
        this.f = s46Var;
        this.g = new q26(workDatabase);
        this.h = false;
        if (Build.VERSION.SDK_INT >= 24) {
            isDeviceProtectedStorage = applicationContext.isDeviceProtectedStorage();
            if (isDeviceProtectedStorage) {
                throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
            }
        }
        this.d.b(new ForceStopRunnable(applicationContext, this));
    }

    public void x() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void y() {
        if (Build.VERSION.SDK_INT >= 23) {
            mv7.b(n());
        }
        u().r().k();
        qu6.b(o(), u(), t());
    }

    public void z(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (m) {
            try {
                this.i = pendingResult;
                if (this.h) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public c59(Context context, androidx.work.a aVar, rx7 rx7Var, boolean z) {
        this(context, aVar, rx7Var, WorkDatabase.i(context.getApplicationContext(), rx7Var.getBackgroundExecutor(), z));
    }

    public c59(Context context, androidx.work.a aVar, rx7 rx7Var, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        gb4.e(new gb4.a(aVar.j()));
        List l2 = l(applicationContext, aVar, rx7Var);
        w(context, aVar, rx7Var, workDatabase, l2, new s46(context, aVar, rx7Var, workDatabase, l2));
    }
}
