package o;

import io.reactivex.internal.util.ExceptionHelper;
/* loaded from: classes5.dex */
public abstract class a62 {
    public static RuntimeException a(Throwable th) {
        throw ExceptionHelper.c(th);
    }

    public static void b(Throwable th) {
        if (!(th instanceof VirtualMachineError)) {
            if (!(th instanceof ThreadDeath)) {
                if (!(th instanceof LinkageError)) {
                    return;
                }
                throw ((LinkageError) th);
            }
            throw ((ThreadDeath) th);
        }
        throw ((VirtualMachineError) th);
    }
}
