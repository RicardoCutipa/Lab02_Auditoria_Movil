package o;
/* loaded from: classes5.dex */
public final class ob8 extends q36 implements ux3 {
    public static final ob8 c = new ob8();

    public ob8() {
        super(ae0.F(lb8.b));
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((mb8) obj).q());
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((mb8) obj).q());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ Object r() {
        return mb8.a(w());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ void u(sz0 sz0Var, Object obj, int i) {
        z(sz0Var, ((mb8) obj).q(), i);
    }

    public int v(int[] iArr) {
        cr3.f(iArr, "$this$collectionSize");
        return mb8.k(iArr);
    }

    public int[] w() {
        return mb8.b(0);
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, nb8 nb8Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(nb8Var, "builder");
        nb8Var.e(lb8.b(qz0Var.g(getDescriptor(), i).h()));
    }

    public nb8 y(int[] iArr) {
        cr3.f(iArr, "$this$toBuilder");
        return new nb8(iArr, null);
    }

    public void z(sz0 sz0Var, int[] iArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.o(getDescriptor(), i2).C(mb8.i(iArr, i2));
        }
    }
}
