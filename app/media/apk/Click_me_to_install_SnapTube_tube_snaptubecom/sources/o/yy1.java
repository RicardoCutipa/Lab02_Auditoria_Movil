package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes2.dex */
public class yy1 extends l12 {
    public yy1(r12 r12Var, m12 m12Var, long j, int i) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(8);
        if (m12Var.a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j2 = j + (i * 16);
        this.a = r12Var.k(allocate, j2);
        this.b = r12Var.k(allocate, j2 + 8);
    }
}
