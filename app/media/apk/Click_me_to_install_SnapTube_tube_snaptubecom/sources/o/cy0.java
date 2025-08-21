package o;

import kotlin.Result;
import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public abstract class cy0 {
    public static final Object a(Object obj, Continuation continuation) {
        if (obj instanceof zx0) {
            Result.a aVar = Result.Companion;
            return Result.m508constructorimpl(kotlin.c.a(((zx0) obj).a));
        }
        return Result.m508constructorimpl(obj);
    }

    public static final Object b(Object obj, jh0 jh0Var) {
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(obj);
        if (m511exceptionOrNullimpl != null) {
            return new zx0(m511exceptionOrNullimpl, false, 2, null);
        }
        return obj;
    }

    public static final Object c(Object obj, vu2 vu2Var) {
        Throwable m511exceptionOrNullimpl = Result.m511exceptionOrNullimpl(obj);
        if (m511exceptionOrNullimpl == null) {
            if (vu2Var != null) {
                return new ay0(obj, vu2Var);
            }
            return obj;
        }
        return new zx0(m511exceptionOrNullimpl, false, 2, null);
    }

    public static /* synthetic */ Object d(Object obj, vu2 vu2Var, int i, Object obj2) {
        if ((i & 1) != 0) {
            vu2Var = null;
        }
        return c(obj, vu2Var);
    }
}
