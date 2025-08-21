package o;

import kotlinx.coroutines.flow.internal.AbortFlowException;
/* loaded from: classes5.dex */
public abstract class lo2 {
    public static final void a(AbortFlowException abortFlowException, jo2 jo2Var) {
        if (abortFlowException.owner == jo2Var) {
            return;
        }
        throw abortFlowException;
    }
}
