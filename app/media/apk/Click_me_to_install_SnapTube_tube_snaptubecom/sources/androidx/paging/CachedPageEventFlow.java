package androidx.paging;

import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import o.c61;
import o.cr3;
import o.dd8;
import o.g87;
import o.gz4;
import o.h87;
import o.io2;
import o.it3;
import o.mo2;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public final class CachedPageEventFlow {
    public final FlattenedPageController a;
    public final gz4 b;
    public final g87 c;
    public final it3 d;
    public final io2 e;

    public CachedPageEventFlow(io2 io2Var, c61 c61Var) {
        it3 d;
        cr3.f(io2Var, "src");
        cr3.f(c61Var, "scope");
        this.a = new FlattenedPageController();
        gz4 a = h87.a(1, Integer.MAX_VALUE, BufferOverflow.SUSPEND);
        this.b = a;
        this.c = mo2.O(a, new CachedPageEventFlow$sharedForDownstream$1(this, null));
        d = zd0.d(c61Var, null, CoroutineStart.LAZY, new CachedPageEventFlow$job$1(io2Var, this, null), 1, null);
        d.g0(new vu2() { // from class: androidx.paging.CachedPageEventFlow$job$2$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                gz4 gz4Var;
                gz4Var = CachedPageEventFlow.this.b;
                gz4Var.b(null);
            }
        });
        dd8 dd8Var = dd8.a;
        this.d = d;
        this.e = mo2.E(new CachedPageEventFlow$downstreamFlow$1(this, null));
    }

    public final void e() {
        it3.a.a(this.d, null, 1, null);
    }

    public final io2 f() {
        return this.e;
    }
}
