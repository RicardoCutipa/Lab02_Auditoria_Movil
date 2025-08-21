package o;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.internal.JsonDecodingException;
import o.o37;
/* loaded from: classes5.dex */
public final class mv3 implements ux3 {
    public static final mv3 a = new mv3();
    public static final j37 b = SerialDescriptorsKt.d("kotlinx.serialization.json.JsonNull", o37.b.a, new j37[0], null, 8, null);

    @Override // o.vk1
    /* renamed from: a */
    public JsonNull deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        dv3.g(le1Var);
        if (!le1Var.D()) {
            le1Var.i();
            return JsonNull.c;
        }
        throw new JsonDecodingException("Expected 'null' literal");
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, JsonNull jsonNull) {
        cr3.f(g32Var, "encoder");
        cr3.f(jsonNull, "value");
        dv3.h(g32Var);
        g32Var.s();
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }
}
