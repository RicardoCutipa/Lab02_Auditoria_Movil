package com.google.firebase.iid;

import android.os.Build;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.a;
import com.google.firebase.iid.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import o.b76;
import o.ds4;
import o.ek2;
import o.lk2;
import o.ok2;
import o.oo3;
import o.po3;
import o.rj2;
import o.sk2;
import o.ty2;
import o.uk2;
@Deprecated
/* loaded from: classes2.dex */
public class FirebaseInstanceId {
    public static b j;
    public static ScheduledExecutorService l;
    public final Executor a;
    public final rj2 b;
    public final ds4 c;
    public final ty2 d;
    public final a e;
    public final lk2 f;
    public boolean g;
    public final List h;
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public static final Pattern k = Pattern.compile("\\AA[\\w-]{38}\\z");

    public FirebaseInstanceId(rj2 rj2Var, ds4 ds4Var, Executor executor, Executor executor2, b76 b76Var, b76 b76Var2, lk2 lk2Var) {
        this.g = false;
        this.h = new ArrayList();
        if (ds4.c(rj2Var) != null) {
            synchronized (FirebaseInstanceId.class) {
                try {
                    if (j == null) {
                        j = new b(rj2Var.j());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.b = rj2Var;
            this.c = ds4Var;
            this.d = new ty2(rj2Var, ds4Var, b76Var, b76Var2, lk2Var);
            this.a = executor2;
            this.e = new a(executor);
            this.f = lk2Var;
            return;
        }
        throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
    }

    public static Object c(Task task) {
        Preconditions.checkNotNull(task, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.addOnCompleteListener(ok2.a, new OnCompleteListener(countDownLatch) { // from class: o.pk2
            public final CountDownLatch a;

            {
                this.a = countDownLatch;
            }

            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task task2) {
                this.a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return k(task);
    }

    public static void e(rj2 rj2Var) {
        Preconditions.checkNotEmpty(rj2Var.m().e(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        Preconditions.checkNotEmpty(rj2Var.m().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        Preconditions.checkNotEmpty(rj2Var.m().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        Preconditions.checkArgument(t(rj2Var.m().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(s(rj2Var.m().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @NonNull
    @Keep
    public static FirebaseInstanceId getInstance(@NonNull rj2 rj2Var) {
        e(rj2Var);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) rj2Var.i(FirebaseInstanceId.class);
        Preconditions.checkNotNull(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    public static Object k(Task task) {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (!task.isCanceled()) {
            if (task.isComplete()) {
                throw new IllegalStateException(task.getException());
            }
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
        throw new CancellationException("Task is already canceled");
    }

    public static boolean q() {
        if (Log.isLoggable("FirebaseInstanceId", 3)) {
            return true;
        }
        if (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseInstanceId", 3)) {
            return true;
        }
        return false;
    }

    public static boolean s(String str) {
        return k.matcher(str).matches();
    }

    public static boolean t(String str) {
        return str.contains(":");
    }

    public static String z(String str) {
        if (!str.isEmpty() && !str.equalsIgnoreCase(AppMeasurement.FCM_ORIGIN) && !str.equalsIgnoreCase("gcm")) {
            return str;
        }
        return "*";
    }

    public synchronized void A() {
        j.d();
    }

    public synchronized void B(boolean z) {
        this.g = z;
    }

    public synchronized void C() {
        if (!this.g) {
            D(0L);
        }
    }

    public synchronized void D(long j2) {
        f(new c(this, Math.min(Math.max(30L, j2 + j2), i)), j2);
        this.g = true;
    }

    public boolean E(b.a aVar) {
        if (aVar != null && !aVar.c(this.c.a())) {
            return false;
        }
        return true;
    }

    public void a(uk2.a aVar) {
        this.h.add(aVar);
    }

    public final Object b(Task task) {
        try {
            return Tasks.await(task, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    A();
                }
                throw ((IOException) cause);
            } else if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            } else {
                throw new IOException(e);
            }
        }
    }

    public String d() {
        return n(ds4.c(this.b), "*");
    }

    public void f(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (l == null) {
                    l = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("FirebaseInstanceId"));
                }
                l.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public rj2 g() {
        return this.b;
    }

    public String h() {
        try {
            j.i(this.b.n());
            return (String) c(this.f.getId());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    public Task i() {
        e(this.b);
        return j(ds4.c(this.b), "*");
    }

    public final Task j(final String str, String str2) {
        final String z = z(str2);
        return Tasks.forResult(null).continueWithTask(this.a, new Continuation(this, str, z) { // from class: o.nk2
            public final FirebaseInstanceId a;
            public final String b;
            public final String c;

            {
                this.a = this;
                this.b = str;
                this.c = z;
            }

            @Override // com.google.android.gms.tasks.Continuation
            public Object then(Task task) {
                return this.a.y(this.b, this.c, task);
            }
        });
    }

    public final String l() {
        if ("[DEFAULT]".equals(this.b.l())) {
            return "";
        }
        return this.b.n();
    }

    public String m() {
        e(this.b);
        b.a o2 = o();
        if (E(o2)) {
            C();
        }
        return b.a.b(o2);
    }

    public String n(String str, String str2) {
        e(this.b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((oo3) b(j(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    public b.a o() {
        return p(ds4.c(this.b), "*");
    }

    public b.a p(String str, String str2) {
        return j.f(l(), str, str2);
    }

    public boolean r() {
        return this.c.g();
    }

    public final /* synthetic */ Task v(String str, String str2, String str3, String str4) {
        j.h(l(), str, str2, str4, this.c.a());
        return Tasks.forResult(new po3(str3, str4));
    }

    public final /* synthetic */ void w(b.a aVar, oo3 oo3Var) {
        String a = oo3Var.a();
        if (aVar == null || !a.equals(aVar.a)) {
            for (uk2.a aVar2 : this.h) {
                aVar2.a(a);
            }
        }
    }

    public final /* synthetic */ Task x(final String str, final String str2, final String str3, final b.a aVar) {
        return this.d.d(str, str2, str3).onSuccessTask(this.a, new SuccessContinuation(this, str2, str3, str) { // from class: o.rk2
            public final FirebaseInstanceId a;
            public final String b;
            public final String c;
            public final String d;

            {
                this.a = this;
                this.b = str2;
                this.c = str3;
                this.d = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            public Task then(Object obj) {
                return this.a.v(this.b, this.c, this.d, (String) obj);
            }
        }).addOnSuccessListener(sk2.a, new OnSuccessListener(this, aVar) { // from class: o.tk2
            public final FirebaseInstanceId a;
            public final b.a b;

            {
                this.a = this;
                this.b = aVar;
            }

            @Override // com.google.android.gms.tasks.OnSuccessListener
            public void onSuccess(Object obj) {
                this.a.w(this.b, (oo3) obj);
            }
        });
    }

    public final /* synthetic */ Task y(final String str, final String str2, Task task) {
        final String h = h();
        final b.a p = p(str, str2);
        if (!E(p)) {
            return Tasks.forResult(new po3(h, p.a));
        }
        return this.e.a(str, str2, new a.InterfaceC0266a(this, h, str, str2, p) { // from class: o.qk2
            public final FirebaseInstanceId a;
            public final String b;
            public final String c;
            public final String d;
            public final b.a e;

            {
                this.a = this;
                this.b = h;
                this.c = str;
                this.d = str2;
                this.e = p;
            }

            @Override // com.google.firebase.iid.a.InterfaceC0266a
            public Task start() {
                return this.a.x(this.b, this.c, this.d, this.e);
            }
        });
    }

    public FirebaseInstanceId(rj2 rj2Var, b76 b76Var, b76 b76Var2, lk2 lk2Var) {
        this(rj2Var, new ds4(rj2Var.j()), ek2.b(), ek2.b(), b76Var, b76Var2, lk2Var);
    }
}
