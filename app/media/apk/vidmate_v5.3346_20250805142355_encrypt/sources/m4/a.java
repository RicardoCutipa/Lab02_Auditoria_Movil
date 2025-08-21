package m4;

import b4.b;
import java.util.concurrent.Callable;
import v3.i;
import y3.d;
import z3.c;
/* compiled from: RxJavaPlugins.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile c<? super Throwable> f2517a;

    public static i a(Callable<i> callable) {
        try {
            i call = callable.call();
            b.b(call, "Scheduler Callable result can't be null");
            return call;
        } catch (Throwable th) {
            throw k4.c.a(th);
        }
    }

    public static void b(Throwable th) {
        c<? super Throwable> cVar = f2517a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else {
            boolean z5 = true;
            if (!(th instanceof y3.b) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof y3.a)) {
                z5 = false;
            }
            if (!z5) {
                th = new d(th);
            }
        }
        if (cVar != null) {
            try {
                cVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
            }
        }
        th.printStackTrace();
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static void c(Runnable runnable) {
        if (runnable != null) {
            return;
        }
        throw new NullPointerException("run is null");
    }
}
