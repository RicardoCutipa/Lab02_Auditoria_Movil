package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
/* loaded from: classes5.dex */
public final class we1 extends ve1 implements Continuation {
    public lv2 a;
    public Object b;
    public Continuation c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we1(lv2 lv2Var, Object obj) {
        super(null);
        Object obj2;
        cr3.f(lv2Var, "block");
        this.a = lv2Var;
        this.b = obj;
        cr3.d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = this;
        obj2 = kotlin.a.a;
        this.d = obj2;
    }

    @Override // o.ve1
    public Object b(Object obj, Continuation continuation) {
        cr3.d(continuation, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = continuation;
        this.b = obj;
        Object f = dr3.f();
        if (f == dr3.f()) {
            be1.c(continuation);
        }
        return f;
    }

    public final Object c() {
        Object obj;
        Object obj2;
        Object invoke;
        while (true) {
            Object obj3 = this.d;
            Continuation continuation = this.c;
            if (continuation != null) {
                obj = kotlin.a.a;
                if (!Result.m510equalsimpl0(obj, obj3)) {
                    obj2 = kotlin.a.a;
                    this.d = obj2;
                    continuation.resumeWith(obj3);
                } else {
                    try {
                        lv2 lv2Var = this.a;
                        Object obj4 = this.b;
                        if (!(lv2Var instanceof BaseContinuationImpl)) {
                            invoke = IntrinsicsKt__IntrinsicsJvmKt.e(lv2Var, this, obj4, continuation);
                        } else {
                            invoke = ((lv2) ma8.e(lv2Var, 3)).invoke(this, obj4, continuation);
                        }
                        if (invoke != dr3.f()) {
                            continuation.resumeWith(Result.m508constructorimpl(invoke));
                        }
                    } catch (Throwable th) {
                        Result.a aVar = Result.Companion;
                        continuation.resumeWith(Result.m508constructorimpl(kotlin.c.a(th)));
                    }
                }
            } else {
                kotlin.c.b(obj3);
                return obj3;
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        this.c = null;
        this.d = obj;
    }
}
