package o;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.flow.internal.UndispatchedContextCollector;
import kotlinx.coroutines.internal.ThreadContextKt;
/* loaded from: classes5.dex */
public abstract class gk0 {
    public static final ChannelFlow b(io2 io2Var) {
        ChannelFlow channelFlow;
        if (io2Var instanceof ChannelFlow) {
            channelFlow = (ChannelFlow) io2Var;
        } else {
            channelFlow = null;
        }
        if (channelFlow == null) {
            return new hk0(io2Var, null, 0, null, 14, null);
        }
        return channelFlow;
    }

    public static final Object c(CoroutineContext coroutineContext, Object obj, Object obj2, jv2 jv2Var, Continuation continuation) {
        Object c = ThreadContextKt.c(coroutineContext, obj2);
        try {
            Object invoke = ((jv2) ma8.e(jv2Var, 2)).invoke(obj, new lm7(continuation, coroutineContext));
            ThreadContextKt.a(coroutineContext, c);
            if (invoke == dr3.f()) {
                be1.c(continuation);
            }
            return invoke;
        } catch (Throwable th) {
            ThreadContextKt.a(coroutineContext, c);
            throw th;
        }
    }

    public static /* synthetic */ Object d(CoroutineContext coroutineContext, Object obj, Object obj2, jv2 jv2Var, Continuation continuation, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = ThreadContextKt.b(coroutineContext);
        }
        return c(coroutineContext, obj, obj2, jv2Var, continuation);
    }

    public static final jo2 e(jo2 jo2Var, CoroutineContext coroutineContext) {
        boolean z;
        if (jo2Var instanceof r27) {
            z = true;
        } else {
            z = jo2Var instanceof o55;
        }
        if (!z) {
            return new UndispatchedContextCollector(jo2Var, coroutineContext);
        }
        return jo2Var;
    }
}
