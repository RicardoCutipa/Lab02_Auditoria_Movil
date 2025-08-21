package o;

import o.r36;
/* loaded from: classes5.dex */
public final class tn2 implements ux3 {
    public static final tn2 a = new tn2();
    public static final j37 b = new t36("kotlin.Float", r36.e.a);

    @Override // o.vk1
    /* renamed from: a */
    public Float deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Float.valueOf(le1Var.t());
    }

    public void b(g32 g32Var, float f) {
        cr3.f(g32Var, "encoder");
        g32Var.x(f);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Number) obj).floatValue());
    }
}
