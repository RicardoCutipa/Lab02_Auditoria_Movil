package o;
/* loaded from: classes5.dex */
public final class ub8 implements ux3 {
    public static final ub8 a = new ub8();
    public static final j37 b = im3.a("kotlin.ULong", ae0.B(yb4.a));

    public long a(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return qb8.b(le1Var.z(getDescriptor()).l());
    }

    public void b(g32 g32Var, long j) {
        cr3.f(g32Var, "encoder");
        g32Var.t(getDescriptor()).q(j);
    }

    @Override // o.vk1
    public /* bridge */ /* synthetic */ Object deserialize(le1 le1Var) {
        return qb8.a(a(le1Var));
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((qb8) obj).g());
    }
}
