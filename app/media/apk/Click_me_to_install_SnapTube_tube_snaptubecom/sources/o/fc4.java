package o;

import o.r36;
/* loaded from: classes5.dex */
public final class fc4 implements ux3 {
    public static final fc4 a = new fc4();
    public static final j37 b = new t36("kotlin.Long", r36.g.a);

    @Override // o.vk1
    /* renamed from: a */
    public Long deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Long.valueOf(le1Var.l());
    }

    public void b(g32 g32Var, long j) {
        cr3.f(g32Var, "encoder");
        g32Var.q(j);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Number) obj).longValue());
    }
}
