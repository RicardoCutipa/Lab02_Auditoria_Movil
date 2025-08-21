package androidx.paging;

import o.cr3;
import o.io2;
import o.jl5;
import o.nf1;
import o.tu2;
/* loaded from: classes.dex */
public final class Pager {
    public final io2 a;

    public Pager(jl5 jl5Var, Object obj, RemoteMediator remoteMediator, tu2 tu2Var) {
        cr3.f(jl5Var, "config");
        cr3.f(tu2Var, "pagingSourceFactory");
        this.a = new PageFetcher(new Pager$flow$2(tu2Var, null), obj, jl5Var, remoteMediator).i();
    }

    public final io2 a() {
        return this.a;
    }

    public /* synthetic */ Pager(jl5 jl5Var, Object obj, tu2 tu2Var, int i, nf1 nf1Var) {
        this(jl5Var, (i & 2) != 0 ? null : obj, tu2Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pager(jl5 jl5Var, Object obj, tu2 tu2Var) {
        this(jl5Var, obj, null, tu2Var);
        cr3.f(jl5Var, "config");
        cr3.f(tu2Var, "pagingSourceFactory");
    }
}
