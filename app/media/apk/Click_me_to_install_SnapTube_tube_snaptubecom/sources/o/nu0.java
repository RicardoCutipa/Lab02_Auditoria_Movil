package o;

import java.util.Iterator;
import o.qz0;
/* loaded from: classes5.dex */
public abstract class nu0 extends d0 {
    public final ux3 a;

    public /* synthetic */ nu0(ux3 ux3Var, nf1 nf1Var) {
        this(ux3Var);
    }

    @Override // o.d0
    public final void g(qz0 qz0Var, Object obj, int i, int i2) {
        cr3.f(qz0Var, "decoder");
        if (i2 >= 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                h(qz0Var, i + i3, obj, false);
            }
            return;
        }
        throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
    }

    @Override // o.ux3, o.t37, o.vk1
    public abstract j37 getDescriptor();

    @Override // o.d0
    public void h(qz0 qz0Var, int i, Object obj, boolean z) {
        cr3.f(qz0Var, "decoder");
        n(obj, i, qz0.a.c(qz0Var, getDescriptor(), i, this.a, null, 8, null));
    }

    public abstract void n(Object obj, int i, Object obj2);

    @Override // o.t37
    public void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        int e = e(obj);
        j37 descriptor = getDescriptor();
        sz0 E = g32Var.E(descriptor, e);
        Iterator d = d(obj);
        for (int i = 0; i < e; i++) {
            E.l(getDescriptor(), i, this.a, d.next());
        }
        E.c(descriptor);
    }

    public nu0(ux3 ux3Var) {
        super(null);
        this.a = ux3Var;
    }
}
