package o;

import java.util.Iterator;
/* loaded from: classes5.dex */
public abstract class q36 extends nu0 {
    public final j37 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q36(ux3 ux3Var) {
        super(ux3Var, null);
        cr3.f(ux3Var, "primitiveSerializer");
        this.b = new p36(ux3Var.getDescriptor());
    }

    @Override // o.d0
    public final Iterator d(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead".toString());
    }

    @Override // o.d0, o.vk1
    public final Object deserialize(le1 le1Var) {
        cr3.f(le1Var, "decoder");
        return f(le1Var, null);
    }

    @Override // o.nu0, o.ux3, o.t37, o.vk1
    public final j37 getDescriptor() {
        return this.b;
    }

    @Override // o.d0
    /* renamed from: o */
    public final o36 a() {
        return (o36) k(r());
    }

    @Override // o.d0
    /* renamed from: p */
    public final int b(o36 o36Var) {
        cr3.f(o36Var, "<this>");
        return o36Var.d();
    }

    @Override // o.d0
    /* renamed from: q */
    public final void c(o36 o36Var, int i) {
        cr3.f(o36Var, "<this>");
        o36Var.b(i);
    }

    public abstract Object r();

    @Override // o.nu0
    /* renamed from: s */
    public final void n(o36 o36Var, int i, Object obj) {
        cr3.f(o36Var, "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead".toString());
    }

    @Override // o.nu0, o.t37
    public final void serialize(g32 g32Var, Object obj) {
        cr3.f(g32Var, "encoder");
        int e = e(obj);
        j37 j37Var = this.b;
        sz0 E = g32Var.E(j37Var, e);
        u(E, obj, e);
        E.c(j37Var);
    }

    @Override // o.d0
    /* renamed from: t */
    public final Object l(o36 o36Var) {
        cr3.f(o36Var, "<this>");
        return o36Var.a();
    }

    public abstract void u(sz0 sz0Var, Object obj, int i);
}
