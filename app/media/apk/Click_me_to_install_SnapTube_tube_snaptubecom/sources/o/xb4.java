package o;
/* loaded from: classes5.dex */
public final class xb4 extends q36 implements ux3 {
    public static final xb4 c = new xb4();

    public xb4() {
        super(ae0.B(yb4.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(long[] jArr) {
        cr3.f(jArr, "<this>");
        return jArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public long[] r() {
        return new long[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, wb4 wb4Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(wb4Var, "builder");
        wb4Var.e(qz0Var.H(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public wb4 k(long[] jArr) {
        cr3.f(jArr, "<this>");
        return new wb4(jArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, long[] jArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.k(getDescriptor(), i2, jArr[i2]);
        }
    }
}
