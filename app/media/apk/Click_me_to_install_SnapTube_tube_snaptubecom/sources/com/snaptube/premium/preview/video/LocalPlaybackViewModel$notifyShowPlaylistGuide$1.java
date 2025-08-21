package com.snaptube.premium.preview.video;

import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.gz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.video.LocalPlaybackViewModel$notifyShowPlaylistGuide$1", f = "LocalPlaybackViewModel.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLocalPlaybackViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalPlaybackViewModel.kt\ncom/snaptube/premium/preview/video/LocalPlaybackViewModel$notifyShowPlaylistGuide$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,352:1\n1#2:353\n*E\n"})
/* loaded from: classes4.dex */
public final class LocalPlaybackViewModel$notifyShowPlaylistGuide$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ LocalPlaybackViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalPlaybackViewModel$notifyShowPlaylistGuide$1(LocalPlaybackViewModel localPlaybackViewModel, Continuation<? super LocalPlaybackViewModel$notifyShowPlaylistGuide$1> continuation) {
        super(2, continuation);
        this.this$0 = localPlaybackViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new LocalPlaybackViewModel$notifyShowPlaylistGuide$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        gz4 gz4Var;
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
            LocalPlaybackViewModel.b g0 = this.this$0.g0();
            gz4Var = this.this$0.q;
            this.label = 1;
            if (gz4Var.emit(g0, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((LocalPlaybackViewModel$notifyShowPlaylistGuide$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
