package o;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import o.r36;
/* loaded from: classes5.dex */
public final class kv3 implements ux3 {
    public static final kv3 a = new kv3();
    public static final j37 b = SerialDescriptorsKt.a("kotlinx.serialization.json.JsonLiteral", r36.i.a);

    @Override // o.vk1
    /* renamed from: a */
    public jv3 deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        kotlinx.serialization.json.b f = dv3.d(le1Var).f();
        if (f instanceof jv3) {
            return (jv3) f;
        }
        throw fv3.f(-1, "Unexpected JSON element, expected JsonLiteral, had " + ve6.b(f.getClass()), f.toString());
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, jv3 jv3Var) {
        cr3.f(g32Var, "encoder");
        cr3.f(jv3Var, "value");
        dv3.h(g32Var);
        if (jv3Var.b()) {
            g32Var.G(jv3Var.a());
            return;
        }
        Long n = cv3.n(jv3Var);
        if (n != null) {
            g32Var.q(n.longValue());
            return;
        }
        qb8 h = kc8.h(jv3Var.a());
        if (h != null) {
            g32Var.t(ae0.G(qb8.b).getDescriptor()).q(h.g());
            return;
        }
        Double h2 = cv3.h(jv3Var);
        if (h2 != null) {
            g32Var.g(h2.doubleValue());
            return;
        }
        Boolean e = cv3.e(jv3Var);
        if (e != null) {
            g32Var.w(e.booleanValue());
        } else {
            g32Var.G(jv3Var.a());
        }
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }
}
