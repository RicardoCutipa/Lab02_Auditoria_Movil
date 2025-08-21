package o;

import java.io.File;
/* loaded from: classes2.dex */
public class ma4 {
    public static final b c = new b();
    public final zh2 a;
    public qh2 b;

    public ma4(zh2 zh2Var) {
        this.a = zh2Var;
        this.b = c;
    }

    public void a() {
        this.b.d();
    }

    public byte[] b() {
        return this.b.c();
    }

    public String c() {
        return this.b.b();
    }

    public final File d(String str) {
        return this.a.n(str, "userlog");
    }

    public final void e(String str) {
        this.b.a();
        this.b = c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    public void f(File file, int i) {
        this.b = new ab6(file, i);
    }

    public void g(long j, String str) {
        this.b.e(j, str);
    }

    public ma4(zh2 zh2Var, String str) {
        this(zh2Var);
        e(str);
    }

    /* loaded from: classes2.dex */
    public static final class b implements qh2 {
        public b() {
        }

        @Override // o.qh2
        public String b() {
            return null;
        }

        @Override // o.qh2
        public byte[] c() {
            return null;
        }

        @Override // o.qh2
        public void a() {
        }

        @Override // o.qh2
        public void d() {
        }

        @Override // o.qh2
        public void e(long j, String str) {
        }
    }
}
