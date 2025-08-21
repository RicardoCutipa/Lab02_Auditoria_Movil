package o;

import kotlin.Result;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
/* loaded from: classes5.dex */
public abstract class mm7 {
    public static final String a;
    public static final String b;

    static {
        Object m508constructorimpl;
        Object m508constructorimpl2;
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m511exceptionOrNullimpl(m508constructorimpl) != null) {
            m508constructorimpl = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        a = (String) m508constructorimpl;
        try {
            m508constructorimpl2 = Result.m508constructorimpl(mm7.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.a aVar3 = Result.Companion;
            m508constructorimpl2 = Result.m508constructorimpl(kotlin.c.a(th2));
        }
        if (Result.m511exceptionOrNullimpl(m508constructorimpl2) != null) {
            m508constructorimpl2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        b = (String) m508constructorimpl2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
