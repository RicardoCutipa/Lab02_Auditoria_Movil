package com.snaptube.premium.lyric.logic;

import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.taskManager.datasets.TaskInfo;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.wh7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lcom/snaptube/premium/lyric/model/LyricsInfo;", "<anonymous>", "(Lo/c61;)Lcom/snaptube/premium/lyric/model/LyricsInfo;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.lyric.logic.MediaInfoProvider$findLocalLyricsByFileName$2", f = "MediaInfoProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MediaInfoProvider$findLocalLyricsByFileName$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $fileName;
    int label;
    final /* synthetic */ MediaInfoProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaInfoProvider$findLocalLyricsByFileName$2(String str, MediaInfoProvider mediaInfoProvider, Continuation<? super MediaInfoProvider$findLocalLyricsByFileName$2> continuation) {
        super(2, continuation);
        this.$fileName = str;
        this.this$0 = mediaInfoProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MediaInfoProvider$findLocalLyricsByFileName$2(this.$fileName, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            return this.this$0.d(wh7.e(TaskInfo.ContentType.AUDIO, this.$fileName));
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super LyricsInfo> continuation) {
        return ((MediaInfoProvider$findLocalLyricsByFileName$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
