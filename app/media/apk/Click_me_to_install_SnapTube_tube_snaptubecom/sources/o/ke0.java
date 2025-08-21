package o;
/* loaded from: classes5.dex */
public final class ke0 extends q36 implements ux3 {
    public static final ke0 c = new ke0();

    public ke0() {
        super(ae0.v(ue0.a));
    }

    @Override // o.d0
    /* renamed from: v */
    public int e(byte[] bArr) {
        cr3.f(bArr, "<this>");
        return bArr.length;
    }

    @Override // o.q36
    /* renamed from: w */
    public byte[] r() {
        return new byte[0];
    }

    @Override // o.nu0, o.d0
    /* renamed from: x */
    public void h(qz0 qz0Var, int i, he0 he0Var, boolean z) {
        cr3.f(qz0Var, "decoder");
        cr3.f(he0Var, "builder");
        he0Var.e(qz0Var.j(getDescriptor(), i));
    }

    @Override // o.d0
    /* renamed from: y */
    public he0 k(byte[] bArr) {
        cr3.f(bArr, "<this>");
        return new he0(bArr);
    }

    @Override // o.q36
    /* renamed from: z */
    public void u(sz0 sz0Var, byte[] bArr, int i) {
        cr3.f(sz0Var, "encoder");
        cr3.f(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            sz0Var.F(getDescriptor(), i2, bArr[i2]);
        }
    }
}
