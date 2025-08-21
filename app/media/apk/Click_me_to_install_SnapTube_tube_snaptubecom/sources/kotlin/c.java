package kotlin;

import kotlin.Result;
import o.cr3;
/* loaded from: classes5.dex */
public abstract class c {
    public static final Object a(Throwable th) {
        cr3.f(th, "exception");
        return new Result.Failure(th);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof Result.Failure)) {
            return;
        }
        throw ((Result.Failure) obj).exception;
    }
}
