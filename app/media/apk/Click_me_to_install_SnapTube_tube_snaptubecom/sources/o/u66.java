package o;

import java.io.DataOutput;
/* loaded from: classes5.dex */
public abstract class u66 extends h69 implements xj5 {
    public static void l(DataOutput dataOutput, int i) {
        while ((i & (-128)) != 0) {
            dataOutput.write((i & 127) | 128);
            i >>>= 7;
        }
        dataOutput.write(i);
    }
}
