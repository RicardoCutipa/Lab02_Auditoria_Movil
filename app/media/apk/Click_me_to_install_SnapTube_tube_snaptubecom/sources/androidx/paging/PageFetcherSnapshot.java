package androidx.paging;

import androidx.paging.PageEvent;
import androidx.paging.PageFetcherSnapshotState;
import androidx.paging.PagingSource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import o.ax2;
import o.c54;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.gg6;
import o.io2;
import o.it3;
import o.jl5;
import o.jo2;
import o.kk0;
import o.ml5;
import o.mo2;
import o.tu2;
import o.uv8;
import o.ux0;
import o.vt3;
import o.vu0;
import o.yj0;
import o.zd0;
/* loaded from: classes.dex */
public final class PageFetcherSnapshot {
    public final Object a;
    public final PagingSource b;
    public final jl5 c;
    public final io2 d;
    public final boolean e;
    public final gg6 f;
    public final ml5 g;
    public final tu2 h;
    public final HintHandler i;
    public final AtomicBoolean j;
    public final yj0 k;
    public final PageFetcherSnapshotState.a l;
    public final ux0 m;
    public final io2 n;

    /* loaded from: classes.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            a = iArr;
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements jo2 {
        public final /* synthetic */ LoadType b;

        public b(LoadType loadType) {
            this.b = loadType;
        }

