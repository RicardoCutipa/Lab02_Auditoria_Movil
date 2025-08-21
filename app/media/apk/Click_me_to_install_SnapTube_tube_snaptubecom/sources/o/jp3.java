package o;
/* loaded from: classes5.dex */
public final class jp3 extends q36 implements ux3 {
    public static final jp3 c = new jp3();

    public jp3() {
        super(ae0.A(kp3.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(int[] iArr) {
        cr3.f(iArr, "<this>");
        return iArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public int[] r() {
        return new int[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, ip3 ip3Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(ip3Var, "builder");
        ip3Var.e(qz0Var.F(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public ip3 k(int[] iArr) {
        cr3.f(iArr, "<this>");
        return new ip3(iArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, int[] iArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.f(getDescriptor(), i2, iArr[i2]);
        }
    }
}
