package o;
/* loaded from: classes5.dex */
public final class ec8 extends q36 implements ux3 {
    public static final ec8 c = new ec8();

    public ec8() {
        super(ae0.H(bc8.b));
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((cc8) obj).q());
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((cc8) obj).q());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ Object r() {
        return cc8.a(w());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ void u(sz0 sz0Var, Object obj, int i) {
        z(sz0Var, ((cc8) obj).q(), i);
    }

    public int v(short[] sArr) {
        cr3.f(sArr, "$this$collectionSize");
        return cc8.k(sArr);
    }

    public short[] w() {
        return cc8.b(0);
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, dc8 dc8Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(dc8Var, "builder");
        dc8Var.e(bc8.b(qz0Var.g(getDescriptor(), i).s()));
    }

    public dc8 y(short[] sArr) {
        cr3.f(sArr, "$this$toBuilder");
        return new dc8(sArr, null);
    }

    public void z(sz0 sz0Var, short[] sArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.o(getDescriptor(), i2).u(cc8.i(sArr, i2));
        }
    }
}
