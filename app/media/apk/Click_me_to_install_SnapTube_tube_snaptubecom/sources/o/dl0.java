package o;

import o.r36;
/* loaded from: classes5.dex */
public final class dl0 implements ux3 {
    public static final dl0 a = new dl0();
    public static final j37 b = new t36("kotlin.Char", r36.c.a);

    @Override // o.vk1
    /* renamed from: a */
    public Character deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Character.valueOf(le1Var.y());
    }

    public void b(g32 g32Var, char c) {
        cr3.f(g32Var, "encoder");
        g32Var.y(c);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Character) obj).charValue());
    }
}