        @Override // o.jo2
        public Object emit(Object obj, Continuation continuation) {
            Object u = PageFetcherSnapshot.this.u(this.b, (ax2) obj, continuation);
            if (u == dr3.f()) {
                return u;
            }
            return dd8.a;
        }
    }

    public PageFetcherSnapshot(Object obj, PagingSource pagingSource, jl5 jl5Var, io2 io2Var, boolean z, gg6 gg6Var, ml5 ml5Var, tu2 tu2Var) {
        boolean z2;
        ux0 b2;
        cr3.f(pagingSource, "pagingSource");
        cr3.f(jl5Var, "config");
        cr3.f(io2Var, "retryFlow");
        cr3.f(tu2Var, "invalidate");
        this.a = obj;
        this.b = pagingSource;
        this.c = jl5Var;
        this.d = io2Var;
        this.e = z;
        this.f = gg6Var;
        this.g = ml5Var;
        this.h = tu2Var;
        if (jl5Var.f != Integer.MIN_VALUE && !pagingSource.a()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            this.i = new HintHandler();
            this.j = new AtomicBoolean(false);
            this.k = kk0.b(-2, null, null, 6, null);
            this.l = new PageFetcherSnapshotState.a(jl5Var);
            b2 = vt3.b(null, 1, null);
            this.m = b2;
            this.n = mo2.N(CancelableChannelFlowKt.a(b2, new PageFetcherSnapshot$pageEventFlow$1(this, null)), new PageFetcherSnapshot$pageEventFlow$2(this, null));
            return;
        }
        throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.".toString());
    }

    public final Object A(PageFetcherSnapshotState pageFetcherSnapshotState, LoadType loadType, int i, int i2) {
        if (i != pageFetcherSnapshotState.j(loadType) || (pageFetcherSnapshotState.p().a(loadType) instanceof c54.a) || i2 >= this.c.b) {
            return null;
        }
        if (loadType == LoadType.PREPEND) {
            return ((PagingSource.b.c) CollectionsKt___CollectionsKt.X(pageFetcherSnapshotState.m())).e();
        }
        return ((PagingSource.b.c) CollectionsKt___CollectionsKt.k0(pageFetcherSnapshotState.m())).d();
    }

    public final void B() {
        q();
        this.b.d();
    }

    public final Object C(LoadType loadType, uv8 uv8Var, Continuation continuation) {
        boolean z = true;
        if (a.a[loadType.ordinal()] == 1) {
            Object t = t(continuation);
            if (t == dr3.f()) {
                return t;
            }
            return dd8.a;
        }
        if (uv8Var == null) {
            z = false;
        }
        if (z) {
            this.i.a(loadType, uv8Var);
            return dd8.a;
        }
        throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint".toString());
    }

    public final Object D(PageFetcherSnapshotState pageFetcherSnapshotState, LoadType loadType, c54.a aVar, Continuation continuation) {
        if (!cr3.a(pageFetcherSnapshotState.p().a(loadType), aVar)) {
            pageFetcherSnapshotState.p().b(loadType, aVar);
            Object E = this.k.E(new PageEvent.b(pageFetcherSnapshotState.p().d(), null), continuation);
            if (E == dr3.f()) {
                return E;
            }
            return dd8.a;
        }
        return dd8.a;
    }

    public final Object E(PageFetcherSnapshotState pageFetcherSnapshotState, LoadType loadType, Continuation continuation) {
        c54 a2 = pageFetcherSnapshotState.p().a(loadType);
        c54.b bVar = c54.b.b;
        if (!cr3.a(a2, bVar)) {
            pageFetcherSnapshotState.p().b(loadType, bVar);
            Object E = this.k.E(new PageEvent.b(pageFetcherSnapshotState.p().d(), null), continuation);
            if (E == dr3.f()) {
                return E;
            }
            return dd8.a;
        }
        return dd8.a;
    }

    public final void F(c61 c61Var) {
        if (this.c.f != Integer.MIN_VALUE) {
            for (LoadType loadType : vu0.m(LoadType.APPEND, LoadType.PREPEND)) {
                zd0.d(c61Var, null, null, new PageFetcherSnapshot$startConsumingHints$1$1(this, loadType, null), 3, null);
            }
        }
        zd0.d(c61Var, null, null, new PageFetcherSnapshot$startConsumingHints$2(this, null), 3, null);
        zd0.d(c61Var, null, null, new PageFetcherSnapshot$startConsumingHints$3(this, null), 3, null);
    }

    public final void p(uv8 uv8Var) {
        cr3.f(uv8Var, "viewportHint");
        this.i.d(uv8Var);
    }

    public final void q() {
        it3.a.a(this.m, null, 1, null);
    }

    public final Object r(io2 io2Var, LoadType loadType, Continuation continuation) {
        Object collect = mo2.m(FlowExtKt.b(FlowExtKt.d(io2Var, new PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1(null, this, loadType)), new PageFetcherSnapshot$collectAsGenerationalViewportHints$3(loadType, null))).collect(new b(loadType), continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcherSnapshot$currentPagingState$1
            if (r0 == 0) goto L13
            r0 = r6
            androidx.paging.PageFetcherSnapshot$currentPagingState$1 r0 = (androidx.paging.PageFetcherSnapshot$currentPagingState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.PageFetcherSnapshot$currentPagingState$1 r0 = new androidx.paging.PageFetcherSnapshot$currentPagingState$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r1 = r0.L$2
            o.iz4 r1 = (o.iz4) r1
            java.lang.Object r2 = r0.L$1
            androidx.paging.PageFetcherSnapshotState$a r2 = (androidx.paging.PageFetcherSnapshotState.a) r2
            java.lang.Object r0 = r0.L$0
            androidx.paging.PageFetcherSnapshot r0 = (androidx.paging.PageFetcherSnapshot) r0
            kotlin.c.b(r6)
            goto L58
        L36:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3e:
            kotlin.c.b(r6)
            androidx.paging.PageFetcherSnapshotState$a r2 = r5.l
            o.iz4 r6 = androidx.paging.PageFetcherSnapshotState.a.a(r2)
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r0 = r6.a(r4, r0)
            if (r0 != r1) goto L56
            return r1
        L56:
            r0 = r5
            r1 = r6
        L58:
            androidx.paging.PageFetcherSnapshotState r6 = androidx.paging.PageFetcherSnapshotState.a.b(r2)     // Catch: java.lang.Throwable -> L6a
            androidx.paging.HintHandler r0 = r0.i     // Catch: java.lang.Throwable -> L6a
            o.uv8$a r0 = r0.b()     // Catch: java.lang.Throwable -> L6a
            o.ml5 r6 = r6.g(r0)     // Catch: java.lang.Throwable -> L6a
            r1.b(r4)
            return r6
        L6a:
            r6 = move-exception
            r1.b(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.s(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x027f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0161 A[Catch: all -> 0x016f, TryCatch #5 {all -> 0x016f, blocks: (B:51:0x013d, B:53:0x0161, B:56:0x0172, B:58:0x017b), top: B:128:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x017b A[Catch: all -> 0x016f, TRY_LEAVE, TryCatch #5 {all -> 0x016f, blocks: (B:51:0x013d, B:53:0x0161, B:56:0x0172, B:58:0x017b), top: B:128:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023f  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [o.iz4] */
    /* JADX WARN: Type inference failed for: r2v2, types: [o.iz4] */
    /* JADX WARN: Type inference failed for: r2v30, types: [o.iz4] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v9, types: [o.iz4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0536 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0554 A[Catch: all -> 0x068f, TRY_LEAVE, TryCatch #8 {all -> 0x068f, blocks: (B:173:0x0542, B:176:0x0554), top: B:257:0x0542 }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x05a3 A[Catch: all -> 0x0096, TryCatch #3 {all -> 0x0096, blocks: (B:181:0x058c, B:183:0x05a3, B:185:0x05af, B:187:0x05b7, B:189:0x05c4, B:188:0x05be, B:190:0x05c7, B:194:0x05f8, B:180:0x0584, B:14:0x0087, B:19:0x00c2), top: B:248:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x05b7 A[Catch: all -> 0x0096, TryCatch #3 {all -> 0x0096, blocks: (B:181:0x058c, B:183:0x05a3, B:185:0x05af, B:187:0x05b7, B:189:0x05c4, B:188:0x05be, B:190:0x05c7, B:194:0x05f8, B:180:0x0584, B:14:0x0087, B:19:0x00c2), top: B:248:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x05be A[Catch: all -> 0x0096, TryCatch #3 {all -> 0x0096, blocks: (B:181:0x058c, B:183:0x05a3, B:185:0x05af, B:187:0x05b7, B:189:0x05c4, B:188:0x05be, B:190:0x05c7, B:194:0x05f8, B:180:0x0584, B:14:0x0087, B:19:0x00c2), top: B:248:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06a2 A[Catch: all -> 0x025d, TRY_ENTER, TryCatch #6 {all -> 0x025d, blocks: (B:47:0x0228, B:74:0x02e1, B:54:0x023f, B:56:0x024f, B:59:0x0261, B:61:0x026b, B:65:0x028a, B:67:0x02a3, B:70:0x02c2, B:236:0x06a2, B:237:0x06a7), top: B:254:0x0228 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0334 A[Catch: all -> 0x069a, TRY_LEAVE, TryCatch #4 {all -> 0x069a, blocks: (B:79:0x0318, B:83:0x0334), top: B:250:0x0318 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0397  */
    /* JADX WARN: Type inference failed for: r1v17, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [T] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [o.iz4] */
    /* JADX WARN: Type inference failed for: r6v42, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r7v32, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x064f -> B:246:0x0654). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:225:0x0687 -> B:89:0x0360). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(androidx.paging.LoadType r19, o.ax2 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 1746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.u(androidx.paging.LoadType, o.ax2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object v() {
        return this.a;
    }

    public final io2 w() {
        return this.n;
    }

    public final PagingSource x() {
        return this.b;
    }

    public final gg6 y() {
        return this.f;
    }

    public final PagingSource.a z(LoadType loadType, Object obj) {
        int i;
        PagingSource.a.b bVar = PagingSource.a.c;
        if (loadType == LoadType.REFRESH) {
            i = this.c.d;
        } else {
            i = this.c.a;
        }
        return bVar.a(loadType, obj, i, this.c.c);
    }
}
