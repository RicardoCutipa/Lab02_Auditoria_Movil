package o;

import java.util.Iterator;
import java.util.Map;
import o.qz0;
/* loaded from: classes5.dex */
public abstract class zh4 extends d0 {
    public final ux3 a;
    public final ux3 b;

    public /* synthetic */ zh4(ux3 ux3Var, ux3 ux3Var2, nf1 nf1Var) {
        this(ux3Var, ux3Var2);
    }

    @Override // o.ux3, o.t37, o.vk1
    public abstract j37 getDescriptor();

    public final ux3 m() {
        return this.a;
    }

    public final ux3 n() {
        return this.b;
    }

    @Override // o.d0
    /* renamed from: o */
    public final void g(qz0 qz0Var, Map map, int i, int i2) {
        cr3.f(qz0Var, "decoder");
        cr3.f(map, "builder");
        if (i2 >= 0) {
            np3 o2 = tb6.o(tb6.p(0, i2 * 2), 2);
            int d = o2.d();
            int e = o2.e();
            int f = o2.f();
            if ((f <= 0 || d > e) && (f >= 0 || e > d)) {
                return;
            }
            while (true) {
                h(qz0Var, i + d, map, false);
                if (d != e) {
                    d += f;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL".toString());
        }
    }

    @Override // o.d0
    /* renamed from: p */
    public final void h(qz0 qz0Var, int i, Map map, boolean z) {
        int i2;
        Object c;
        cr3.f(qz0Var, "decoder");
        cr3.f(map, "builder");
        Object c2 = qz0.a.c(qz0Var, getDescriptor(), i, this.a, null, 8, null);
        if (z) {
            i2 = qz0Var.k(getDescriptor());
            if (i2 != i + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i + ", returned index for value: " + i2).toString());
            }
        } else {
            i2 = i + 1;
        }
        int i3 = i2;
        if (map.containsKey(c2) && !(this.b.getDescriptor().d() instanceof r36)) {
            c = qz0Var.u(getDescriptor(), i3, this.b, kotlin.collections.d.h(map, c2));
        } else {
            c = qz0.a.c(qz0Var, getDescriptor(), i3, this.b, null, 8, null);
        }
        map.put(c2, c);
    }

    @Override // o.t37
    public void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        int e = e(obj);
        j37 descriptor = getDescriptor();
        sz0 E = g32Var.E(descriptor, e);
        Iterator d = d(obj);
        int i = 0;
        while (d.hasNext()) {
            Map.Entry entry = (Map.Entry) d.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            E.l(getDescriptor(), i, m(), key);
            i += 2;
            E.l(getDescriptor(), i2, n(), value);
        }
        E.c(descriptor);
    }

    public zh4(ux3 ux3Var, ux3 ux3Var2) {
        super(null);
        this.a = ux3Var;
        this.b = ux3Var2;
    }
}
