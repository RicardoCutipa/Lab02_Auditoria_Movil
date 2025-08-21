package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public abstract class d0 implements ux3 {
    public /* synthetic */ d0(nf1 nf1Var) {
        this();
    }

    public static /* synthetic */ void i(d0 d0Var, qz0 qz0Var, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 8) != 0) {
                z = true;
            }
            d0Var.h(qz0Var, i, obj, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
    }

    public abstract Object a();

    public abstract int b(Object obj);

    public abstract void c(Object obj, int i);

    public abstract Iterator d(Object obj);

    @Override // o.vk1
    public Object deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return f(le1Var, null);
    }

    public abstract int e(Object obj);

    public final Object f(le1 le1Var, Object obj) {
        Object a;
        cr3.f(le1Var, "decoder");
        if (obj == null || (a = k(obj)) == null) {
            a = a();
        }
        int b = b(a);
        qz0 b2 = le1Var.b(getDescriptor());
        if (!b2.n()) {
            while (true) {
                int k = b2.k(getDescriptor());
                if (k == -1) {
                    break;
                }
                i(this, b2, b + k, a, false, 8, null);
            }
        } else {
            g(b2, a, b, j(b2, a));
        }
        b2.c(getDescriptor());
        return l(a);
    }

    public abstract void g(qz0 qz0Var, Object obj, int i, int i2);

    public abstract void h(qz0 qz0Var, int i, Object obj, boolean z);

    public final int j(qz0 qz0Var, Object obj) {
        int q = qz0Var.q(getDescriptor());
        c(obj, q);
        return q;
    }

    public abstract Object k(Object obj);

    public abstract Object l(Object obj);

    public d0() {
    }
}
