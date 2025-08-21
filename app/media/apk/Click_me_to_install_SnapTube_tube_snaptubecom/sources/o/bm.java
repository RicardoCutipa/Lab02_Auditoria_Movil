package o;

import java.io.DataOutput;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class bm {
    public final List a = new ArrayList();

    public void a(cm cmVar) {
        this.a.add(cmVar);
    }

    public final List b() {
        return this.a;
    }

    public long c(DataOutput dataOutput) {
        long j = 24;
        for (int i = 0; i < this.a.size(); i++) {
            j += ((cm) this.a.get(i)).a().length + 12;
        }
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putLong(j);
        allocate.flip();
        dataOutput.write(allocate.array());
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            cm cmVar = (cm) this.a.get(i2);
            byte[] a = cmVar.a();
            ByteBuffer allocate2 = ByteBuffer.allocate(8);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            allocate2.order(byteOrder);
            allocate2.putLong(a.length + 4);
            allocate2.flip();
            dataOutput.write(allocate2.array());
            ByteBuffer allocate3 = ByteBuffer.allocate(4);
            allocate3.order(byteOrder);
            allocate3.putInt(cmVar.b());
            allocate3.flip();
            dataOutput.write(allocate3.array());
            dataOutput.write(a);
        }
        ByteBuffer allocate4 = ByteBuffer.allocate(8);
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        allocate4.order(byteOrder2);
        allocate4.putLong(j);
        allocate4.flip();
        dataOutput.write(allocate4.array());
        ByteBuffer allocate5 = ByteBuffer.allocate(8);
        allocate5.order(byteOrder2);
        allocate5.putLong(2334950737559900225L);
        allocate5.flip();
        dataOutput.write(allocate5.array());
        ByteBuffer allocate6 = ByteBuffer.allocate(8);
        allocate6.order(byteOrder2);
        allocate6.putLong(3617552046287187010L);
        allocate6.flip();
        dataOutput.write(allocate6.array());
        return j;
    }
}
