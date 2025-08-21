package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
/* loaded from: classes5.dex */
public abstract class g51 {
    public static final void a(vu2 vu2Var, Continuation continuation) {
        cr3.f(vu2Var, "<this>");
        cr3.f(continuation, "completion");
        Continuation d = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.a(vu2Var, continuation));
        Result.a aVar = Result.Companion;
        d.resumeWith(Result.m508constructorimpl(dd8.a));
    }

    public static final void b(jv2 jv2Var, Object obj, Continuation continuation) {
        cr3.f(jv2Var, "<this>");
        cr3.f(continuation, "completion");
        Continuation d = IntrinsicsKt__IntrinsicsJvmKt.d(IntrinsicsKt__IntrinsicsJvmKt.b(jv2Var, obj, continuation));
        Result.a aVar = Result.Companion;
        d.resumeWith(Result.m508constructorimpl(dd8.a));
    }
}
