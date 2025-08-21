package o;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
/* loaded from: classes5.dex */
public final class vr7 extends SharedFlowImpl implements dn7 {
    public vr7(int i) {
        super(1, Integer.MAX_VALUE, BufferOverflow.DROP_OLDEST);
        b(Integer.valueOf(i));
    }

    @Override // o.dn7
    /* renamed from: Y */
    public Integer getValue() {
        Integer valueOf;
        synchronized (this) {
            valueOf = Integer.valueOf(((Number) L()).intValue());
        }
        return valueOf;
    }

    public final boolean Z(int i) {
        boolean b;
        synchronized (this) {
            b = b(Integer.valueOf(((Number) L()).intValue() + i));
        }
        return b;
    }
}
