package o;
/* loaded from: classes.dex */
public abstract class g88 implements Cloneable {
    public f88 a = d55.c();

    /* renamed from: a */
    public final g88 clone() {
        try {
            return (g88) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final f88 b() {
        return this.a;
    }

    public final g88 e(f88 f88Var) {
        this.a = (f88) w16.d(f88Var);
        return c();
    }

    public boolean equals(Object obj) {
        if (obj instanceof g88) {
            return oi8.d(this.a, ((g88) obj).a);
        }
        return false;
    }

    public int hashCode() {
        f88 f88Var = this.a;
        if (f88Var != null) {
            return f88Var.hashCode();
        }
        return 0;
    }

    public final g88 c() {
        return this;
    }
}
