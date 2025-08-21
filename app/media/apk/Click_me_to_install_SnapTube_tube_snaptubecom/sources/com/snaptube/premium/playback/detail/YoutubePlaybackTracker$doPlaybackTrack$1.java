package com.snaptube.premium.playback.detail;

import com.snaptube.util.ProductionEnv;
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
@DebugMetadata(c = "com.snaptube.premium.playback.detail.YoutubePlaybackTracker$doPlaybackTrack$1", f = "YoutubePlaybackTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class YoutubePlaybackTracker$doPlaybackTrack$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $videoUrl;
    int label;
    final /* synthetic */ YoutubePlaybackTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YoutubePlaybackTracker$doPlaybackTrack$1(YoutubePlaybackTracker youtubePlaybackTracker, String str, Continuation<? super YoutubePlaybackTracker$doPlaybackTrack$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubePlaybackTracker;
        this.$videoUrl = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new YoutubePlaybackTracker$doPlaybackTrack$1(this.this$0, this.$videoUrl, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            try {
                this.this$0.m().trackPlayback(this.$videoUrl);
                ProductionEnv.d("YoutubePlaybackTracker", "doPlaybackTrack：");
            } catch (Exception e) {
                ProductionEnv.errorLog("YoutubePlaybackTracker", e);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((YoutubePlaybackTracker$doPlaybackTrack$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
