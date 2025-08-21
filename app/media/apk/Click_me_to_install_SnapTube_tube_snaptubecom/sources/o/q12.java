package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes2.dex */
public class q12 extends m12 {
    public final r12 j;

    public q12(boolean z, r12 r12Var) {
        ByteOrder byteOrder;
        this.a = z;
        this.j = r12Var;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        this.b = r12Var.g(allocate, 16L);
        this.c = r12Var.k(allocate, 32L);
        this.d = r12Var.k(allocate, 40L);
        this.e = r12Var.g(allocate, 54L);
        this.f = r12Var.g(allocate, 56L);
        this.g = r12Var.g(allocate, 58L);
        this.h = r12Var.g(allocate, 60L);
        this.i = r12Var.g(allocate, 62L);
    }

    @Override // o.m12
    public l12 a(long j, int i) {
        return new yy1(this.j, this, j, i);
    }

    @Override // o.m12
    public n12 b(long j) {
        return new l56(this.j, this, j);
    }

    @Override // o.m12
    public o12 c(int i) {
        return new a17(this.j, this, i);
    }
}
