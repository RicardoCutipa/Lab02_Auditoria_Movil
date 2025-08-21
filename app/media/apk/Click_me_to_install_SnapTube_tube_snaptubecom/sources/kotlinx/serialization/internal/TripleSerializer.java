package kotlinx.serialization.internal;

import kotlin.Triple;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.ba8;
import o.cr3;
import o.dd8;
import o.g32;
import o.gp0;
import o.j37;
import o.le1;
import o.qz0;
import o.sz0;
import o.ux3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class TripleSerializer implements ux3 {
    public final ux3 a;
    public final ux3 b;
    public final ux3 c;
    public final j37 d;

    public TripleSerializer(ux3 ux3Var, ux3 ux3Var2, ux3 ux3Var3) {
        cr3.f(ux3Var, "aSerializer");
        cr3.f(ux3Var2, "bSerializer");
        cr3.f(ux3Var3, "cSerializer");
        this.a = ux3Var;
        this.b = ux3Var2;
        this.c = ux3Var3;
        this.d = SerialDescriptorsKt.b("kotlin.Triple", new j37[0], new vu2() { // from class: kotlinx.serialization.internal.TripleSerializer$descriptor$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((gp0) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull gp0 gp0Var) {
                ux3 ux3Var4;
                ux3 ux3Var5;
                ux3 ux3Var6;
                cr3.f(gp0Var, "$this$buildClassSerialDescriptor");
                ux3Var4 = TripleSerializer.this.a;
                gp0.b(gp0Var, "first", ux3Var4.getDescriptor(), null, false, 12, null);
                ux3Var5 = TripleSerializer.this.b;
                gp0.b(gp0Var, "second", ux3Var5.getDescriptor(), null, false, 12, null);
                ux3Var6 = TripleSerializer.this.c;
                gp0.b(gp0Var, "third", ux3Var6.getDescriptor(), null, false, 12, null);
            }
        });
    }

    public final Triple d(qz0 qz0Var) {
        Object c = qz0.a.c(qz0Var, getDescriptor(), 0, this.a, null, 8, null);
        Object c2 = qz0.a.c(qz0Var, getDescriptor(), 1, this.b, null, 8, null);
        Object c3 = qz0.a.c(qz0Var, getDescriptor(), 2, this.c, null, 8, null);
        qz0Var.c(getDescriptor());
        return new Triple(c, c2, c3);
    }

    public final Triple e(qz0 qz0Var) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        obj = ba8.a;
        obj2 = ba8.a;
        obj3 = ba8.a;
        while (true) {
            int k = qz0Var.k(getDescriptor());
            if (k != -1) {
                if (k != 0) {
                    if (k != 1) {
                        if (k == 2) {
                            obj3 = qz0.a.c(qz0Var, getDescriptor(), 2, this.c, null, 8, null);
                        } else {
                            throw new SerializationException("Unexpected index " + k);
                        }
                    } else {
                        obj2 = qz0.a.c(qz0Var, getDescriptor(), 1, this.b, null, 8, null);
                    }
                } else {
                    obj = qz0.a.c(qz0Var, getDescriptor(), 0, this.a, null, 8, null);
                }
            } else {
                qz0Var.c(getDescriptor());
                obj4 = ba8.a;
                if (obj != obj4) {
                    obj5 = ba8.a;
                    if (obj2 != obj5) {
                        obj6 = ba8.a;
                        if (obj3 != obj6) {
                            return new Triple(obj, obj2, obj3);
                        }
                        throw new SerializationException("Element 'third' is missing");
                    }
                    throw new SerializationException("Element 'second' is missing");
                }
                throw new SerializationException("Element 'first' is missing");
            }
        }
    }

    @Override // o.vk1
    /* renamed from: f */
    public Triple deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        qz0 b = le1Var.b(getDescriptor());
        if (b.n()) {
            return d(b);
        }
        return e(b);
    }

    @Override // o.t37
    /* renamed from: g */
    public void serialize(g32 g32Var, Triple triple) {
        cr3.f(g32Var, "encoder");
        cr3.f(triple, "value");
        sz0 b = g32Var.b(getDescriptor());
        b.l(getDescriptor(), 0, this.a, triple.getFirst());
        b.l(getDescriptor(), 1, this.b, triple.getSecond());
        b.l(getDescriptor(), 2, this.c, triple.getThird());
        b.c(getDescriptor());
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.d;
    }
}
