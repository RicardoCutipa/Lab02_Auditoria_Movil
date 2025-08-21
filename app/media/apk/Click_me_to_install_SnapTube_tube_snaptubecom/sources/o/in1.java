package o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class in1 extends fv6 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(in1.class, "_decision");
    @NotNull
    private volatile /* synthetic */ int _decision;

    public in1(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
        this._decision = 0;
    }

    @Override // o.fv6, o.xt3
    public void L(Object obj) {
        V0(obj);
    }

    @Override // o.fv6, o.g0
    public void V0(Object obj) {
        if (b1()) {
            return;
        }
        hn1.c(IntrinsicsKt__IntrinsicsJvmKt.d(this.c), cy0.a(obj, this.c), null, 2, null);
    }

    public final Object a1() {
        if (c1()) {
            return dr3.f();
        }
        Object h = yt3.h(n0());
        if (!(h instanceof zx0)) {
            return h;
        }
        throw ((zx0) h).a;
    }

    public final boolean b1() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!d.compareAndSet(this, 0, 2));
        return true;
    }

    public final boolean c1() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!d.compareAndSet(this, 0, 1));
        return true;
    }
}
