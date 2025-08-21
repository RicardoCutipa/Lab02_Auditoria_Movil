package o;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
/* loaded from: classes2.dex */
public class xy1 extends l12 {
    public xy1(r12 r12Var, m12 m12Var, long j, int i) {
        ByteOrder byteOrder;
        ByteBuffer allocate = ByteBuffer.allocate(4);
        if (m12Var.a) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        allocate.order(byteOrder);
        long j2 = j + (i * 8);
        this.a = r12Var.m(allocate, j2);
        this.b = r12Var.m(allocate, j2 + 4);
    }
}
