package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
/* loaded from: classes3.dex */
public abstract class e51 implements Continuation {
    public abstract void b(Object obj);

    public abstract void c(Throwable th);

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(obj);
        if (m511exceptionOrNullimpl == null) {
            b(obj);
        } else {
            c(m511exceptionOrNullimpl);
        }
    }
}
