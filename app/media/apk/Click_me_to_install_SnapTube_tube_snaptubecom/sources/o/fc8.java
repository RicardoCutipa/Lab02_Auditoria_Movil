package o;
/* loaded from: classes5.dex */
public final class fc8 implements ux3 {
    public static final fc8 a = new fc8();
    public static final j37 b = im3.a("kotlin.UShort", ae0.C(t87.a));

    public short a(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return bc8.b(le1Var.z(getDescriptor()).s());
    }

    public void b(g32 g32Var, short s) {
        cr3.f(g32Var, "encoder");
        g32Var.t(getDescriptor()).u(s);
    }

    @Override // o.vk1
    public /* bridge */ /* synthetic */ Object deserialize(le1 le1Var) {
        return bc8.a(a(le1Var));
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((bc8) obj).g());
    }
}
