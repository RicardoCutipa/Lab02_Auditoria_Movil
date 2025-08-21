package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes2.dex */
public class k56 extends n12 {
    public k56(r12 r12Var, m12 m12Var, long j) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (m12Var.a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j2 = m12Var.c + (j * m12Var.e);
        this.a = r12Var.m(allocate, j2);
        this.b = r12Var.m(allocate, 4 + j2);
        this.c = r12Var.m(allocate, 8 + j2);
        this.d = r12Var.m(allocate, j2 + 20);
    }
}
