package o;
/* loaded from: classes5.dex */
public abstract class ix7 {
    public final String a;
    public final boolean b;
    public ty7 c;
    public long d;

    public ix7(String str, boolean z) {
        cr3.f(str, "name");
        this.a = str;
        this.b = z;
        this.d = -1L;
    }

    public final boolean a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.d;
    }

    public final ty7 d() {
        return this.c;
    }

    public final void e(ty7 ty7Var) {
        cr3.f(ty7Var, "queue");
        ty7 ty7Var2 = this.c;
        if (ty7Var2 == ty7Var) {
            return;
        }
        if (ty7Var2 == null) {
            this.c = ty7Var;
            return;
        }
        throw new IllegalStateException("task is in multiple queues".toString());
    }

    public abstract long f();

    public final void g(long j) {
        this.d = j;
    }

    public String toString() {
        return this.a;
    }

    public /* synthetic */ ix7(String str, boolean z, int i, nf1 nf1Var) {
        this(str, (i & 2) != 0 ? true : z);
    }
}
