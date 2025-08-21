package o;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.Result;
import kotlinx.coroutines.android.HandlerContext;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class f13 {
    public static final e13 a;
    @Nullable
    private static volatile Choreographer choreographer;

    static {
        Object m508constructorimpl;
        e13 e13Var = null;
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(new HandlerContext(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
        }
        if (!Result.m513isFailureimpl(m508constructorimpl)) {
            e13Var = m508constructorimpl;
        }
        a = e13Var;
    }

    public static final Handler a(Looper looper, boolean z) {
        if (z) {
            if (Build.VERSION.SDK_INT >= 28) {
                Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
                if (invoke != null) {
                    return (Handler) invoke;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.os.Handler");
            }
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }
}
