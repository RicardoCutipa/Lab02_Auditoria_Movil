package o;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.json.JsonNull;
import o.r36;
/* loaded from: classes5.dex */
public final class vv3 implements ux3 {
    public static final vv3 a = new vv3();
    public static final j37 b = SerialDescriptorsKt.d("kotlinx.serialization.json.JsonPrimitive", r36.i.a, new j37[0], null, 8, null);

    @Override // o.vk1
    /* renamed from: a */
    public kotlinx.serialization.json.c deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        kotlinx.serialization.json.b f = dv3.d(le1Var).f();
        if (f instanceof kotlinx.serialization.json.c) {
            return (kotlinx.serialization.json.c) f;
        }
        throw fv3.f(-1, "Unexpected JSON element, expected JsonPrimitive, had " + ve6.b(f.getClass()), f.toString());
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, kotlinx.serialization.json.c cVar) {
        cr3.f(g32Var, "encoder");
        cr3.f(cVar, "value");
        dv3.h(g32Var);
        if (cVar instanceof JsonNull) {
            g32Var.n(mv3.a, JsonNull.c);
        } else {
            g32Var.n(kv3.a, (jv3) cVar);
        }
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }
}
