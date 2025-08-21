package androidx.paging;

import androidx.paging.AccessorState;
import java.util.ArrayList;
import java.util.List;
import o.c54;
import o.c61;
import o.cr3;
import o.d54;
import o.dd8;
import o.dn7;
import o.eg6;
import o.i3;
import o.ml5;
import o.nf1;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public final class RemoteMediatorAccessImpl implements eg6 {
    public static final a e = new a(null);
    public final c61 a;
    public final RemoteMediator b;
    public final i3 c;
    public final SingleRunner d;

    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LoadType.values().length];
            iArr[LoadType.REFRESH.ordinal()] = 1;
            a = iArr;
        }
    }

    public RemoteMediatorAccessImpl(c61 c61Var, RemoteMediator remoteMediator) {
        cr3.f(c61Var, "scope");
        cr3.f(remoteMediator, "remoteMediator");
        this.a = c61Var;
        this.b = remoteMediator;
        this.c = new i3();
        this.d = new SingleRunner(false);
    }

    @Override // o.gg6
    public void a(final LoadType loadType, final ml5 ml5Var) {
        cr3.f(loadType, "loadType");
        cr3.f(ml5Var, "pagingState");
        if (((Boolean) this.c.b(new vu2() { // from class: androidx.paging.RemoteMediatorAccessImpl$requestLoad$newRequest$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull AccessorState accessorState) {
                cr3.f(accessorState, "it");
                return Boolean.valueOf(accessorState.a(LoadType.this, ml5Var));
            }
        })).booleanValue()) {
            if (b.a[loadType.ordinal()] == 1) {
                i();
            } else {
                h();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // o.eg6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.paging.RemoteMediatorAccessImpl$initialize$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.paging.RemoteMediatorAccessImpl$initialize$1 r0 = (androidx.paging.RemoteMediatorAccessImpl$initialize$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.RemoteMediatorAccessImpl$initialize$1 r0 = new androidx.paging.RemoteMediatorAccessImpl$initialize$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            androidx.paging.RemoteMediatorAccessImpl r0 = (androidx.paging.RemoteMediatorAccessImpl) r0
            kotlin.c.b(r5)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L35:
            kotlin.c.b(r5)
            androidx.paging.RemoteMediator r5 = r4.b
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.a(r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            r1 = r5
            androidx.paging.RemoteMediator$InitializeAction r1 = (androidx.paging.RemoteMediator.InitializeAction) r1
            androidx.paging.RemoteMediator$InitializeAction r2 = androidx.paging.RemoteMediator.InitializeAction.LAUNCH_INITIAL_REFRESH
            if (r1 != r2) goto L54
            o.i3 r0 = r0.c
            androidx.paging.RemoteMediatorAccessImpl$initialize$2$1 r1 = new o.vu2() { // from class: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1
                static {
                    /*
                        androidx.paging.RemoteMediatorAccessImpl$initialize$2$1 r0 = new androidx.paging.RemoteMediatorAccessImpl$initialize$2$1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT  (r0 I:androidx.paging.RemoteMediatorAccessImpl$initialize$2$1) androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.INSTANCE androidx.paging.RemoteMediatorAccessImpl$initialize$2$1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 1
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.<init>():void");
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
                    /*
                        r0 = this;
                        androidx.paging.AccessorState r1 = (androidx.paging.AccessorState) r1
                        r0.invoke(r1)
                        o.dd8 r1 = o.dd8.a
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.invoke(java.lang.Object):java.lang.Object");
                }

                public final void invoke(@org.jetbrains.annotations.NotNull androidx.paging.AccessorState r3) {
                    /*
                        r2 = this;
                        java.lang.String r0 = "it"
                        o.cr3.f(r3, r0)
                        androidx.paging.LoadType r0 = androidx.paging.LoadType.APPEND
                        androidx.paging.AccessorState$BlockState r1 = androidx.paging.AccessorState.BlockState.REQUIRES_REFRESH
                        r3.h(r0, r1)
                        androidx.paging.LoadType r0 = androidx.paging.LoadType.PREPEND
                        r3.h(r0, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl$initialize$2$1.invoke(androidx.paging.AccessorState):void");
                }
            }
            r0.b(r1)
        L54:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.RemoteMediatorAccessImpl.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // o.gg6
    public void c(ml5 ml5Var) {
        cr3.f(ml5Var, "pagingState");
        final ArrayList<LoadType> arrayList = new ArrayList();
        this.c.b(new vu2() { // from class: androidx.paging.RemoteMediatorAccessImpl$retryFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AccessorState) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull AccessorState accessorState) {
                cr3.f(accessorState, "accessorState");
                d54 d = accessorState.d();
                boolean z = d.g() instanceof c54.a;
                accessorState.b();
                if (z) {
                    List<LoadType> list = arrayList;
                    LoadType loadType = LoadType.REFRESH;
                    list.add(loadType);
                    accessorState.h(loadType, AccessorState.BlockState.UNBLOCKED);
                }
                if (d.e() instanceof c54.a) {
                    if (!z) {
                        arrayList.add(LoadType.APPEND);
                    }
                    accessorState.c(LoadType.APPEND);
                }
                if (d.f() instanceof c54.a) {
                    if (!z) {
                        arrayList.add(LoadType.PREPEND);
                    }
                    accessorState.c(LoadType.PREPEND);
                }
            }
        });
        for (LoadType loadType : arrayList) {
            a(loadType, ml5Var);
        }
    }

    @Override // o.eg6
    public dn7 getState() {
        return this.c.a();
    }

    public final void h() {
        zd0.d(this.a, null, null, new RemoteMediatorAccessImpl$launchBoundary$1(this, null), 3, null);
    }

    public final void i() {
        zd0.d(this.a, null, null, new RemoteMediatorAccessImpl$launchRefresh$1(this, null), 3, null);
    }
}
