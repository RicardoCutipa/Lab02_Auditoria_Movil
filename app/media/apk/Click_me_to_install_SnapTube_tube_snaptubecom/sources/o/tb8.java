package o;
/* loaded from: classes5.dex */
public final class tb8 extends q36 implements ux3 {
    public static final tb8 c = new tb8();

    public tb8() {
        super(ae0.G(qb8.b));
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((rb8) obj).q());
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((rb8) obj).q());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ Object r() {
        return rb8.a(w());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ void u(sz0 sz0Var, Object obj, int i) {
        z(sz0Var, ((rb8) obj).q(), i);
    }

    public int v(long[] jArr) {
        cr3.f(jArr, "$this$collectionSize");
        return rb8.k(jArr);
    }

    public long[] w() {
        return rb8.b(0);
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, sb8 sb8Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(sb8Var, "builder");
        sb8Var.e(qb8.b(qz0Var.g(getDescriptor(), i).l()));
    }

    public sb8 y(long[] jArr) {
        cr3.f(jArr, "$this$toBuilder");
        return new sb8(jArr, null);
    }

    public void z(sz0 sz0Var, long[] jArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.o(getDescriptor(), i2).q(rb8.i(jArr, i2));
        }
    }
}
