package o;

import kotlin.coroutines.Continuation;
/* loaded from: classes5.dex */
public final class a28 implements jo2 {
    public final Throwable a;

    public a28(Throwable th) {
        this.a = th;
    }

    @Override // o.jo2
    public Object emit(Object obj, Continuation continuation) {
        throw this.a;
    }
}
