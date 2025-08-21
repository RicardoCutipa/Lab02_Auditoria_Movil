package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.remote.c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import o.b76;
import o.ej8;
import o.ex2;
import o.f81;
import o.fx2;
import o.j14;
import o.j58;
import o.ji3;
import o.jn7;
import o.lk2;
import o.mb6;
import o.rj2;
/* loaded from: classes2.dex */
public class a implements lk2 {
    public static final Object m = new Object();
    public static final ThreadFactory n = new ThreadFactoryC0267a();
    public final rj2 a;
    public final c b;
    public final PersistedInstallation c;
    public final ej8 d;
    public final j14 e;
    public final mb6 f;
    public final Object g;
    public final ExecutorService h;
    public final ExecutorService i;
    public String j;
    public Set k;
    public final List l;

    /* renamed from: com.google.firebase.installations.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class ThreadFactoryC0267a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.a.getAndIncrement())));
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public a(final rj2 rj2Var, b76 b76Var) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n), rj2Var, new c(rj2Var.j(), b76Var), new PersistedInstallation(rj2Var), ej8.c(), new j14(new b76() { // from class: o.ik2
            @Override // o.b76
            public final Object get() {
                ji3 y;
                y = com.google.firebase.installations.a.y(rj2.this);
                return y;
            }
        }), new mb6());
    }

    public static a p() {
        return q(rj2.k());
    }

    public static a q(rj2 rj2Var) {
        boolean z;
        if (rj2Var != null) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "Null is not a valid value of FirebaseApp.");
        return (a) rj2Var.i(lk2.class);
    }

    public static /* synthetic */ ji3 y(rj2 rj2Var) {
        return new ji3(rj2Var);
    }

    public final String A(com.google.firebase.installations.local.b bVar) {
        if ((!this.a.l().equals("CHIME_ANDROID_SDK") && !this.a.t()) || !bVar.m()) {
            return this.f.a();
        }
        String f = o().f();
        if (TextUtils.isEmpty(f)) {
            return this.f.a();
        }
        return f;
    }

    public final com.google.firebase.installations.local.b B(com.google.firebase.installations.local.b bVar) {
        String str;
        if (bVar.d() != null && bVar.d().length() == 11) {
            str = o().i();
        } else {
            str = null;
        }
        InstallationResponse d = this.b.d(l(), bVar.d(), t(), m(), str);
        int i = b.a[d.e().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return bVar.q("BAD CONFIG");
            }
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        return bVar.s(d.c(), d.d(), this.d.b(), d.b().c(), d.b().d());
    }

