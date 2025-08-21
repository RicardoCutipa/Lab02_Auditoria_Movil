package o;

import kotlin.Result;
/* loaded from: classes5.dex */
public abstract class fg0 {
    public static final boolean a;

    static {
        Object m508constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (Result.m514isSuccessimpl(m508constructorimpl)) {
            Class cls = (Class) m508constructorimpl;
            m508constructorimpl = Boolean.TRUE;
        }
        Object m508constructorimpl2 = Result.m508constructorimpl(m508constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m513isFailureimpl(m508constructorimpl2)) {
            m508constructorimpl2 = bool;
        }
        a = ((Boolean) m508constructorimpl2).booleanValue();
    }

    public static final a47 a(vu2 vu2Var) {
        cr3.f(vu2Var, "factory");
        if (a) {
            return new ip0(vu2Var);
        }
        return new h01(vu2Var);
    }

    public static final yl5 b(jv2 jv2Var) {
        cr3.f(jv2Var, "factory");
        if (a) {
            return new kp0(jv2Var);
        }
        return new i01(jv2Var);
    }
}
