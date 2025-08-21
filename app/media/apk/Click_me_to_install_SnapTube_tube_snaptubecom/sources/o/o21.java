package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes5.dex */
public final class o21 {
    public final pc6 a;

    public o21(pc6 pc6Var) {
        cr3.f(pc6Var, "delegate");
        this.a = pc6Var;
    }

    public final pc6 a() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o21(int i, long j, TimeUnit timeUnit) {
        this(new pc6(yy7.i, i, j, timeUnit));
        cr3.f(timeUnit, "timeUnit");
    }

    public o21() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
