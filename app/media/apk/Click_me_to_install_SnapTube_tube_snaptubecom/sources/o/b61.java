package o;

import androidx.lifecycle.CoroutineLiveData;
import androidx.lifecycle.LiveData;
import kotlin.coroutines.CoroutineContext;
/* loaded from: classes.dex */
public abstract class b61 {
    public static final LiveData a(CoroutineContext coroutineContext, long j, jv2 jv2Var) {
        cr3.f(coroutineContext, "context");
        cr3.f(jv2Var, "block");
        return new CoroutineLiveData(coroutineContext, j, jv2Var);
    }
}
