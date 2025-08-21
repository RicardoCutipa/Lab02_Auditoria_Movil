package o;
/* loaded from: classes5.dex */
public final class kn2 extends q36 implements ux3 {
    public static final kn2 c = new kn2();

    public kn2() {
        super(ae0.z(ln2.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(float[] fArr) {
        cr3.f(fArr, "<this>");
        return fArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public float[] r() {
        return new float[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, jn2 jn2Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(jn2Var, "builder");
        jn2Var.e(qz0Var.E(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public jn2 k(float[] fArr) {
        cr3.f(fArr, "<this>");
        return new jn2(fArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, float[] fArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(fArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.D(getDescriptor(), i2, fArr[i2]);
        }
    }
}
