package o;
/* loaded from: classes5.dex */
public final class bb8 implements ux3 {
    public static final bb8 a = new bb8();
    public static final j37 b = im3.a("kotlin.UByte", ae0.v(ue0.a));

    public byte a(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return xa8.b(le1Var.z(getDescriptor()).G());
    }

    public void b(g32 g32Var, byte b2) {
        cr3.f(g32Var, "encoder");
        g32Var.t(getDescriptor()).h(b2);
    }

    @Override // o.vk1
    public /* bridge */ /* synthetic */ Object deserialize(le1 le1Var) {
        return xa8.a(a(le1Var));
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((xa8) obj).g());
    }
}
