package androidx.paging;

import o.cr3;
import o.dz4;
import o.eg6;
import o.io2;
import o.it3;
import o.jl5;
import o.ml5;
import o.nc8;
import o.uv8;
import o.vu2;
/* loaded from: classes.dex */
public final class PageFetcher {
    public final vu2 a;
    public final Object b;
    public final jl5 c;
    public final ConflatedEventBus d;
    public final ConflatedEventBus e;
    public final io2 f;

    /* loaded from: classes.dex */
    public static final class a {
        public final PageFetcherSnapshot a;
        public final ml5 b;
        public final it3 c;

        public a(PageFetcherSnapshot pageFetcherSnapshot, ml5 ml5Var, it3 it3Var) {
            cr3.f(pageFetcherSnapshot, "snapshot");
            cr3.f(it3Var, "job");
            this.a = pageFetcherSnapshot;
            this.b = ml5Var;
            this.c = it3Var;
        }

        public final it3 a() {
            return this.c;
        }

        public final PageFetcherSnapshot b() {
            return this.a;
        }

        public final ml5 c() {
            return this.b;
        }
    }

    /* loaded from: classes.dex */
    public final class b implements nc8 {
        public final PageFetcherSnapshot a;
        public final ConflatedEventBus b;
        public final /* synthetic */ PageFetcher c;

        public b(PageFetcher pageFetcher, PageFetcherSnapshot pageFetcherSnapshot, ConflatedEventBus conflatedEventBus) {
            cr3.f(pageFetcher, "this$0");
            cr3.f(pageFetcherSnapshot, "pageFetcherSnapshot");
            cr3.f(conflatedEventBus, "retryEventBus");
            this.c = pageFetcher;
            this.a = pageFetcherSnapshot;
            this.b = conflatedEventBus;
        }

        @Override // o.nc8
        public void a(uv8 uv8Var) {
            cr3.f(uv8Var, "viewportHint");
            this.a.p(uv8Var);
        }

        @Override // o.nc8
        public void t() {
            this.c.l();
        }
    }

    public PageFetcher(vu2 vu2Var, Object obj, jl5 jl5Var, RemoteMediator remoteMediator) {
        cr3.f(vu2Var, "pagingSourceFactory");
        cr3.f(jl5Var, "config");
        this.a = vu2Var;
        this.b = obj;
        this.c = jl5Var;
        this.d = new ConflatedEventBus(null, 1, null);
        this.e = new ConflatedEventBus(null, 1, null);
        this.f = SimpleChannelFlowKt.a(new PageFetcher$flow$1(remoteMediator, this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(androidx.paging.PagingSource r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcher$generateNewPagingSource$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcher$generateNewPagingSource$1 r0 = (androidx.paging.PageFetcher$generateNewPagingSource$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcher$generateNewPagingSource$1 r0 = new androidx.paging.PageFetcher$generateNewPagingSource$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.L$1
            androidx.paging.PagingSource r5 = (androidx.paging.PagingSource) r5
            java.lang.Object r0 = r0.L$0
            androidx.paging.PageFetcher r0 = (androidx.paging.PageFetcher) r0
            kotlin.c.b(r6)
            goto L4c
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.c.b(r6)
            o.vu2 r6 = r4.a
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r0 = r4
        L4c:
            androidx.paging.PagingSource r6 = (androidx.paging.PagingSource) r6
            if (r6 == r5) goto L51
            goto L52
        L51:
            r3 = 0
        L52:
            if (r3 == 0) goto L6e
            androidx.paging.PageFetcher$generateNewPagingSource$3 r1 = new androidx.paging.PageFetcher$generateNewPagingSource$3
            r1.<init>(r0)
            r6.f(r1)
            if (r5 != 0) goto L5f
            goto L67
        L5f:
            androidx.paging.PageFetcher$generateNewPagingSource$4 r1 = new androidx.paging.PageFetcher$generateNewPagingSource$4
            r1.<init>(r0)
            r5.g(r1)
        L67:
            if (r5 != 0) goto L6a
            goto L6d
        L6a:
            r5.d()
        L6d:
            return r6
        L6e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher.h(androidx.paging.PagingSource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final io2 i() {
        return this.f;
    }

    public final io2 j(PageFetcherSnapshot pageFetcherSnapshot, it3 it3Var, eg6 eg6Var) {
        if (eg6Var == null) {
            return pageFetcherSnapshot.w();
        }
        return CancelableChannelFlowKt.a(it3Var, new PageFetcher$injectRemoteEvents$1(eg6Var, pageFetcherSnapshot, new dz4(), null));
    }

    public final void k() {
        this.d.b(Boolean.FALSE);
    }

    public final void l() {
        this.d.b(Boolean.TRUE);
    }
}
