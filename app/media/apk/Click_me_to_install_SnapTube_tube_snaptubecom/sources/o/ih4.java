package o;

import java.util.List;
import kotlin.KotlinNothingValueException;
/* loaded from: classes5.dex */
public abstract class ih4 {
    public static final cu4 a(Throwable th, String str) {
        if (th != null) {
            throw th;
        }
        d();
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ cu4 b(Throwable th, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final boolean c(fh4 fh4Var) {
        return fh4Var.q0() instanceof cu4;
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final fh4 e(gh4 gh4Var, List list) {
        try {
            return gh4Var.b(list);
        } catch (Throwable th) {
            return a(th, gh4Var.a());
        }
    }
}
