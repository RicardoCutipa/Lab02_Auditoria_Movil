package o;
/* loaded from: classes5.dex */
public final class s87 extends q36 implements ux3 {
    public static final s87 c = new s87();

    public s87() {
        super(ae0.C(t87.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(short[] sArr) {
        cr3.f(sArr, "<this>");
        return sArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public short[] r() {
        return new short[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, r87 r87Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(r87Var, "builder");
        r87Var.e(qz0Var.o(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public r87 k(short[] sArr) {
        cr3.f(sArr, "<this>");
        return new r87(sArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, short[] sArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.v(getDescriptor(), i2, sArr[i2]);
        }
    }
}
