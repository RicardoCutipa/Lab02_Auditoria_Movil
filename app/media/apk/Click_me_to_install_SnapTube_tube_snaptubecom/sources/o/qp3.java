package o;

import o.r36;
/* loaded from: classes5.dex */
public final class qp3 implements ux3 {
    public static final qp3 a = new qp3();
    public static final j37 b = new t36("kotlin.Int", r36.f.a);

    @Override // o.vk1
    /* renamed from: a */
    public Integer deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Integer.valueOf(le1Var.h());
    }

    public void b(g32 g32Var, int i) {
        cr3.f(g32Var, "encoder");
        g32Var.C(i);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Number) obj).intValue());
    }
}
