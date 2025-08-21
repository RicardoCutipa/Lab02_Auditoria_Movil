package androidx.paging;

import kotlin.coroutines.Continuation;
import o.c61;
import o.cr3;
import o.dd8;
import o.kl5;
import o.m5;
import o.mo2;
import o.nf1;
/* loaded from: classes.dex */
public final class MulticastedPagingData {
    public final c61 a;
    public final kl5 b;
    public final CachedPageEventFlow c;

    public MulticastedPagingData(c61 c61Var, kl5 kl5Var, m5 m5Var) {
        cr3.f(c61Var, "scope");
        cr3.f(kl5Var, "parent");
        this.a = c61Var;
        this.b = kl5Var;
        this.c = new CachedPageEventFlow(mo2.L(mo2.N(kl5Var.a(), new MulticastedPagingData$accumulated$1(this, null)), new MulticastedPagingData$accumulated$2(this, null)), c61Var);
    }

    public final kl5 a() {
        return new kl5(this.c.f(), this.b.b());
    }

    public final Object b(Continuation continuation) {
        this.c.e();
        return dd8.a;
    }

    public final m5 c() {
        return null;
    }

    public /* synthetic */ MulticastedPagingData(c61 c61Var, kl5 kl5Var, m5 m5Var, int i, nf1 nf1Var) {
        this(c61Var, kl5Var, (i & 4) != 0 ? null : m5Var);
    }
}
