package androidx.paging;

import kotlinx.coroutines.CoroutineDispatcher;
import o.jm1;
/* loaded from: classes.dex */
public final class AsyncPagingDataDiffer$differBase$1 extends PagingDataDiffer {
    public final /* synthetic */ AsyncPagingDataDiffer m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncPagingDataDiffer$differBase$1(AsyncPagingDataDiffer asyncPagingDataDiffer, jm1 jm1Var, CoroutineDispatcher coroutineDispatcher) {
        super(jm1Var, coroutineDispatcher);
        this.m = asyncPagingDataDiffer;
    }

    @Override // androidx.paging.PagingDataDiffer
    public boolean w() {
        return this.m.h();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    @Override // androidx.paging.PagingDataDiffer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object x(o.fc5 r7, o.fc5 r8, int r9, o.tu2 r10, kotlin.coroutines.Continuation r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1
            if (r0 == 0) goto L13
            r0 = r11
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1 r0 = (androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1 r0 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1
            r0.<init>(r6, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L45
            if (r2 != r3) goto L3d
            int r9 = r0.I$0
            java.lang.Object r7 = r0.L$3
            r10 = r7
            o.tu2 r10 = (o.tu2) r10
            java.lang.Object r7 = r0.L$2
            r8 = r7
            o.fc5 r8 = (o.fc5) r8
            java.lang.Object r7 = r0.L$1
            o.fc5 r7 = (o.fc5) r7
            java.lang.Object r0 = r0.L$0
            androidx.paging.AsyncPagingDataDiffer$differBase$1 r0 = (androidx.paging.AsyncPagingDataDiffer$differBase$1) r0
            kotlin.c.b(r11)
            goto L99
        L3d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L45:
            kotlin.c.b(r11)
            int r11 = r7.a()
            r2 = 0
            r4 = 0
            if (r11 != 0) goto L61
            r10.invoke()
            androidx.paging.AsyncPagingDataDiffer r7 = r6.m
            o.jm1 r7 = r7.g()
            int r8 = r8.a()
            r7.onInserted(r2, r8)
            goto Laf
        L61:
            int r11 = r8.a()
            if (r11 != 0) goto L78
            r10.invoke()
            androidx.paging.AsyncPagingDataDiffer r8 = r6.m
            o.jm1 r8 = r8.g()
            int r7 = r7.a()
            r8.onRemoved(r2, r7)
            goto Laf
        L78:
            androidx.paging.AsyncPagingDataDiffer r11 = r6.m
            kotlinx.coroutines.CoroutineDispatcher r11 = androidx.paging.AsyncPagingDataDiffer.e(r11)
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1 r2 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1
            androidx.paging.AsyncPagingDataDiffer r5 = r6.m
            r2.<init>(r7, r8, r5, r4)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r10
            r0.I$0 = r9
            r0.label = r3
            java.lang.Object r11 = o.xd0.g(r11, r2, r0)
            if (r11 != r1) goto L98
            return r1
        L98:
            r0 = r6
        L99:
            o.ec5 r11 = (o.ec5) r11
            r10.invoke()
            androidx.paging.AsyncPagingDataDiffer r10 = r0.m
            o.c44 r10 = androidx.paging.AsyncPagingDataDiffer.d(r10)
            o.gc5.b(r7, r10, r8, r11)
            int r7 = o.gc5.c(r7, r11, r8, r9)
            java.lang.Integer r4 = o.nc0.c(r7)
        Laf:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AsyncPagingDataDiffer$differBase$1.x(o.fc5, o.fc5, int, o.tu2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
