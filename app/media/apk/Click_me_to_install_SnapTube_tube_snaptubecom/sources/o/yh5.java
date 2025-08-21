package o;
/* loaded from: classes5.dex */
public abstract class yh5 {
    public abstract ev a();

    public final boolean b(yh5 yh5Var) {
        ev a;
        ev a2 = a();
        if (a2 == null || (a = yh5Var.a()) == null || a2.g() >= a.g()) {
            return false;
        }
        return true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return ce1.a(this) + '@' + ce1.b(this);
    }
}
