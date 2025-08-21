package o;

import java.util.List;
/* loaded from: classes2.dex */
public final class hy1 extends sb7 {

    /* renamed from: o  reason: collision with root package name */
    public final iy1 f577o;

    public hy1(List list) {
        super("DvbDecoder");
        em5 em5Var = new em5((byte[]) list.get(0));
        this.f577o = new iy1(em5Var.F(), em5Var.F());
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f577o.r();
        }
        return new jy1(this.f577o.b(bArr, i));
    }
}
