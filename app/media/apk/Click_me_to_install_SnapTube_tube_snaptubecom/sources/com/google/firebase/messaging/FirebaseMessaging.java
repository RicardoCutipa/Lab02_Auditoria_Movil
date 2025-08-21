package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.d;
import com.google.firebase.messaging.e;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.b76;
import o.bu7;
import o.c96;
import o.cs4;
import o.fe2;
import o.ge2;
import o.le2;
import o.lk2;
import o.m42;
import o.nc1;
import o.or7;
import o.q88;
import o.rj2;
import o.sy2;
import o.uk2;
import o.v42;
import o.y58;
/* loaded from: classes2.dex */
public class FirebaseMessaging {

    /* renamed from: o  reason: collision with root package name */
    public static final long f261o = TimeUnit.HOURS.toSeconds(8);
    public static e p;
    public static q88 q;
    public static ScheduledExecutorService r;
    public final rj2 a;
    public final uk2 b;
    public final lk2 c;
    public final Context d;
    public final sy2 e;
    public final d f;
    public final a g;
    public final Executor h;
    public final Executor i;
    public final Executor j;
    public final Task k;
    public final cs4 l;
    public boolean m;
    public final Application.ActivityLifecycleCallbacks n;

    /* loaded from: classes2.dex */
    public class a {
        public final or7 a;
        public boolean b;
        public v42 c;
        public Boolean d;

        public a(or7 or7Var) {
            this.a = or7Var;
        }

