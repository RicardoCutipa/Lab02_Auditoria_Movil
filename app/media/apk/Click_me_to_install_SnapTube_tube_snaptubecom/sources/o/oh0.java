package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public abstract class oh0 {
    public static final void a(Continuation continuation, Throwable th) {
        Result.a aVar = Result.Companion;
        continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
        throw th;
    }

    public static final void b(Continuation continuation, Continuation continuation2) {
        try {
            Continuation d = IntrinsicsKt__IntrinsicsJvmKt.d(continuation);
            Result.a aVar = Result.Companion;
            hn1.c(d, Result.m508constructorimpl(dd8.a), null, 2, null);
        } catch (Throwable th) {
            a(continuation2, th);
        }
    }

    public static final void c(vu2 vu2Var, Continuation continuation) {
        try {
            Continuation d = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.a(vu2Var, continuation));
            Result.a aVar = Result.Companion;
            hn1.c(d, Result.m508constructorimpl(dd8.a), null, 2, null);
        } catch (Throwable th) {
            a(continuation, th);
        }
    }

    public static final void d(jv2 jv2Var, Object obj, Continuation continuation, vu2 vu2Var) {
        try {
            Continuation d = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.b(jv2Var, obj, continuation));
            Result.a aVar = Result.Companion;
            hn1.b(d, Result.m508constructorimpl(dd8.a), vu2Var);
        } catch (Throwable th) {
            a(continuation, th);
        }
    }

    public static /* synthetic */ void e(jv2 jv2Var, Object obj, Continuation continuation, vu2 vu2Var, int i, Object obj2) {
        if ((i & 4) != 0) {
            vu2Var = null;
        }
        d(jv2Var, obj, continuation, vu2Var);
    }
}
