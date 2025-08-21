package o;
/* loaded from: classes5.dex */
public final class sb0 extends q36 implements ux3 {
    public static final sb0 c = new sb0();

    public sb0() {
        super(ae0.u(tb0.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(boolean[] zArr) {
        cr3.f(zArr, "<this>");
        return zArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public boolean[] r() {
        return new boolean[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, rb0 rb0Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(rb0Var, "builder");
        rb0Var.e(qz0Var.v(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public rb0 k(boolean[] zArr) {
        cr3.f(zArr, "<this>");
        return new rb0(zArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, boolean[] zArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(zArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.e(getDescriptor(), i2, zArr[i2]);
        }
    }
}
