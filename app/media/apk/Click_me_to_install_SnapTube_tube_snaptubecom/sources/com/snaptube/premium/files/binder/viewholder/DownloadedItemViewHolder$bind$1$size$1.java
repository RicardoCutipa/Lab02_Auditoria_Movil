package com.snaptube.premium.files.binder.viewholder;

import com.snaptube.premium.model.VideoMyThingsCardModel;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder$bind$1$size$1", f = "DownloadedItemViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadedItemViewHolder$bind$1$size$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ VideoMyThingsCardModel $model;
    int label;
    final /* synthetic */ DownloadedItemViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedItemViewHolder$bind$1$size$1(DownloadedItemViewHolder downloadedItemViewHolder, VideoMyThingsCardModel videoMyThingsCardModel, Continuation<? super DownloadedItemViewHolder$bind$1$size$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadedItemViewHolder;
        this.$model = videoMyThingsCardModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadedItemViewHolder$bind$1$size$1(this.this$0, this.$model, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String c0;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            c0 = this.this$0.c0(this.$model);
            return c0;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super String> continuation) {
        return ((DownloadedItemViewHolder$bind$1$size$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
