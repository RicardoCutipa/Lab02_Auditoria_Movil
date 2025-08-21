package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes2.dex */
public class p12 extends m12 {
    public final r12 j;

    public p12(boolean z, r12 r12Var) {
        ByteOrder byteOrder;
        this.a = z;
        this.j = r12Var;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        this.b = r12Var.g(allocate, 16L);
        this.c = r12Var.m(allocate, 28L);
        this.d = r12Var.m(allocate, 32L);
        this.e = r12Var.g(allocate, 42L);
        this.f = r12Var.g(allocate, 44L);
        this.g = r12Var.g(allocate, 46L);
        this.h = r12Var.g(allocate, 48L);
        this.i = r12Var.g(allocate, 50L);
    }

    @Override // o.m12
    public l12 a(long j, int i) {
        return new xy1(this.j, this, j, i);
    }

    @Override // o.m12
    public n12 b(long j) {
        return new k56(this.j, this, j);
    }

    @Override // o.m12
    public o12 c(int i) {
        return new z07(this.j, this, i);
    }
}
