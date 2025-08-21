package o;

import o.r36;
/* loaded from: classes5.dex */
public final class we0 implements ux3 {
    public static final we0 a = new we0();
    public static final j37 b = new t36("kotlin.Byte", r36.b.a);

    @Override // o.vk1
    /* renamed from: a */
    public Byte deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Byte.valueOf(le1Var.G());
    }

    public void b(g32 g32Var, byte b2) {
        cr3.f(g32Var, "encoder");
        g32Var.h(b2);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Number) obj).byteValue());
    }
}
