package o;

import androidx.fragment.app.FragmentTransaction;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
import o.zg8;
/* loaded from: classes2.dex */
public class zg8 {
    public final pr4 a;
    public final n61 b;
    public final String c;
    public final a d = new a(false);
    public final a e = new a(true);
    public final AtomicMarkableReference f = new AtomicMarkableReference(null, false);

    /* loaded from: classes2.dex */
    public class a {
        public final AtomicMarkableReference a;
        public final AtomicReference b = new AtomicReference(null);
        public final boolean c;

        public a(boolean z) {
            int i;
            this.c = z;
            if (z) {
                i = FragmentTransaction.TRANSIT_EXIT_MASK;
            } else {
                i = 1024;
            }
            this.a = new AtomicMarkableReference(new sy3(64, i), false);
        }

        public Map b() {
            return ((sy3) this.a.getReference()).a();
        }

        public final /* synthetic */ Void c() {
            this.b.set(null);
            e();
            return null;
        }

        public final void d() {
            Callable callable = new Callable() { // from class: o.yg8
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Void c;
                    c = zg8.a.this.c();
                    return c;
                }
            };
            if (f24.a(this.b, null, callable)) {
                zg8.this.b.h(callable);
            }
        }

        public final void e() {
            Map map;
            synchronized (this) {
                try {
                    if (this.a.isMarked()) {
                        map = ((sy3) this.a.getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = this.a;
                        atomicMarkableReference.set((sy3) atomicMarkableReference.getReference(), false);
                    } else {
                        map = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (map != null) {
                zg8.this.a.k(zg8.this.c, map, this.c);
            }
        }

        public boolean f(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((sy3) this.a.getReference()).d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.a;
                    atomicMarkableReference.set((sy3) atomicMarkableReference.getReference(), true);
                    d();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void g(Map map) {
            synchronized (this) {
                ((sy3) this.a.getReference()).e(map);
                AtomicMarkableReference atomicMarkableReference = this.a;
                atomicMarkableReference.set((sy3) atomicMarkableReference.getReference(), true);
            }
            d();
        }
    }

    public zg8(String str, zh2 zh2Var, n61 n61Var) {
        this.c = str;
        this.a = new pr4(zh2Var);
        this.b = n61Var;
    }

    public static zg8 i(String str, zh2 zh2Var, n61 n61Var) {
        pr4 pr4Var = new pr4(zh2Var);
        zg8 zg8Var = new zg8(str, zh2Var, n61Var);
        ((sy3) zg8Var.d.a.getReference()).e(pr4Var.g(str, false));
        ((sy3) zg8Var.e.a.getReference()).e(pr4Var.g(str, true));
        zg8Var.f.set(pr4Var.h(str), false);
        return zg8Var;
    }

    public static String j(String str, zh2 zh2Var) {
        return new pr4(zh2Var).h(str);
    }

    public Map e() {
        return this.d.b();
    }

    public Map f() {
        return this.e.b();
    }

    public String g() {
        return (String) this.f.getReference();
    }

    public final /* synthetic */ Object h() {
        k();
        return null;
    }

    public final void k() {
        boolean z;
        String str;
        synchronized (this.f) {
            try {
                z = false;
                if (this.f.isMarked()) {
                    str = g();
                    this.f.set(str, false);
                    z = true;
                } else {
                    str = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.a.l(this.c, str);
        }
    }

    public boolean l(String str, String str2) {
        return this.d.f(str, str2);
    }

    public void m(Map map) {
        this.d.g(map);
    }

    public void n(String str) {
        String c = sy3.c(str, 1024);
        synchronized (this.f) {
            try {
                if (CommonUtils.A(c, (String) this.f.getReference())) {
                    return;
                }
                this.f.set(c, true);
                this.b.h(new Callable() { // from class: o.xg8
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Object h;
                        h = zg8.this.h();
                        return h;
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
