package o;

import o.r36;
/* loaded from: classes5.dex */
public final class vb0 implements ux3 {
    public static final vb0 a = new vb0();
    public static final j37 b = new t36("kotlin.Boolean", r36.a.a);

    @Override // o.vk1
    /* renamed from: a */
    public Boolean deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return Boolean.valueOf(le1Var.x());
    }

    public void b(g32 g32Var, boolean z) {
        cr3.f(g32Var, "encoder");
        g32Var.w(z);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((Boolean) obj).booleanValue());
    }
}
