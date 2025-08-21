package com.snaptube.premium.shorts;

import com.snaptube.dataadapter.model.ReelWatchInfo;
import com.snaptube.premium.shorts.ShortsPlayViewModel;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snaptube/dataadapter/model/ReelWatchInfo;", "it", "Lo/dd8;", "<anonymous>", "(Lcom/snaptube/dataadapter/model/ReelWatchInfo;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.shorts.ShortsPlayViewModel$fetchSeedRequest$3", f = "ShortsPlayViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ShortsPlayViewModel$fetchSeedRequest$3 extends SuspendLambda implements jv2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortsPlayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortsPlayViewModel$fetchSeedRequest$3(ShortsPlayViewModel shortsPlayViewModel, Continuation<? super ShortsPlayViewModel$fetchSeedRequest$3> continuation) {
        super(2, continuation);
        this.this$0 = shortsPlayViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        ShortsPlayViewModel$fetchSeedRequest$3 shortsPlayViewModel$fetchSeedRequest$3 = new ShortsPlayViewModel$fetchSeedRequest$3(this.this$0, continuation);
        shortsPlayViewModel$fetchSeedRequest$3.L$0 = obj;
        return shortsPlayViewModel$fetchSeedRequest$3;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull ReelWatchInfo reelWatchInfo, @Nullable Continuation<? super dd8> continuation) {
        return ((ShortsPlayViewModel$fetchSeedRequest$3) create(reelWatchInfo, continuation)).invokeSuspend(dd8.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            ShortsPlayViewModel.a aVar = ShortsPlayViewModel.j;
            ShortsPlayViewModel.k = ((ReelWatchInfo) this.L$0).getSequenceContinuation();
            this.this$0.y0();
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
