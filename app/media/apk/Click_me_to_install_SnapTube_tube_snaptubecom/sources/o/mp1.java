package o;

import o.r36;
/* loaded from: classes5.dex */
public final class mp1 implements ux3 {
    public static final mp1 a = new mp1();
    public static final j37 b = new t36("kotlin.Double", r36.d.a);

    @Override // o.vk1
    /* renamed from: a */
    public Double deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Double.valueOf(le1Var.w());
    }

    public void b(g32 g32Var, double d) {
        cr3.f(g32Var, "encoder");
        g32Var.g(d);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Number) obj).doubleValue());
    }
}
