package o;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes5.dex */
public abstract class l17 extends l01 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(l17.class, "cleanedAndPointers");
    public final long c;
    @NotNull
    private volatile /* synthetic */ int cleanedAndPointers;

    public l17(long j, l17 l17Var, int i) {
        super(l17Var);
        this.c = j;
        this.cleanedAndPointers = i << 16;
    }

    @Override // o.l01
    public boolean g() {
        if (this.cleanedAndPointers == n() && !i()) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        if (d.addAndGet(this, -65536) == n() && !i()) {
            return true;
        }
        return false;
    }

    public final long m() {
        return this.c;
    }

    public abstract int n();

    public final void o() {
        if (d.incrementAndGet(this) == n() && !i()) {
            j();
        }
    }

    public final boolean p() {
        int i;
        do {
            i = this.cleanedAndPointers;
            if (i == n() && !i()) {
                return false;
            }
        } while (!d.compareAndSet(this, i, 65536 + i));
        return true;
    }
}
