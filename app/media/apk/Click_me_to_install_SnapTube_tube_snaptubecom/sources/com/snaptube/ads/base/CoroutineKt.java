package com.snaptube.ads.base;

import com.snaptube.util.ProductionEnv;
import kotlin.b;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import o.cr3;
import o.d61;
import o.i14;
import o.it3;
import o.nn1;
import o.tu2;
import o.xd0;
import o.z51;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public abstract class CoroutineKt {
    public static final i14 a = b.b(new tu2() { // from class: com.snaptube.ads.base.CoroutineKt$adExceptionHandler$2

        /* loaded from: classes3.dex */
        public static final class a extends kotlin.coroutines.a implements z51 {
            public a(z51.a aVar) {
                super(aVar);
            }

            @Override // o.z51
            public void handleException(CoroutineContext coroutineContext, Throwable th) {
                ProductionEnv.w("AdException", th);
            }
        }

        @Override // o.tu2
        @NotNull
        public final z51 invoke() {
            return new a(z51.t0);
        }
    });

    public static final it3 a(Runnable runnable) {
        cr3.f(runnable, "runnable");
        return d(runnable, null, null, 0L, 14, null);
    }

    public static final it3 b(Runnable runnable, CoroutineDispatcher coroutineDispatcher) {
        cr3.f(runnable, "runnable");
        cr3.f(coroutineDispatcher, "dispatcher");
        return d(runnable, coroutineDispatcher, null, 0L, 12, null);
    }

    public static final it3 c(Runnable runnable, CoroutineDispatcher coroutineDispatcher, z51 z51Var, long j) {
        cr3.f(runnable, "runnable");
        cr3.f(coroutineDispatcher, "dispatcher");
        cr3.f(z51Var, "exceptionHandler");
        return xd0.d(d61.a(coroutineDispatcher), z51Var, null, new CoroutineKt$dispatch$1(j, runnable, null), 2, null);
    }

    public static /* synthetic */ it3 d(Runnable runnable, CoroutineDispatcher coroutineDispatcher, z51 z51Var, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            coroutineDispatcher = nn1.b();
        }
        if ((i & 4) != 0) {
            z51Var = e();
        }
        if ((i & 8) != 0) {
            j = 0;
        }
        return c(runnable, coroutineDispatcher, z51Var, j);
    }

    public static final z51 e() {
        return (z51) a.getValue();
    }
}
