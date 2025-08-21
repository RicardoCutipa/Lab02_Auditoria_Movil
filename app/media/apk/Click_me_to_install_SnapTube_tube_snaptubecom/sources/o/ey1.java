package o;

import o.r36;
/* loaded from: classes5.dex */
public final class ey1 implements ux3 {
    public static final ey1 a = new ey1();
    public static final j37 b = new t36("kotlin.time.Duration", r36.i.a);

    public long a(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return zx1.b.c(le1Var.B());
    }

    public void b(g32 g32Var, long j) {
        cr3.f(g32Var, "encoder");
        g32Var.G(zx1.D(j));
    }

    @Override // o.vk1
    public /* bridge */ /* synthetic */ Object deserialize(le1 le1Var) {
        return zx1.f(a(le1Var));
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return b;
    }

    @Override // o.t37
    public /* bridge */ /* synthetic */ void serialize(g32 g32Var, Object obj) {
        b(g32Var, ((zx1) obj).H());
    }
}
