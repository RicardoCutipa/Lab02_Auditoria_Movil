package p1;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class q4 extends h3 {

    /* renamed from: a  reason: collision with root package name */
    public final v6 f3883a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f3884b;

    /* renamed from: c  reason: collision with root package name */
    public String f3885c;

    public q4(v6 v6Var) {
        a1.n.g(v6Var);
        this.f3883a = v6Var;
        this.f3885c = null;
    }

    @Override // p1.e3
    public final void B(long j6, String str, String str2, String str3) {
        F(new w4(this, str2, str3, str, j6));
    }

    @Override // p1.e3
    public final List<n7> C(String str, String str2, String str3) {
        G(str, true);
        try {
            return (List) this.f3883a.i().w(new s4(this, str, str2, str3, 1)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f3883a.k().f3767g.a(e, "Failed to get conditional user properties as");
            return Collections.emptyList();
        }
    }

    @Override // p1.e3
    public final void D(e7 e7Var) {
        J(e7Var);
        F(new p4(this, e7Var, 0));
    }

    public final void F(Runnable runnable) {
        boolean z5;
        j4 i6 = this.f3883a.i();
        i6.getClass();
        if (Thread.currentThread() == i6.f3652d) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            runnable.run();
        } else {
            this.f3883a.i().a(runnable);
        }
    }

    public final void G(String str, boolean z5) {
        boolean z6;
        boolean z7;
        if (!TextUtils.isEmpty(str)) {
            if (z5) {
                try {
                    if (this.f3884b == null) {
                        if (!"com.google.android.gms".equals(this.f3885c) && !e1.h.a(this.f3883a.f3994i.f3776a, Binder.getCallingUid()) && !x0.j.a(this.f3883a.f3994i.f3776a).b(Binder.getCallingUid())) {
                            z6 = false;
                            this.f3884b = Boolean.valueOf(z6);
                        }
                        z6 = true;
                        this.f3884b = Boolean.valueOf(z6);
                    }
                    if (this.f3884b.booleanValue()) {
                        return;
                    }
                } catch (SecurityException e) {
                    this.f3883a.k().f3767g.a(m3.x(str), "Measurement Service called with invalid calling package. appId");
                    throw e;
                }
            }
            if (this.f3885c == null) {
                Context context = this.f3883a.f3994i.f3776a;
                int callingUid = Binder.getCallingUid();
                boolean z8 = x0.i.f4650a;
                g1.b a6 = g1.c.a(context);
                a6.getClass();
                try {
                    ((AppOpsManager) a6.f1484a.getSystemService("appops")).checkPackage(callingUid, str);
                    z7 = true;
                } catch (SecurityException unused) {
                    z7 = false;
                }
                if (z7) {
                    this.f3885c = str;
                }
            }
            if (str.equals(this.f3885c)) {
                return;
            }
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
        this.f3883a.k().f3767g.b("Measurement Service called without app package");
        throw new SecurityException("Measurement Service called without app package");
    }

    public final void H(k kVar, String str, String str2) {
        a1.n.g(kVar);
        a1.n.d(str);
        G(str, true);
        F(new g4(this, kVar, str, 1));
    }

    public final void I(n7 n7Var) {
        a1.n.g(n7Var);
        a1.n.g(n7Var.f3831c);
        G(n7Var.f3829a, true);
        F(new r0.e(this, new n7(n7Var), 1));
    }

    public final void J(e7 e7Var) {
        a1.n.g(e7Var);
        G(e7Var.f3518a, false);
        this.f3883a.f3994i.o().Z(e7Var.f3519b, e7Var.f3534r, e7Var.f3538v);
    }

    @Override // p1.e3
    public final String h(e7 e7Var) {
        J(e7Var);
        v6 v6Var = this.f3883a;
        try {
            return (String) v6Var.f3994i.i().w(new x6(v6Var, e7Var)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            v6Var.f3994i.k().f3767g.c("Failed to get app instance id. appId", m3.x(e7Var.f3518a), e);
            return null;
        }
    }

    @Override // p1.e3
    public final void i(n7 n7Var, e7 e7Var) {
        a1.n.g(n7Var);
        a1.n.g(n7Var.f3831c);
        J(e7Var);
        n7 n7Var2 = new n7(n7Var);
        n7Var2.f3829a = e7Var.f3518a;
        F(new g4(this, n7Var2, e7Var, 3));
    }

    @Override // p1.e3
    public final List<y6> l(String str, String str2, String str3, boolean z5) {
        G(str, true);
        try {
            List<a7> list = (List) this.f3883a.i().w(new s4(this, str, str2, str3, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (a7 a7Var : list) {
                if (z5 || !c7.s0(a7Var.f3445c)) {
                    arrayList.add(new y6(a7Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f3883a.k().f3767g.c("Failed to get user properties as. appId", m3.x(str), e);
            return Collections.emptyList();
        }
    }

    @Override // p1.e3
    public final List<n7> n(String str, String str2, e7 e7Var) {
        J(e7Var);
        try {
            return (List) this.f3883a.i().w(new r4(this, e7Var, str, str2, 1)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.f3883a.k().f3767g.a(e, "Failed to get conditional user properties");
            return Collections.emptyList();
        }
    }

    @Override // p1.e3
    public final ArrayList p(e7 e7Var, boolean z5) {
        J(e7Var);
        try {
            List<a7> list = (List) this.f3883a.i().w(new v4(this, e7Var)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (a7 a7Var : list) {
                if (z5 || !c7.s0(a7Var.f3445c)) {
                    arrayList.add(new y6(a7Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f3883a.k().f3767g.c("Failed to get user properties. appId", m3.x(e7Var.f3518a), e);
            return null;
        }
    }

    @Override // p1.e3
    public final void r(e7 e7Var) {
        G(e7Var.f3518a, false);
        F(new p4(this, e7Var, 1));
    }

    @Override // p1.e3
    public final void v(e7 e7Var) {
        J(e7Var);
        F(new p4(this, e7Var, 2));
    }

    @Override // p1.e3
    public final void w(y6 y6Var, e7 e7Var) {
        a1.n.g(y6Var);
        J(e7Var);
        F(new g4(this, y6Var, e7Var, 2));
    }

    @Override // p1.e3
    public final void x(k kVar, e7 e7Var) {
        a1.n.g(kVar);
        J(e7Var);
        F(new t4(this, kVar, e7Var, 0));
    }

    @Override // p1.e3
    public final List<y6> y(String str, String str2, boolean z5, e7 e7Var) {
        J(e7Var);
        try {
            List<a7> list = (List) this.f3883a.i().w(new r4(this, e7Var, str, str2, 0)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (a7 a7Var : list) {
                if (z5 || !c7.s0(a7Var.f3445c)) {
                    arrayList.add(new y6(a7Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.f3883a.k().f3767g.c("Failed to query user properties. appId", m3.x(e7Var.f3518a), e);
            return Collections.emptyList();
        }
    }

    @Override // p1.e3
    public final byte[] z(k kVar, String str) {
        a1.n.d(str);
        a1.n.g(kVar);
        G(str, true);
        this.f3883a.k().f3774n.a(this.f3883a.f3994i.p().w(kVar.f3670a), "Log and bundle. event");
        this.f3883a.f3994i.f3788n.getClass();
        long nanoTime = System.nanoTime() / 1000000;
        j4 i6 = this.f3883a.i();
        u4 u4Var = new u4(this, kVar, str);
        i6.s();
        k4<?> k4Var = new k4<>(i6, (Callable) u4Var, true);
        if (Thread.currentThread() == i6.f3652d) {
            k4Var.run();
        } else {
            i6.x(k4Var);
        }
        try {
            byte[] bArr = (byte[]) k4Var.get();
            if (bArr == null) {
                this.f3883a.k().f3767g.a(m3.x(str), "Log and bundle returned null. appId");
                bArr = new byte[0];
            }
            this.f3883a.f3994i.f3788n.getClass();
            this.f3883a.k().f3774n.d("Log and bundle processed. event, size, time_ms", this.f3883a.f3994i.p().w(kVar.f3670a), Integer.valueOf(bArr.length), Long.valueOf((System.nanoTime() / 1000000) - nanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.f3883a.k().f3767g.d("Failed to log and bundle. appId, event, error", m3.x(str), this.f3883a.f3994i.p().w(kVar.f3670a), e);
            return null;
        }
    }
}
