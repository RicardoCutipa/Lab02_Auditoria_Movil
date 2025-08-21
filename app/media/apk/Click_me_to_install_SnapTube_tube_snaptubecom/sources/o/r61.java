package o;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* loaded from: classes2.dex */
public class r61 {
    public final Context a;
    public final rj2 b;
    public final lc1 c;
    public s61 f;
    public s61 g;
    public boolean h;
    public p61 i;
    public final hi3 j;
    public final zh2 k;
    public final rc0 l;
    public final rg m;
    public final ExecutorService n;

    /* renamed from: o  reason: collision with root package name */
    public final n61 f647o;
    public final t61 p;
    public final long e = System.currentTimeMillis();
    public final hf5 d = new hf5();

    /* loaded from: classes2.dex */
    public class a implements Callable {
        public final /* synthetic */ x57 a;

        public a(x57 x57Var) {
            this.a = x57Var;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Task call() {
            return r61.this.i(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public final /* synthetic */ x57 a;

        public b(x57 x57Var) {
            this.a = x57Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            r61.this.i(this.a);
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Callable {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            try {
                boolean d = r61.this.f.d();
                if (!d) {
                    jb4.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(d);
            } catch (Exception e) {
                jb4.f().e("Problem encountered deleting Crashlytics initialization marker.", e);
                return Boolean.FALSE;
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements Callable {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            return Boolean.valueOf(r61.this.i.u());
        }
    }

    public r61(rj2 rj2Var, hi3 hi3Var, t61 t61Var, lc1 lc1Var, rc0 rc0Var, rg rgVar, zh2 zh2Var, ExecutorService executorService) {
        this.b = rj2Var;
        this.c = lc1Var;
        this.a = rj2Var.j();
        this.j = hi3Var;
        this.p = t61Var;
        this.l = rc0Var;
        this.m = rgVar;
        this.n = executorService;
        this.k = zh2Var;
        this.f647o = new n61(executorService);
    }

    public static String l() {
        return "18.2.10";
    }

    public static boolean m(String str, boolean z) {
        if (!z) {
            jb4.f().i("Configured not to require a build ID.");
            return true;
        } else if (!TextUtils.isEmpty(str)) {
            return true;
        } else {
            Log.e("FirebaseCrashlytics", ".");
            Log.e("FirebaseCrashlytics", ".     |  | ");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".   \\ |  | /");
            Log.e("FirebaseCrashlytics", ".    \\    /");
            Log.e("FirebaseCrashlytics", ".     \\  /");
            Log.e("FirebaseCrashlytics", ".      \\/");
            Log.e("FirebaseCrashlytics", ".");
            Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
            Log.e("FirebaseCrashlytics", ".");
            Log.e("FirebaseCrashlytics", ".      /\\");
            Log.e("FirebaseCrashlytics", ".     /  \\");
            Log.e("FirebaseCrashlytics", ".    /    \\");
            Log.e("FirebaseCrashlytics", ".   / |  | \\");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".     |  |");
            Log.e("FirebaseCrashlytics", ".");
            return false;
        }
    }

    public final void d() {
        try {
            this.h = Boolean.TRUE.equals((Boolean) yi8.d(this.f647o.h(new d())));
        } catch (Exception unused) {
            this.h = false;
        }
    }

    public Task e() {
        return this.i.o();
    }

    public Task f() {
        return this.i.t();
    }

    public boolean g() {
        return this.h;
    }

    public boolean h() {
        return this.f.c();
    }

    public final Task i(x57 x57Var) {
        q();
        try {
            this.l.a(new qc0() { // from class: o.q61
                @Override // o.qc0
                public final void a(String str) {
                    r61.this.n(str);
                }
            });
            if (!x57Var.b().b.a) {
                jb4.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return Tasks.forException(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.i.B(x57Var)) {
                jb4.f().k("Previous sessions could not be finalized.");
            }
            return this.i.U(x57Var.a());
        } catch (Exception e) {
            jb4.f().e("Crashlytics encountered a problem during asynchronous initialization.", e);
            return Tasks.forException(e);
        } finally {
            p();
        }
    }

    public Task j(x57 x57Var) {
        return yi8.e(this.n, new a(x57Var));
    }

    public final void k(x57 x57Var) {
        Future<?> submit = this.n.submit(new b(x57Var));
        jb4.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            submit.get(4L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            jb4.f().e("Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e2) {
            jb4.f().e("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            jb4.f().e("Crashlytics timed out during initialization.", e3);
        }
    }

    public void n(String str) {
        this.i.Y(System.currentTimeMillis() - this.e, str);
    }

    public void o(Throwable th) {
        this.i.X(Thread.currentThread(), th);
    }

    public void p() {
        this.f647o.h(new c());
    }

    public void q() {
        this.f647o.b();
        this.f.a();
        jb4.f().i("Initialization marker file was created.");
    }

    public boolean r(tn tnVar, x57 x57Var) {
        if (m(tnVar.b, CommonUtils.k(this.a, "com.crashlytics.RequireBuildId", true))) {
            String df0Var = new df0(this.j).toString();
            try {
                this.g = new s61("crash_marker", this.k);
                this.f = new s61("initialization_marker", this.k);
                zg8 zg8Var = new zg8(df0Var, this.k, this.f647o);
                ma4 ma4Var = new ma4(this.k);
                this.i = new p61(this.a, this.f647o, this.j, this.c, this.k, this.g, tnVar, zg8Var, ma4Var, f57.g(this.a, this.j, this.k, tnVar, ma4Var, zg8Var, new rs4(1024, new eh6(10)), x57Var, this.d), this.p, this.m);
                boolean h = h();
                d();
                this.i.z(df0Var, Thread.getDefaultUncaughtExceptionHandler(), x57Var);
                if (h && CommonUtils.c(this.a)) {
                    jb4.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
                    k(x57Var);
                    return false;
                }
                jb4.f().b("Successfully configured exception handler.");
                return true;
            } catch (Exception e) {
                jb4.f().e("Crashlytics was not started due to an exception during initialization", e);
                this.i = null;
                return false;
            }
        }
        throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app's build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account.");
    }

    public Task s() {
        return this.i.Q();
    }

    public void t(Boolean bool) {
        this.c.g(bool);
    }

    public void u(String str, String str2) {
        this.i.R(str, str2);
    }

    public void v(Map map) {
        this.i.S(map);
    }

    public void w(String str) {
        this.i.T(str);
    }
}
