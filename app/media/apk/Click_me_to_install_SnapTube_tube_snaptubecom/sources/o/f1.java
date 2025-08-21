package o;

import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.serialization.SerializationException;
import o.qz0;
/* loaded from: classes5.dex */
public abstract class f1 implements ux3 {
    public final Object b(qz0 qz0Var) {
        return qz0.a.c(qz0Var, getDescriptor(), 1, zz5.a(this, qz0Var, qz0Var.p(getDescriptor(), 0)), null, 8, null);
    }

    public vk1 c(qz0 qz0Var, String str) {
        cr3.f(qz0Var, "decoder");
        return qz0Var.a().d(e(), str);
    }

    public t37 d(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        cr3.f(obj, "value");
        return g32Var.a().e(e(), obj);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.String] */
    @Override // o.vk1
    public final Object deserialize(le1 le1Var) {
        Object obj;
        cr3.f(le1Var, "decoder");
        j37 descriptor = getDescriptor();
        qz0 b = le1Var.b(descriptor);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (b.n()) {
            obj = b(b);
        } else {
            obj = null;
            while (true) {
                int k = b.k(getDescriptor());
                if (k != -1) {
                    if (k != 0) {
                        if (k != 1) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Invalid index in polymorphic deserialization of ");
                            String str = (String) ref$ObjectRef.element;
                            if (str == null) {
                                str = "unknown class";
                            }
                            sb.append(str);
                            sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                            sb.append(k);
                            throw new SerializationException(sb.toString());
                        }
                        T t = ref$ObjectRef.element;
                        if (t != 0) {
                            ref$ObjectRef.element = t;
                            obj = qz0.a.c(b, getDescriptor(), k, zz5.a(this, b, (String) t), null, 8, null);
                        } else {
                            throw new IllegalArgumentException("Cannot read polymorphic value before its type token".toString());
                        }
                    } else {
                        ref$ObjectRef.element = b.p(getDescriptor(), k);
                    }
                } else if (obj != null) {
                    cr3.d(obj, "null cannot be cast to non-null type T of kotlinx.serialization.internal.AbstractPolymorphicSerializer.deserialize$lambda$3");
                } else {
                    throw new IllegalArgumentException(("Polymorphic value has not been read for class " + ((String) ref$ObjectRef.element)).toString());
                }
            }
        }
        b.c(descriptor);
        return obj;
    }

    public abstract ex3 e();

    @Override // o.t37
    public final void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        cr3.f(obj, "value");
        t37 b = zz5.b(this, g32Var, obj);
        j37 descriptor = getDescriptor();
        sz0 b2 = g32Var.b(descriptor);
        b2.p(getDescriptor(), 0, b.getDescriptor().i());
        j37 descriptor2 = getDescriptor();
        cr3.d(b, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
        b2.l(descriptor2, 1, b, obj);
        b2.c(descriptor);
    }
}
