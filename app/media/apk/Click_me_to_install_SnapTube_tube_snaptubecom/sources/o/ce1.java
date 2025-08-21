package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public abstract class ce1 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(Continuation continuation) {
        String m508constructorimpl;
        if (continuation instanceof gn1) {
            return continuation.toString();
        }
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(continuation + '@' + b(continuation));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m511exceptionOrNullimpl(m508constructorimpl) != null) {
            m508constructorimpl = continuation.getClass().getName() + '@' + b(continuation);
        }
        return (String) m508constructorimpl;
    }
}
