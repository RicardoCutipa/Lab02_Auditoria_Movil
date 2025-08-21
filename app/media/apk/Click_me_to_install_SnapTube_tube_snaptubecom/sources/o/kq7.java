package o;

import o.r36;
/* loaded from: classes5.dex */
public final class kq7 implements ux3 {
    public static final kq7 a = new kq7();
    public static final j37 b = new t36("kotlin.String", r36.i.a);

    @Override // o.vk1
    /* renamed from: a */
    public String deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return le1Var.B();
    }

    @Override // o.t37
    /* renamed from: b */
    public void serialize(g32 g32Var, String str) {
        cr3.f(g32Var, "encoder");
        cr3.f(str, "value");
        g32Var.G(str);
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }
}
