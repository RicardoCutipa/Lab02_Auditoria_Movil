package o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public final class jr3 extends kt3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(jr3.class, "_invoked");
    @NotNull
    private volatile /* synthetic */ int _invoked = 0;
    public final vu2 e;

    public jr3(vu2 vu2Var) {
        this.e = vu2Var;
    }

    @Override // o.by0
    public void R(Throwable th) {
        if (f.compareAndSet(this, 0, 1)) {
            this.e.invoke(th);
        }
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        R((Throwable) obj);
        return dd8.a;
    }
}