        public synchronized void b() {
            try {
                if (this.b) {
                    return;
                }
                Boolean e = e();
                this.d = e;
                if (e == null) {
                    v42 v42Var = new v42() { // from class: o.cl2
                        @Override // o.v42
                        public final void a(m42 m42Var) {
                            FirebaseMessaging.a.this.d(m42Var);
                        }
                    };
                    this.c = v42Var;
                    this.a.b(nc1.class, v42Var);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized boolean c() {
            boolean s;
            try {
                b();
                Boolean bool = this.d;
                if (bool != null) {
                    s = bool.booleanValue();
                } else {
                    s = FirebaseMessaging.this.a.s();
                }
            } catch (Throwable th) {
                throw th;
            }
            return s;
        }

        public final /* synthetic */ void d(m42 m42Var) {
            if (c()) {
                FirebaseMessaging.this.E();
            }
        }

        public final Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context j = FirebaseMessaging.this.a.j();
            SharedPreferences sharedPreferences = j.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = j.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(j.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
                }
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseMessaging(rj2 rj2Var, uk2 uk2Var, b76 b76Var, b76 b76Var2, lk2 lk2Var, q88 q88Var, or7 or7Var) {
        this(rj2Var, uk2Var, b76Var, b76Var2, lk2Var, q88Var, or7Var, new cs4(rj2Var.j()));
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull rj2 rj2Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) rj2Var.i(FirebaseMessaging.class);
            Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public static synchronized FirebaseMessaging m() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = getInstance(rj2.k());
        }
        return firebaseMessaging;
    }

    public static synchronized e n(Context context) {
        e eVar;
        synchronized (FirebaseMessaging.class) {
            try {
                if (p == null) {
                    p = new e(context);
                }
                eVar = p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static q88 r() {
        return q;
    }

    public final /* synthetic */ void A(y58 y58Var) {
        if (t()) {
            y58Var.o();
        }
    }

    public final /* synthetic */ void B() {
        c96.c(this.d);
    }

    public synchronized void C(boolean z) {
        this.m = z;
    }

    public final synchronized void D() {
        if (!this.m) {
            F(0L);
        }
    }

    public final void E() {
        uk2 uk2Var = this.b;
        if (uk2Var != null) {
            uk2Var.a();
        } else if (G(q())) {
            D();
        }
    }

    public synchronized void F(long j) {
        k(new bu7(this, Math.min(Math.max(30L, 2 * j), f261o)), j);
        this.m = true;
    }

    public boolean G(e.a aVar) {
        if (aVar != null && !aVar.b(this.l.a())) {
            return false;
        }
        return true;
    }

    public String j() {
        uk2 uk2Var = this.b;
        if (uk2Var != null) {
            try {
                return (String) Tasks.await(uk2Var.c());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        final e.a q2 = q();
        if (!G(q2)) {
            return q2.a;
        }
        final String c = cs4.c(this.a);
        try {
            return (String) Tasks.await(this.f.b(c, new d.a() { // from class: o.al2
                @Override // com.google.firebase.messaging.d.a
                public final Task start() {
                    Task v;
                    v = FirebaseMessaging.this.v(c, q2);
                    return v;
                }
            }));
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    public void k(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (r == null) {
                    r = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                r.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Context l() {
        return this.d;
    }

    public final String o() {
        if ("[DEFAULT]".equals(this.a.l())) {
            return "";
        }
        return this.a.n();
    }

    public Task p() {
        uk2 uk2Var = this.b;
        if (uk2Var != null) {
            return uk2Var.c();
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.h.execute(new Runnable() { // from class: o.zk2
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.x(taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    public e.a q() {
        return n(this.d).d(o(), cs4.c(this.a));
    }

    /* renamed from: s */
    public final void y(String str) {
        if ("[DEFAULT]".equals(this.a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.a.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra(BidResponsed.KEY_TOKEN, str);
            new fe2(this.d).i(intent);
        }
    }

    public boolean t() {
        return this.g.c();
    }

    public boolean u() {
        return this.l.g();
    }

    public final /* synthetic */ Task v(final String str, final e.a aVar) {
        return this.e.e().onSuccessTask(this.j, new SuccessContinuation() { // from class: o.bl2
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                Task w;
                w = FirebaseMessaging.this.w(str, aVar, (String) obj);
                return w;
            }
        });
    }

    public final /* synthetic */ Task w(String str, e.a aVar, String str2) {
        n(this.d).f(o(), str, str2, this.l.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            y(str2);
        }
        return Tasks.forResult(str2);
    }

    public final /* synthetic */ void x(TaskCompletionSource taskCompletionSource) {
        try {
            taskCompletionSource.setResult(j());
        } catch (Exception e) {
            taskCompletionSource.setException(e);
        }
    }

    public final /* synthetic */ void z() {
        if (t()) {
            E();
        }
    }

    public FirebaseMessaging(rj2 rj2Var, uk2 uk2Var, b76 b76Var, b76 b76Var2, lk2 lk2Var, q88 q88Var, or7 or7Var, cs4 cs4Var) {
        this(rj2Var, uk2Var, lk2Var, q88Var, or7Var, cs4Var, new sy2(rj2Var, cs4Var, b76Var, b76Var2, lk2Var), ge2.f(), ge2.c(), ge2.b());
    }

    public FirebaseMessaging(rj2 rj2Var, uk2 uk2Var, lk2 lk2Var, q88 q88Var, or7 or7Var, cs4 cs4Var, sy2 sy2Var, Executor executor, Executor executor2, Executor executor3) {
        this.m = false;
        q = q88Var;
        this.a = rj2Var;
        this.b = uk2Var;
        this.c = lk2Var;
        this.g = new a(or7Var);
        Context j = rj2Var.j();
        this.d = j;
        le2 le2Var = new le2();
        this.n = le2Var;
        this.l = cs4Var;
        this.i = executor;
        this.e = sy2Var;
        this.f = new d(executor);
        this.h = executor2;
        this.j = executor3;
        Context j2 = rj2Var.j();
        if (j2 instanceof Application) {
            ((Application) j2).registerActivityLifecycleCallbacks(le2Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + j2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (uk2Var != null) {
            uk2Var.b(new uk2.a() { // from class: o.vk2
                @Override // o.uk2.a
                public final void a(String str) {
                    FirebaseMessaging.this.y(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: o.wk2
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.z();
            }
        });
        Task e = y58.e(this, cs4Var, sy2Var, j, ge2.g());
        this.k = e;
        e.addOnSuccessListener(executor2, new OnSuccessListener() { // from class: o.xk2
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.this.A((y58) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: o.yk2
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.B();
            }
        });
    }
}
