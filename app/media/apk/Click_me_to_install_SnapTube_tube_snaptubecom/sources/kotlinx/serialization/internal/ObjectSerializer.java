package kotlinx.serialization.internal;

import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.cr3;
import o.cr7;
import o.dd8;
import o.g32;
import o.gp0;
import o.i14;
import o.j37;
import o.le1;
import o.qz0;
import o.tu2;
import o.ux3;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class ObjectSerializer implements ux3 {
    public final Object a;
    public List b;
    public final i14 c;

    public ObjectSerializer(final String str, Object obj) {
        cr3.f(str, "serialName");
        cr3.f(obj, "objectInstance");
        this.a = obj;
        this.b = vu0.j();
        this.c = b.a(LazyThreadSafetyMode.PUBLICATION, new tu2() { // from class: kotlinx.serialization.internal.ObjectSerializer$descriptor$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final j37 invoke() {
                final ObjectSerializer objectSerializer = this;
                return SerialDescriptorsKt.c(str, cr7.d.a, new j37[0], new vu2() { // from class: kotlinx.serialization.internal.ObjectSerializer$descriptor$2.1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        invoke((gp0) obj2);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull gp0 gp0Var) {
                        List list;
                        cr3.f(gp0Var, "$this$buildSerialDescriptor");
                        list = ObjectSerializer.this.b;
                        gp0Var.h(list);
                    }
                });
            }
        });
    }

    @Override // o.vk1
    public Object deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        j37 descriptor = getDescriptor();
        qz0 b = le1Var.b(descriptor);
        int k = b.k(getDescriptor());
        if (k == -1) {
            dd8 dd8Var = dd8.a;
            b.c(descriptor);
            return this.a;
        }
        throw new SerializationException("Unexpected index " + k);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return (j37) this.c.getValue();
    }

    @Override // o.t37
    public void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        cr3.f(obj, "value");
        g32Var.b(getDescriptor()).c(getDescriptor());
    }
}
