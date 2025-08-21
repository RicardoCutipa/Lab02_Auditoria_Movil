package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import o.c91;
import o.hi3;
import o.i73;
import o.jb4;
import o.jl1;
import o.lc1;
import o.lk2;
import o.pi1;
import o.q62;
import o.qg;
import o.r61;
import o.rj2;
import o.tn;
import o.w61;
import o.zh2;
/* loaded from: classes2.dex */
public class FirebaseCrashlytics {
    public final r61 a;

    /* loaded from: classes2.dex */
    public class a implements Continuation {
        @Override // com.google.android.gms.tasks.Continuation
        public Object then(Task task) {
            if (!task.isSuccessful()) {
                jb4.f().e("Error fetching settings.", task.getException());
                return null;
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Callable {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ r61 b;
        public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.a c;

        public b(boolean z, r61 r61Var, com.google.firebase.crashlytics.internal.settings.a aVar) {
            this.a = z;
            this.b = r61Var;
            this.c = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            if (this.a) {
                this.b.j(this.c);
                return null;
            }
            return null;
        }
    }

    public FirebaseCrashlytics(r61 r61Var) {
        this.a = r61Var;
    }

    public static FirebaseCrashlytics a(rj2 rj2Var, lk2 lk2Var, pi1 pi1Var, pi1 pi1Var2) {
        Context j = rj2Var.j();
        String packageName = j.getPackageName();
        jb4 f = jb4.f();
        f.g("Initializing Firebase Crashlytics " + r61.l() + " for " + packageName);
        zh2 zh2Var = new zh2(j);
        lc1 lc1Var = new lc1(rj2Var);
        hi3 hi3Var = new hi3(j, packageName, lk2Var, lc1Var);
        w61 w61Var = new w61(pi1Var);
        qg qgVar = new qg(pi1Var2);
        r61 r61Var = new r61(rj2Var, hi3Var, w61Var, lc1Var, qgVar.e(), qgVar.d(), zh2Var, q62.c("Crashlytics Exception Handler"));
        String c = rj2Var.m().c();
        String n = CommonUtils.n(j);
        jb4 f2 = jb4.f();
        f2.b("Mapping file ID is: " + n);
        try {
            tn a2 = tn.a(j, hi3Var, c, n, new jl1(j));
            jb4 f3 = jb4.f();
            f3.i("Installer package name is: " + a2.c);
            ExecutorService c2 = q62.c("com.google.firebase.crashlytics.startup");
            com.google.firebase.crashlytics.internal.settings.a l = com.google.firebase.crashlytics.internal.settings.a.l(j, c, hi3Var, new i73(), a2.e, a2.f, zh2Var, lc1Var);
            l.p(c2).continueWith(c2, new a());
            Tasks.call(c2, new b(r61Var.r(a2, l), r61Var, l));
            return new FirebaseCrashlytics(r61Var);
        } catch (PackageManager.NameNotFoundException e) {
            jb4.f().e("Error retrieving app package info.", e);
            return null;
        }
    }

    @NonNull
    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) rj2.k().i(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    @NonNull
    public Task<Boolean> checkForUnsentReports() {
        return this.a.e();
    }

    public void deleteUnsentReports() {
        this.a.f();
    }

    public boolean didCrashOnPreviousExecution() {
        return this.a.g();
    }

    public void log(@NonNull String str) {
        this.a.n(str);
    }

    public void recordException(@NonNull Throwable th) {
        if (th == null) {
            jb4.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.a.o(th);
        }
    }

    public void sendUnsentReports() {
        this.a.s();
    }

    public void setCrashlyticsCollectionEnabled(boolean z) {
        this.a.t(Boolean.valueOf(z));
    }

    public void setCustomKey(@NonNull String str, boolean z) {
        this.a.u(str, Boolean.toString(z));
    }

    public void setCustomKeys(@NonNull c91 c91Var) {
        this.a.v(c91Var.a);
    }

    public void setUserId(@NonNull String str) {
        this.a.w(str);
    }

    public void setCrashlyticsCollectionEnabled(@Nullable Boolean bool) {
        this.a.t(bool);
    }

    public void setCustomKey(@NonNull String str, double d) {
        this.a.u(str, Double.toString(d));
    }

    public void setCustomKey(@NonNull String str, float f) {
        this.a.u(str, Float.toString(f));
    }

    public void setCustomKey(@NonNull String str, int i) {
        this.a.u(str, Integer.toString(i));
    }

    public void setCustomKey(@NonNull String str, long j) {
        this.a.u(str, Long.toString(j));
    }

    public void setCustomKey(@NonNull String str, @NonNull String str2) {
        this.a.u(str, str2);
    }
}
