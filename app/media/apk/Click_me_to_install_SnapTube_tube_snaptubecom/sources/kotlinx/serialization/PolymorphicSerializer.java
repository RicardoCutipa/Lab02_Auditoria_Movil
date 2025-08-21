package kotlinx.serialization;

import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.ae0;
import o.cr3;
import o.dd8;
import o.ex3;
import o.f1;
import o.gp0;
import o.i14;
import o.j37;
import o.o37;
import o.tu2;
import o.v41;
import o.vu0;
import o.vu2;
import o.xz5;
import o.zp7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class PolymorphicSerializer extends f1 {
    public final ex3 a;
    public List b;
    public final i14 c;

    public PolymorphicSerializer(ex3 ex3Var) {
        cr3.f(ex3Var, "baseClass");
        this.a = ex3Var;
        this.b = vu0.j();
        this.c = b.a(LazyThreadSafetyMode.PUBLICATION, new tu2() { // from class: kotlinx.serialization.PolymorphicSerializer$descriptor$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final j37 invoke() {
                final PolymorphicSerializer polymorphicSerializer = PolymorphicSerializer.this;
                return v41.c(SerialDescriptorsKt.c("kotlinx.serialization.Polymorphic", xz5.a.a, new j37[0], new vu2() { // from class: kotlinx.serialization.PolymorphicSerializer$descriptor$2.1
                    {
                        super(1);
                    }

                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((gp0) obj);
                        return dd8.a;
                    }

                    public final void invoke(@NotNull gp0 gp0Var) {
                        List list;
                        cr3.f(gp0Var, "$this$buildSerialDescriptor");
                        gp0.b(gp0Var, "type", ae0.D(zp7.a).getDescriptor(), null, false, 12, null);
                        gp0.b(gp0Var, "value", SerialDescriptorsKt.d("kotlinx.serialization.Polymorphic<" + PolymorphicSerializer.this.e().d() + '>', o37.a.a, new j37[0], null, 8, null), null, false, 12, null);
                        list = PolymorphicSerializer.this.b;
                        gp0Var.h(list);
                    }
                }), PolymorphicSerializer.this.e());
            }
        });
    }

    @Override // o.f1
    public ex3 e() {
        return this.a;
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return (j37) this.c.getValue();
    }

    public String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + e() + ')';
    }
}
