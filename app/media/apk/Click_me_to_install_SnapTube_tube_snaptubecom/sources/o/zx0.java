package o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public class zx0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(zx0.class, "_handled");
    @NotNull
    private volatile /* synthetic */ int _handled;
    public final Throwable a;

    public zx0(Throwable th, boolean z) {
        this.a = th;
        this._handled = z ? 1 : 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean a() {
        return this._handled;
    }

    public final boolean b() {
        return b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return ce1.a(this) + '[' + this.a + ']';
    }

    public /* synthetic */ zx0(Throwable th, boolean z, int i, nf1 nf1Var) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
