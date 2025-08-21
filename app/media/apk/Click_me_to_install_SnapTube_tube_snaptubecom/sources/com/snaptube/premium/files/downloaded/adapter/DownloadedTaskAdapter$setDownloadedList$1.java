package com.snaptube.premium.files.downloaded.adapter;

import com.snaptube.premium.files.pojo.DownloadData;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter$setDownloadedList$1", f = "DownloadedTaskAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadedTaskAdapter$setDownloadedList$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<DownloadData> $list;
    int label;
    final /* synthetic */ DownloadedTaskAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedTaskAdapter$setDownloadedList$1(DownloadedTaskAdapter downloadedTaskAdapter, List<DownloadData> list, Continuation<? super DownloadedTaskAdapter$setDownloadedList$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadedTaskAdapter;
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadedTaskAdapter$setDownloadedList$1(this.this$0, this.$list, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0068, code lost:
        if (r1 != false) goto L12;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            o.dr3.f()
            int r0 = r5.label
            if (r0 != 0) goto L92
            kotlin.c.b(r6)
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            java.util.List r6 = r6.L()
            r6.clear()
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            java.util.List r6 = r6.L()
            java.util.List<com.snaptube.premium.files.pojo.DownloadData> r0 = r5.$list
            r6.addAll(r0)
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            int r0 = com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.w(r6)
            java.util.List r6 = com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.v(r6, r0)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L36
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.C(r6)
            o.dd8 r6 = o.dd8.a
            return r6
        L36:
            o.lt1 r0 = new o.lt1
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r1 = r5.this$0
            java.util.List r1 = r1.getData()
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.snaptube.premium.files.pojo.DownloadData<*>>"
            o.cr3.d(r1, r2)
            java.util.List r1 = o.ma8.c(r1)
            r0.<init>(r1, r6)
            androidx.recyclerview.widget.g$e r0 = androidx.recyclerview.widget.g.b(r0)
            java.lang.String r1 = "calculateDiff(\n         …ist\n          )\n        )"
            o.cr3.e(r0, r1)
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r1 = r5.this$0
            java.util.List r1 = r1.getData()
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == 0) goto L6b
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r1 = r5.this$0
            boolean r1 = com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.z(r1)
            if (r1 == 0) goto L6b
            goto L6c
        L6b:
            r2 = 0
        L6c:
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r1 = r5.this$0
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Any>"
            o.cr3.d(r6, r4)
            java.util.List r6 = o.ma8.c(r6)
            r1.setDiffNewData(r0, r6)
            if (r2 == 0) goto L85
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            androidx.recyclerview.widget.RecyclerView r6 = com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.x(r6)
            r6.scrollToPosition(r3)
        L85:
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.B(r6, r3)
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter r6 = r5.this$0
            com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter.A(r6)
            o.dd8 r6 = o.dd8.a
            return r6
        L92:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.files.downloaded.adapter.DownloadedTaskAdapter$setDownloadedList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DownloadedTaskAdapter$setDownloadedList$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
