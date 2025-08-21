package o;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.StateFlowImpl;
/* loaded from: classes5.dex */
public abstract class en7 {
    public static final vt7 a = new vt7("NONE");
    public static final vt7 b = new vt7("PENDING");

    public static final hz4 a(Object obj) {
        if (obj == null) {
            obj = jc5.a;
        }
        return new StateFlowImpl(obj);
    }

    public static final io2 d(dn7 dn7Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        if (((i >= 0 && i < 2) || i == -2) && bufferOverflow == BufferOverflow.DROP_OLDEST) {
            return dn7Var;
        }
        return h87.e(dn7Var, coroutineContext, i, bufferOverflow);
    }
}
