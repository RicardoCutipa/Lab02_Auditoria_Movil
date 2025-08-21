package s3;

import android.os.Looper;
import java.lang.Thread;
/* compiled from: Cockroach.java */
/* loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        a2.a aVar = b.f4408b;
        if (aVar != null) {
            try {
                aVar.o(thread, th);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (thread != Looper.getMainLooper().getThread()) {
            return;
        }
        b.c(th);
        b.d();
        throw null;
    }
}
