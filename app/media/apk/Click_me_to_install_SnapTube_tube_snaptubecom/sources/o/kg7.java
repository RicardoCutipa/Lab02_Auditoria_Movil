package o;

import com.dywx.spf.core.InvalidHeaderException;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.DataInput;
/* loaded from: classes2.dex */
public abstract class kg7 {
    public static final jg7 a(DataInput dataInput) {
        cr3.f(dataInput, MetricTracker.Object.INPUT);
        if (dataInput.readInt() == 231451597) {
            int readInt = dataInput.readInt();
            int i = readInt >> 16;
            int i2 = readInt & 65535;
            int readInt2 = dataInput.readInt();
            if (readInt2 >= 12) {
                return new jg7(i, i2, readInt2);
            }
            throw new InvalidHeaderException("Invalid total length of header");
        }
        throw new InvalidHeaderException("Cannot find magic number");
    }
}
