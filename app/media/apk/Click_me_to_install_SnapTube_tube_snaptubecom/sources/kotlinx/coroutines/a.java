package kotlinx.coroutines;

import java.util.List;
import java.util.ServiceLoader;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.a61;
import o.dd8;
import o.f62;
import o.z51;
/* loaded from: classes5.dex */
public abstract class a {
    public static final List a = SequencesKt___SequencesKt.E(SequencesKt__SequencesKt.c(ServiceLoader.load(z51.class, z51.class.getClassLoader()).iterator()));

    public static final void a(CoroutineContext coroutineContext, Throwable th) {
        for (z51 z51Var : a) {
            try {
                z51Var.handleException(coroutineContext, th);
            } catch (Throwable th2) {
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, a61.b(th, th2));
            }
        }
        Thread currentThread2 = Thread.currentThread();
        try {
            Result.a aVar = Result.Companion;
            f62.a(th, new DiagnosticCoroutineContextException(coroutineContext));
            Result.m508constructorimpl(dd8.a);
        } catch (Throwable th3) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(kotlin.c.a(th3));
        }
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }
}
