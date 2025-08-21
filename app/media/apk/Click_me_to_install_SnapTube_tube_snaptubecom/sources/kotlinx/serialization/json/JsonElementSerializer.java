package kotlinx.serialization.json;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.cr3;
import o.dd8;
import o.dv3;
import o.g32;
import o.gp0;
import o.j37;
import o.kv3;
import o.le1;
import o.mv3;
import o.pu3;
import o.pv3;
import o.tu2;
import o.ux3;
import o.vu2;
import o.vv3;
import o.xz5;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class JsonElementSerializer implements ux3 {
    public static final JsonElementSerializer a = new JsonElementSerializer();
    public static final j37 b = SerialDescriptorsKt.c("kotlinx.serialization.json.JsonElement", xz5.b.a, new j37[0], new vu2() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1
        @Override // o.vu2
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((gp0) obj);
            return dd8.a;
        }

        public final void invoke(@NotNull gp0 gp0Var) {
            j37 f;
            j37 f2;
            j37 f3;
            j37 f4;
            j37 f5;
            cr3.f(gp0Var, "$this$buildSerialDescriptor");
            f = dv3.f(new tu2() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.1
                @Override // o.tu2
                @NotNull
                public final j37 invoke() {
                    return vv3.a.getDescriptor();
                }
            });
            gp0.b(gp0Var, "JsonPrimitive", f, null, false, 12, null);
            f2 = dv3.f(new tu2() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.2
                @Override // o.tu2
                @NotNull
                public final j37 invoke() {
                    return mv3.a.getDescriptor();
                }
            });
            gp0.b(gp0Var, "JsonNull", f2, null, false, 12, null);
            f3 = dv3.f(new tu2() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.3
                @Override // o.tu2
                @NotNull
                public final j37 invoke() {
                    return kv3.a.getDescriptor();
                }
            });
            gp0.b(gp0Var, "JsonLiteral", f3, null, false, 12, null);
            f4 = dv3.f(new tu2() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.4
                @Override // o.tu2
                @NotNull
                public final j37 invoke() {
                    return pv3.a.getDescriptor();
                }
            });
            gp0.b(gp0Var, "JsonObject", f4, null, false, 12, null);
            f5 = dv3.f(new tu2() { // from class: kotlinx.serialization.json.JsonElementSerializer$descriptor$1.5
                @Override // o.tu2
                @NotNull
                public final j37 invoke() {
                    return pu3.a.getDescriptor();
                }
            });
            gp0.b(gp0Var, "JsonArray", f5, null, false, 12, null);
        }
    });

    @Override // o.vk1
    /* renamed from: a */
    public b deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return dv3.d(le1Var).f();
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, b bVar) {
        cr3.f(g32Var, "encoder");
        cr3.f(bVar, "value");
        dv3.c(g32Var);
        if (bVar instanceof c) {
            g32Var.n(vv3.a, bVar);
        } else if (bVar instanceof JsonObject) {
            g32Var.n(pv3.a, bVar);
        } else if (bVar instanceof a) {
            g32Var.n(pu3.a, bVar);
        }
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }
}
