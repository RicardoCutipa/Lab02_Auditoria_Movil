package o;

import kotlin.Pair;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes5.dex */
public final class t68 {
    public final GarbageType a;
    public long b;
    public int c;

    public t68(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        this.a = garbageType;
    }

    public final Pair a() {
        return new Pair(Long.valueOf(this.b), Integer.valueOf(this.c));
    }

    public final void b() {
        this.b = 0L;
        this.c = 0;
    }

    public final void c(long j) {
        this.b += j;
        this.c++;
    }
}
