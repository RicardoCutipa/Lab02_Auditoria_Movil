package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import o.ce1;
import o.gn1;
import o.nf1;
import o.s24;
import o.t24;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract class CoroutineDispatcher extends kotlin.coroutines.a implements kotlin.coroutines.c {
    public static final Key b = new Key(null);

    /* loaded from: classes5.dex */
    public static final class Key extends kotlin.coroutines.b {
        public /* synthetic */ Key(nf1 nf1Var) {
            this();
        }

        public Key() {
            super(kotlin.coroutines.c.r0, new vu2() { // from class: kotlinx.coroutines.CoroutineDispatcher.Key.1
                @Override // o.vu2
                @Nullable
                public final CoroutineDispatcher invoke(@NotNull CoroutineContext.a aVar) {
                    if (aVar instanceof CoroutineDispatcher) {
                        return (CoroutineDispatcher) aVar;
                    }
                    return null;
                }
            });
        }
    }

    public CoroutineDispatcher() {
        super(kotlin.coroutines.c.r0);
    }

    @Override // kotlin.coroutines.c
    public final void d(Continuation continuation) {
        ((gn1) continuation).r();
    }

    public abstract void e0(CoroutineContext coroutineContext, Runnable runnable);

    @Override // kotlin.coroutines.c
    public final Continuation g(Continuation continuation) {
        return new gn1(this, continuation);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext.a get(CoroutineContext.b bVar) {
        return c.a.a(this, bVar);
    }

    public void l0(CoroutineContext coroutineContext, Runnable runnable) {
        e0(coroutineContext, runnable);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b bVar) {
        return c.a.b(this, bVar);
    }

    public boolean n0(CoroutineContext coroutineContext) {
        return true;
    }

    public CoroutineDispatcher o0(int i) {
        t24.a(i);
        return new s24(this, i);
    }

    public String toString() {
        return ce1.a(this) + '@' + ce1.b(this);
    }
}