    public final void C(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator it2 = this.l.iterator();
                while (it2.hasNext()) {
                    if (((jn7) it2.next()).a(exc)) {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void D(com.google.firebase.installations.local.b bVar) {
        synchronized (this.g) {
            try {
                Iterator it2 = this.l.iterator();
                while (it2.hasNext()) {
                    if (((jn7) it2.next()).b(bVar)) {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void E(String str) {
        this.j = str;
    }

    public final synchronized void F(com.google.firebase.installations.local.b bVar, com.google.firebase.installations.local.b bVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(bVar.d(), bVar2.d())) {
            Iterator it2 = this.k.iterator();
            if (it2.hasNext()) {
                j58.a(it2.next());
                bVar2.d();
                throw null;
            }
        }
    }

    @Override // o.lk2
    public Task a(final boolean z) {
        z();
        Task f = f();
        this.h.execute(new Runnable() { // from class: o.kk2
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.a.this.x(z);
            }
        });
        return f;
    }

    public final Task f() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h(new ex2(this.d, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public final Task g() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        h(new fx2(taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    @Override // o.lk2
    public Task getId() {
        z();
        String n2 = n();
        if (n2 != null) {
            return Tasks.forResult(n2);
        }
        Task g = g();
        this.h.execute(new Runnable() { // from class: o.hk2
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.a.this.w();
            }
        });
        return g;
    }

    public final void h(jn7 jn7Var) {
        synchronized (this.g) {
            this.l.add(jn7Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(boolean r3) {
        /*
            r2 = this;
            com.google.firebase.installations.local.b r0 = r2.r()
            boolean r1 = r0.i()     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L1d
            if (r1 != 0) goto L24
            boolean r1 = r0.l()     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L1d
            if (r1 == 0) goto L11
            goto L24
        L11:
            if (r3 != 0) goto L1f
            o.ej8 r3 = r2.d     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L1d
            boolean r3 = r3.f(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L1d
            if (r3 == 0) goto L1c
            goto L1f
        L1c:
            return
        L1d:
            r3 = move-exception
            goto L61
        L1f:
            com.google.firebase.installations.local.b r3 = r2.k(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L1d
            goto L28
        L24:
            com.google.firebase.installations.local.b r3 = r2.B(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L1d
        L28:
            r2.u(r3)
            r2.F(r0, r3)
            boolean r0 = r3.k()
            if (r0 == 0) goto L3b
            java.lang.String r0 = r3.d()
            r2.E(r0)
        L3b:
            boolean r0 = r3.i()
            if (r0 == 0) goto L4c
            com.google.firebase.installations.FirebaseInstallationsException r3 = new com.google.firebase.installations.FirebaseInstallationsException
            com.google.firebase.installations.FirebaseInstallationsException$Status r0 = com.google.firebase.installations.FirebaseInstallationsException.Status.BAD_CONFIG
            r3.<init>(r0)
            r2.C(r3)
            goto L60
        L4c:
            boolean r0 = r3.j()
            if (r0 == 0) goto L5d
            java.io.IOException r3 = new java.io.IOException
            java.lang.String r0 = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."
            r3.<init>(r0)
            r2.C(r3)
            goto L60
        L5d:
            r2.D(r3)
        L60:
            return
        L61:
            r2.C(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.a.v(boolean):void");
    }

    /* renamed from: j */
    public final void x(final boolean z) {
        com.google.firebase.installations.local.b s = s();
        if (z) {
            s = s.p();
        }
        D(s);
        this.i.execute(new Runnable() { // from class: o.jk2
            @Override // java.lang.Runnable
            public final void run() {
                com.google.firebase.installations.a.this.v(z);
            }
        });
    }

    public final com.google.firebase.installations.local.b k(com.google.firebase.installations.local.b bVar) {
        TokenResult e = this.b.e(l(), bVar.d(), t(), bVar.f());
        int i = b.b[e.b().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    E(null);
                    return bVar.r();
                }
                throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
            }
            return bVar.q("BAD CONFIG");
        }
        return bVar.o(e.c(), e.d(), this.d.b());
    }

    public String l() {
        return this.a.m().b();
    }

    public String m() {
        return this.a.m().c();
    }

    public final synchronized String n() {
        return this.j;
    }

    public final ji3 o() {
        return (ji3) this.e.get();
    }

    public final com.google.firebase.installations.local.b r() {
        com.google.firebase.installations.local.b d;
        synchronized (m) {
            try {
                f81 a = f81.a(this.a.j(), "generatefid.lock");
                d = this.c.d();
                if (a != null) {
                    a.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public final com.google.firebase.installations.local.b s() {
        com.google.firebase.installations.local.b d;
        synchronized (m) {
            try {
                f81 a = f81.a(this.a.j(), "generatefid.lock");
                d = this.c.d();
                if (d.j()) {
                    d = this.c.b(d.t(A(d)));
                }
                if (a != null) {
                    a.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    public String t() {
        return this.a.m().e();
    }

    public final void u(com.google.firebase.installations.local.b bVar) {
        synchronized (m) {
            try {
                f81 a = f81.a(this.a.j(), "generatefid.lock");
                this.c.b(bVar);
                if (a != null) {
                    a.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void w() {
        x(false);
    }

    public final void z() {
        Preconditions.checkNotEmpty(m(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(t(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkNotEmpty(l(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(ej8.h(m()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.checkArgument(ej8.g(l()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public a(ExecutorService executorService, rj2 rj2Var, c cVar, PersistedInstallation persistedInstallation, ej8 ej8Var, j14 j14Var, mb6 mb6Var) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = rj2Var;
        this.b = cVar;
        this.c = persistedInstallation;
        this.d = ej8Var;
        this.e = j14Var;
        this.f = mb6Var;
        this.h = executorService;
        this.i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), n);
    }
}
