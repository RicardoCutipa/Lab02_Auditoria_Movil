package o;

import coil.memory.MemoryCache$Key;
import o.sc6;
/* loaded from: classes.dex */
public final class bq4 {
    public final pa0 a;
    public final ar7 b;
    public final cy8 c;

    public bq4(pa0 pa0Var, ar7 ar7Var, cy8 cy8Var) {
        cr3.f(pa0Var, "referenceCounter");
        cr3.f(ar7Var, "strongMemoryCache");
        cr3.f(cy8Var, "weakMemoryCache");
        this.a = pa0Var;
        this.b = ar7Var;
        this.c = cy8Var;
    }

    public final sc6.a a(MemoryCache$Key memoryCache$Key) {
        if (memoryCache$Key == null) {
            return null;
        }
        sc6.a c = this.b.c(memoryCache$Key);
        if (c == null) {
            c = this.c.c(memoryCache$Key);
        }
        if (c != null) {
            this.a.c(c.b());
        }
        return c;
    }
}
