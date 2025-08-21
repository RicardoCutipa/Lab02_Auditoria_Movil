package o;
/* loaded from: classes5.dex */
public abstract class o36 {
    public static /* synthetic */ void c(o36 o36Var, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = o36Var.d() + 1;
            }
            o36Var.b(i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: ensureCapacity");
    }

    public abstract Object a();

    public abstract void b(int i);

    public abstract int d();
}
