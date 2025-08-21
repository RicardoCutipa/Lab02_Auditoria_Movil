package com.snaptube.premium.files.binder.viewholder;

import com.snaptube.premium.model.VideoMyThingsCardModel;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.tt1;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.files.binder.viewholder.DownloadedItemViewHolder$bind$1", f = "DownloadedItemViewHolder.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class DownloadedItemViewHolder$bind$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ VideoMyThingsCardModel $model;
    int label;
    final /* synthetic */ DownloadedItemViewHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadedItemViewHolder$bind$1(DownloadedItemViewHolder downloadedItemViewHolder, VideoMyThingsCardModel videoMyThingsCardModel, Continuation<? super DownloadedItemViewHolder$bind$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadedItemViewHolder;
        this.$model = videoMyThingsCardModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DownloadedItemViewHolder$bind$1(this.this$0, this.$model, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        tt1 tt1Var;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            CoroutineDispatcher b = nn1.b();
            DownloadedItemViewHolder$bind$1$size$1 downloadedItemViewHolder$bind$1$size$1 = new DownloadedItemViewHolder$bind$1$size$1(this.this$0, this.$model, null);
            this.label = 1;
            obj = xd0.g(b, downloadedItemViewHolder$bind$1$size$1, this);
            if (obj == f) {
                return f;
            }
        }
        tt1Var = this.this$0.f;
        tt1Var.c((String) obj);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DownloadedItemViewHolder$bind$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
