package o;

import o.r36;
/* loaded from: classes5.dex */
public final class v87 implements ux3 {
    public static final v87 a = new v87();
    public static final j37 b = new t36("kotlin.Short", r36.h.a);

    @Override // o.vk1
    /* renamed from: a */
    public Short deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Short.valueOf(le1Var.s());
    }

    public void b(g32 g32Var, short s) {
        cr3.f(g32Var, "encoder");
        g32Var.u(s);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Number) obj).shortValue());
    }
}
