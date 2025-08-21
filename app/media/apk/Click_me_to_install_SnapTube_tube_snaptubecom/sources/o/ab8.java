package o;
/* loaded from: classes5.dex */
public final class ab8 extends q36 implements ux3 {
    public static final ab8 c = new ab8();

    public ab8() {
        super(ae0.E(xa8.b));
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ int e(Object obj) {
        return v(((ya8) obj).q());
    }

    @Override // o.d0
    public /* bridge */ /* synthetic */ Object k(Object obj) {
        return y(((ya8) obj).q());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ Object r() {
        return ya8.a(w());
    }

    @Override // o.q36
    public /* bridge */ /* synthetic */ void u(sz0 sz0Var, Object obj, int i) {
        z(sz0Var, ((ya8) obj).q(), i);
    }

    public int v(byte[] bArr) {
        cr3.f(bArr, "$this$collectionSize");
        return ya8.k(bArr);
    }

    public byte[] w() {
        return ya8.b(0);
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, za8 za8Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(za8Var, "builder");
        za8Var.e(xa8.b(qz0Var.g(getDescriptor(), i).G()));
    }

    public za8 y(byte[] bArr) {
        cr3.f(bArr, "$this$toBuilder");
        return new za8(bArr, null);
    }

    public void z(sz0 sz0Var, byte[] bArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.o(getDescriptor(), i2).h(ya8.i(bArr, i2));
        }
    }
}
