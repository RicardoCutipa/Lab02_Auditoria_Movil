package o;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes2.dex */
public class o71 implements Thread.UncaughtExceptionHandler {
    public final a a;
    public final x57 b;
    public final Thread.UncaughtExceptionHandler c;
    public final t61 d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* loaded from: classes2.dex */
    public interface a {
        void a(x57 x57Var, Thread thread, Throwable th);
    }

    public o71(a aVar, x57 x57Var, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, t61 t61Var) {
        this.a = aVar;
        this.b = x57Var;
        this.c = uncaughtExceptionHandler;
        this.d = t61Var;
    }

    public boolean a() {
        return this.e.get();
    }

    public final boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            jb4.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        } else if (th == null) {
            jb4.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        } else if (this.d.b()) {
            jb4.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
            return false;
        } else {
            return true;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.a.a(this.b, thread, th);
                } else {
                    jb4.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e) {
                jb4.f().e("An error occurred in the uncaught exception handler", e);
            }
            jb4.f().b("Completed exception processing. Invoking default exception handler.");
            this.c.uncaughtException(thread, th);
            this.e.set(false);
        } catch (Throwable th2) {
            jb4.f().b("Completed exception processing. Invoking default exception handler.");
            this.c.uncaughtException(thread, th);
            this.e.set(false);
            throw th2;
        }
    }
}
