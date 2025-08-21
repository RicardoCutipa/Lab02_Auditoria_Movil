package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public class x3 {

    /* renamed from: a  reason: collision with root package name */
    public volatile n4 f3155a;

    /* renamed from: b  reason: collision with root package name */
    public volatile o2 f3156b;

    static {
        v2.a();
    }

    public final int a() {
        if (this.f3156b != null) {
            return this.f3156b.n();
        }
        if (this.f3155a != null) {
            return this.f3155a.d();
        }
        return 0;
    }

    public final n4 b(n4 n4Var) {
        if (this.f3155a == null) {
            synchronized (this) {
                if (this.f3155a == null) {
                    try {
                        this.f3155a = n4Var;
                        this.f3156b = o2.f2978b;
                    } catch (p3 unused) {
                        this.f3155a = n4Var;
                        this.f3156b = o2.f2978b;
                    }
                }
            }
        }
        return this.f3155a;
    }

    public final o2 c() {
        if (this.f3156b != null) {
            return this.f3156b;
        }
        synchronized (this) {
            if (this.f3156b != null) {
                return this.f3156b;
            }
            if (this.f3155a == null) {
                this.f3156b = o2.f2978b;
            } else {
                this.f3156b = this.f3155a.f();
            }
            return this.f3156b;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) obj;
        n4 n4Var = this.f3155a;
        n4 n4Var2 = x3Var.f3155a;
        if (n4Var == null && n4Var2 == null) {
            return c().equals(x3Var.c());
        }
        if (n4Var != null && n4Var2 != null) {
            return n4Var.equals(n4Var2);
        }
        if (n4Var != null) {
            return n4Var.equals(x3Var.b(n4Var.c()));
        }
        return b(n4Var2.c()).equals(n4Var2);
    }

    public int hashCode() {
        return 1;
    }
}
