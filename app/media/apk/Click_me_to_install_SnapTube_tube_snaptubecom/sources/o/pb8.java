package o;
/* loaded from: classes5.dex */
public final class pb8 implements ux3 {
    public static final pb8 a = new pb8();
    public static final j37 b = im3.a("kotlin.UInt", ae0.A(kp3.a));

    public int a(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return lb8.b(le1Var.z(getDescriptor()).h());
    }

    public void b(g32 g32Var, int i) {
        cr3.f(g32Var, "encoder");
        g32Var.t(getDescriptor()).C(i);
    }

    @Override // o.vk1
    public /* bridge */ /* synthetic */ Object deserialize(le1 le1Var) {
        return lb8.a(a(le1Var));
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((lb8) obj).g());
    }
}
