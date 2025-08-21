package o;

import kotlinx.serialization.SerializationException;
import o.qz0;
/* loaded from: classes5.dex */
public abstract class ny3 implements ux3 {
    public final ux3 a;
    public final ux3 b;

    public /* synthetic */ ny3(ux3 ux3Var, ux3 ux3Var2, nf1 nf1Var) {
        this(ux3Var, ux3Var2);
    }

    public abstract Object a(Object obj);

    public abstract Object b(Object obj);

    public abstract Object c(Object obj, Object obj2);

    @Override // o.vk1
    public Object deserialize(le1 le1Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        cr3.f(le1Var, "decoder");
        qz0 b = le1Var.b(getDescriptor());
        if (!b.n()) {
            obj = ba8.a;
            obj2 = ba8.a;
            Object obj5 = obj2;
            while (true) {
                int k = b.k(getDescriptor());
                if (k != -1) {
                    if (k != 0) {
                        if (k == 1) {
                            obj5 = qz0.a.c(b, getDescriptor(), 1, this.b, null, 8, null);
                        } else {
                            throw new SerializationException("Invalid index: " + k);
                        }
                    } else {
                        obj = qz0.a.c(b, getDescriptor(), 0, this.a, null, 8, null);
                    }
                } else {
                    b.c(getDescriptor());
                    obj3 = ba8.a;
                    if (obj != obj3) {
                        obj4 = ba8.a;
                        if (obj5 != obj4) {
                            return c(obj, obj5);
                        }
                        throw new SerializationException("Element 'value' is missing");
                    }
                    throw new SerializationException("Element 'key' is missing");
                }
            }
        } else {
            return c(qz0.a.c(b, getDescriptor(), 0, this.a, null, 8, null), qz0.a.c(b, getDescriptor(), 1, this.b, null, 8, null));
        }
    }

    @Override // o.t37
    public void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        sz0 b = g32Var.b(getDescriptor());
        b.l(getDescriptor(), 0, this.a, a(obj));
        b.l(getDescriptor(), 1, this.b, b(obj));
        b.c(getDescriptor());
    }

    public ny3(ux3 ux3Var, ux3 ux3Var2) {
        this.a = ux3Var;
        this.b = ux3Var2;
    }
}
