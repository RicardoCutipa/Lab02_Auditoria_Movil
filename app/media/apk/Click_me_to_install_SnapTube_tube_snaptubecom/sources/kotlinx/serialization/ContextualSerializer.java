package kotlinx.serialization;

import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.cr3;
import o.dd8;
import o.e47;
import o.ex3;
import o.g32;
import o.gp0;
import o.j37;
import o.kr5;
import o.le1;
import o.o37;
import o.ut;
import o.ux3;
import o.v41;
import o.vu0;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class ContextualSerializer implements ux3 {
    public final ex3 a;
    public final ux3 b;
    public final List c;
    public final j37 d;

    public ContextualSerializer(ex3 ex3Var, ux3 ux3Var, ux3[] ux3VarArr) {
        cr3.f(ex3Var, "serializableClass");
        cr3.f(ux3VarArr, "typeArgumentsSerializers");
        this.a = ex3Var;
        this.b = ux3Var;
        this.c = ut.c(ux3VarArr);
        this.d = v41.c(SerialDescriptorsKt.c("kotlinx.serialization.ContextualSerializer", o37.a.a, new j37[0], new vu2() { // from class: kotlinx.serialization.ContextualSerializer$descriptor$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((gp0) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull gp0 gp0Var) {
                ux3 ux3Var2;
                j37 descriptor;
                cr3.f(gp0Var, "$this$buildSerialDescriptor");
                ux3Var2 = ContextualSerializer.this.b;
                List annotations = (ux3Var2 == null || (descriptor = ux3Var2.getDescriptor()) == null) ? null : descriptor.getAnnotations();
                if (annotations == null) {
                    annotations = vu0.j();
                }
                gp0Var.h(annotations);
            }
        }), ex3Var);
    }

    public final ux3 b(e47 e47Var) {
        ux3 b = e47Var.b(this.a, this.c);
        if (b == null && (b = this.b) == null) {
            kr5.d(this.a);
            throw new KotlinNothingValueException();
        }
        return b;
    }

    @Override // o.vk1
    public Object deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return le1Var.C(b(le1Var.a()));
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.d;
    }

    @Override // o.t37
    public void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        cr3.f(obj, "value");
        g32Var.n(b(g32Var.a()), obj);
    }
}
