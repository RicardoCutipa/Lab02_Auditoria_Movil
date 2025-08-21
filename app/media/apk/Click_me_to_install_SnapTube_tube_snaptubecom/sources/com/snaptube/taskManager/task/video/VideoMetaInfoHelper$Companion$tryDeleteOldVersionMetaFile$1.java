package com.snaptube.taskManager.task.video;

import com.snaptube.taskManager.task.video.VideoMetaInfoHelper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.taskManager.task.video.VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1", f = "VideoMetaInfoHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1 extends SuspendLambda implements jv2 {
    int label;

    public VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1(Continuation<? super VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean i;
        boolean j;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            VideoMetaInfoHelper.Companion companion = VideoMetaInfoHelper.i;
            i = companion.i();
            if (!i) {
                companion.h();
                companion.l(true);
            }
            j = companion.j();
            if (!j) {
                companion.g();
                companion.m(true);
            }
            VideoMetaInfoHelper.j = false;
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((VideoMetaInfoHelper$Companion$tryDeleteOldVersionMetaFile$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
