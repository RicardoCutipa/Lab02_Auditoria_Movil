package com.google.firebase.iid;

import a1.n;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.firebase.iid.FirebaseInstanceId;
import h2.b;
import h2.d;
import j2.d0;
import j2.f0;
import j2.k;
import j2.m;
import j2.q;
import j2.r;
import j2.u;
import java.io.IOException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import javax.annotation.concurrent.GuardedBy;
import r0.l;
import s1.h;
import s2.g;
import u1.c;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public class FirebaseInstanceId {

    /* renamed from: j  reason: collision with root package name */
    public static r f985j;
    @GuardedBy("FirebaseInstanceId.class")

    /* renamed from: l  reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f987l;

    /* renamed from: a  reason: collision with root package name */
    public final Executor f988a;

    /* renamed from: b  reason: collision with root package name */
    public final c f989b;

    /* renamed from: c  reason: collision with root package name */
    public final k f990c;

    /* renamed from: d  reason: collision with root package name */
    public final f0 f991d;
    public final m e;

    /* renamed from: f  reason: collision with root package name */
    public final m2.c f992f;
    @GuardedBy("this")

    /* renamed from: g  reason: collision with root package name */
    public boolean f993g = false;

    /* renamed from: h  reason: collision with root package name */
    public final a f994h;

    /* renamed from: i  reason: collision with root package name */
    public static final long f984i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: k  reason: collision with root package name */
    public static final Pattern f986k = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f995a;

        /* renamed from: b  reason: collision with root package name */
        public final d f996b;
        @GuardedBy("this")

        /* renamed from: c  reason: collision with root package name */
        public boolean f997c;
        @GuardedBy("this")

        /* renamed from: d  reason: collision with root package name */
        public d0 f998d;
        @GuardedBy("this")
        public Boolean e;

        public a(d dVar) {
            this.f996b = dVar;
        }

        public final synchronized boolean a() {
            b();
            Boolean bool = this.e;
            if (bool != null) {
                return bool.booleanValue();
            } else if (this.f995a && FirebaseInstanceId.this.f989b.h()) {
                return true;
            } else {
                return false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [j2.d0] */
        public final synchronized void b() {
            if (this.f997c) {
                return;
            }
            this.f995a = true;
            Boolean c6 = c();
            this.e = c6;
            if (c6 == null && this.f995a) {
                ?? r12 = new b(this) { // from class: j2.d0

                    /* renamed from: a  reason: collision with root package name */
                    public final FirebaseInstanceId.a f2005a;

                    {
                        this.f2005a = this;
                    }

                    @Override // h2.b
                    public final void a(h2.a aVar) {
                        FirebaseInstanceId.a aVar2 = this.f2005a;
                        synchronized (aVar2) {
                            if (aVar2.a()) {
                                FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.this;
                                r rVar = FirebaseInstanceId.f985j;
                                firebaseInstanceId.i();
                            }
                        }
                    }
                };
                this.f998d = r12;
                this.f996b.c(r12);
            }
            this.f997c = true;
        }

        public final Boolean c() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            c cVar = FirebaseInstanceId.this.f989b;
            cVar.a();
            Context context = cVar.f4488a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
                }
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseInstanceId(c cVar, k kVar, ThreadPoolExecutor threadPoolExecutor, ThreadPoolExecutor threadPoolExecutor2, d dVar, g gVar, i2.c cVar2, m2.c cVar3) {
        if (k.b(cVar) != null) {
            synchronized (FirebaseInstanceId.class) {
                if (f985j == null) {
                    cVar.a();
                    f985j = new r(cVar.f4488a);
                }
            }
            this.f989b = cVar;
            this.f990c = kVar;
            this.f991d = new f0(cVar, kVar, threadPoolExecutor, gVar, cVar2, cVar3);
            this.f988a = threadPoolExecutor2;
            this.f994h = new a(dVar);
            this.e = new m(threadPoolExecutor);
            this.f992f = cVar3;
            threadPoolExecutor2.execute(new l(2, this));
            return;
        }
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    public static void d(long j6, u uVar) {
        synchronized (FirebaseInstanceId.class) {
            if (f987l == null) {
                f987l = new ScheduledThreadPoolExecutor(1, new f1.a("FirebaseInstanceId"));
            }
            f987l.schedule(uVar, j6, TimeUnit.SECONDS);
        }
    }

    public static void g() {
        if (!Log.isLoggable("FirebaseInstanceId", 3) && Build.VERSION.SDK_INT == 23) {
            Log.isLoggable("FirebaseInstanceId", 3);
        }
    }

    @Keep
    public static FirebaseInstanceId getInstance(c cVar) {
        return (FirebaseInstanceId) cVar.b(FirebaseInstanceId.class);
    }

    public final String a() {
        c cVar = this.f989b;
        cVar.a();
        n.e("Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.", cVar.f4490c.f4504g);
        cVar.a();
        n.e("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.", cVar.f4490c.f4500b);
        cVar.a();
        n.e("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.", cVar.f4490c.f4499a);
        cVar.a();
        n.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", cVar.f4490c.f4500b.contains(":"));
        cVar.a();
        n.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", f986k.matcher(cVar.f4490c.f4499a).matches());
        i();
        return j();
    }

    public final h b(String str) {
        return s1.k.e(null).h(this.f988a, new q0.b(this, str, "*", 4));
    }

    public final synchronized void c(long j6) {
        d(j6, new u(this, Math.min(Math.max(30L, j6 << 1), f984i)));
        this.f993g = true;
    }

    public final boolean e(q qVar) {
        String str;
        boolean z5;
        if (qVar != null) {
            k kVar = this.f990c;
            synchronized (kVar) {
                if (kVar.f2035b == null) {
                    kVar.d();
                }
                str = kVar.f2035b;
            }
            if (System.currentTimeMillis() <= qVar.f2058c + q.f2055d && str.equals(qVar.f2057b)) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (!z5) {
                return false;
            }
        }
        return true;
    }

    public final String f() {
        String b6 = k.b(this.f989b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            try {
                return ((j2.a) s1.k.b(b(b6), 30000L, TimeUnit.MILLISECONDS)).a();
            } catch (InterruptedException | TimeoutException unused) {
                throw new IOException("SERVICE_NOT_AVAILABLE");
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause instanceof IOException) {
                    if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                        h();
                    }
                    throw ((IOException) cause);
                } else if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                } else {
                    throw new IOException(e);
                }
            }
        }
        throw new IOException("MAIN_THREAD");
    }

    public final synchronized void h() {
        r rVar = f985j;
        synchronized (rVar) {
            rVar.f2060b.clear();
            rVar.f2059a.edit().clear().commit();
        }
        if (this.f994h.a()) {
            synchronized (this) {
                if (!this.f993g) {
                    c(0L);
                }
            }
        }
    }

    public final void i() {
        q a6;
        String b6 = k.b(this.f989b);
        r rVar = f985j;
        String k6 = k();
        synchronized (rVar) {
            a6 = q.a(rVar.f2059a.getString(r.c(k6, b6, "*"), null));
        }
        if (e(a6)) {
            synchronized (this) {
                if (!this.f993g) {
                    c(0L);
                }
            }
        }
    }

    public final String j() {
        try {
            f985j.b(this.f989b.d());
            s1.u id = this.f992f.getId();
            n.h(id, "Task must not be null");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            id.c(new Executor() { // from class: j2.c0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            }, new a2.b(12, countDownLatch));
            countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
            if (id.n()) {
                return (String) id.j();
            }
            if (id.f4397d) {
                throw new CancellationException("Task is already canceled");
            }
            throw new IllegalStateException(id.i());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    public final String k() {
        c cVar = this.f989b;
        cVar.a();
        if ("[DEFAULT]".equals(cVar.f4489b)) {
            return "";
        }
        return this.f989b.d();
    }
}
