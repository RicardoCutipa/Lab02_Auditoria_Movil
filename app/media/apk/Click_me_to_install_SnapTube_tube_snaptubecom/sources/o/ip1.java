package o;
/* loaded from: classes5.dex */
public final class ip1 extends q36 implements ux3 {
    public static final ip1 c = new ip1();

    public ip1() {
        super(ae0.x(lp1.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(double[] dArr) {
        cr3.f(dArr, "<this>");
        return dArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public double[] r() {
        return new double[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, hp1 hp1Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(hp1Var, "builder");
        hp1Var.e(qz0Var.A(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public hp1 k(double[] dArr) {
        cr3.f(dArr, "<this>");
        return new hp1(dArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, double[] dArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(dArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.j(getDescriptor(), i2, dArr[i2]);
        }
    }
}
