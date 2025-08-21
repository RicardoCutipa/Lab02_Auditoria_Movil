package o;

import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import o.pi1;
/* loaded from: classes2.dex */
public final class w61 implements t61 {
    public static final l15 c = new b();
    public final pi1 a;
    public final AtomicReference b = new AtomicReference(null);

    /* loaded from: classes2.dex */
    public static final class b implements l15 {
        public b() {
        }

        @Override // o.l15
        public File a() {
            return null;
        }

        @Override // o.l15
        public File b() {
            return null;
        }

        @Override // o.l15
        public File c() {
            return null;
        }

        @Override // o.l15
        public File d() {
            return null;
        }

        @Override // o.l15
        public File e() {
            return null;
        }

        @Override // o.l15
        public File f() {
            return null;
        }
    }

    public w61(pi1 pi1Var) {
        this.a = pi1Var;
        pi1Var.a(new pi1.a() { // from class: o.u61
            @Override // o.pi1.a
            public final void a(b76 b76Var) {
                w61.this.g(b76Var);
            }
        });
    }

    public static /* synthetic */ void h(String str, String str2, long j, vn7 vn7Var, b76 b76Var) {
        ((t61) b76Var.get()).d(str, str2, j, vn7Var);
    }

    @Override // o.t61
    public l15 a(String str) {
        t61 t61Var = (t61) this.b.get();
        if (t61Var == null) {
            return c;
        }
        return t61Var.a(str);
    }

    @Override // o.t61
    public boolean b() {
        t61 t61Var = (t61) this.b.get();
        if (t61Var != null && t61Var.b()) {
            return true;
        }
        return false;
    }

    @Override // o.t61
    public boolean c(String str) {
        t61 t61Var = (t61) this.b.get();
        if (t61Var != null && t61Var.c(str)) {
            return true;
        }
        return false;
    }

    @Override // o.t61
    public void d(final String str, final String str2, final long j, final vn7 vn7Var) {
        jb4 f = jb4.f();
        f.i("Deferring native open session: " + str);
        this.a.a(new pi1.a() { // from class: o.v61
            @Override // o.pi1.a
            public final void a(b76 b76Var) {
                w61.h(str, str2, j, vn7Var, b76Var);
            }
        });
    }

    public final /* synthetic */ void g(b76 b76Var) {
        jb4.f().b("Crashlytics native component now available.");
        this.b.set((t61) b76Var.get());
    }
}
