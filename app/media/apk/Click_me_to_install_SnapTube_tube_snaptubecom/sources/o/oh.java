package o;

import java.util.Locale;
/* loaded from: classes2.dex */
public class oh {
    public static volatile oh c;
    public final cb4 a;
    public boolean b;

    public oh(cb4 cb4Var) {
        this.b = false;
        this.a = cb4Var == null ? cb4.c() : cb4Var;
    }

    public static oh e() {
        if (c == null) {
            synchronized (oh.class) {
                try {
                    if (c == null) {
                        c = new oh();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public void a(String str) {
        if (this.b) {
            this.a.a(str);
        }
    }

    public void b(String str, Object... objArr) {
        if (this.b) {
            this.a.a(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void c(String str) {
        if (this.b) {
            this.a.b(str);
        }
    }

    public void d(String str, Object... objArr) {
        if (this.b) {
            this.a.b(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public void f(String str) {
        if (this.b) {
            this.a.d(str);
        }
    }

    public void g(String str, Object... objArr) {
        if (this.b) {
            this.a.d(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public boolean h() {
        return this.b;
    }

    public void i(boolean z) {
        this.b = z;
    }

    public void j(String str) {
        if (this.b) {
            this.a.e(str);
        }
    }

    public void k(String str, Object... objArr) {
        if (this.b) {
            this.a.e(String.format(Locale.ENGLISH, str, objArr));
        }
    }

    public oh() {
        this(null);
    }
}
