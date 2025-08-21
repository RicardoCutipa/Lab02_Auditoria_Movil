package o;
/* loaded from: classes5.dex */
public final class wk0 extends q36 implements ux3 {
    public static final wk0 c = new wk0();

    public wk0() {
        super(ae0.w(xk0.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(char[] cArr) {
        cr3.f(cArr, "<this>");
        return cArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public char[] r() {
        return new char[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, uk0 uk0Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(uk0Var, "builder");
        uk0Var.e(qz0Var.r(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public uk0 k(char[] cArr) {
        cr3.f(cArr, "<this>");
        return new uk0(cArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, char[] cArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(cArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.i(getDescriptor(), i2, cArr[i2]);
        }
    }
}
