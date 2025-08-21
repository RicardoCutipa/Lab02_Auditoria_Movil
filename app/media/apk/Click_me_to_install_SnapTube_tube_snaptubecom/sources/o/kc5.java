package o;
/* loaded from: classes5.dex */
public final class kc5 implements ux3 {
    public final ux3 a;
    public final j37 b;

    public kc5(ux3 ux3Var) {
        cr3.f(ux3Var, "serializer");
        this.a = ux3Var;
        this.b = new k37(ux3Var.getDescriptor());
    }

    @Override // o.vk1
    public Object deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        if (le1Var.D()) {
            return le1Var.C(this.a);
        }
        return le1Var.i();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cr3.a(ve6.b(kc5.class), ve6.b(obj.getClass())) && cr3.a(this.a, ((kc5) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // o.ux3, o.t37, o.vk1
    public j37 getDescriptor() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // o.t37
    public void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        if (obj != null) {
            g32Var.A();
            g32Var.n(this.a, obj);
            return;
        }
        g32Var.s();
    }
}
