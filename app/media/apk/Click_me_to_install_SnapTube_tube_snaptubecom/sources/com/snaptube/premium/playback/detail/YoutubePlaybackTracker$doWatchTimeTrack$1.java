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
@DebugMetadata(c = "com.snaptube.premium.playback.detail.YoutubePlaybackTracker$doWatchTimeTrack$1", f = "YoutubePlaybackTracker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class YoutubePlaybackTracker$doWatchTimeTrack$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ float $et;
    final /* synthetic */ float $st;
    final /* synthetic */ String $videoUrl;
    int label;
    final /* synthetic */ YoutubePlaybackTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YoutubePlaybackTracker$doWatchTimeTrack$1(YoutubePlaybackTracker youtubePlaybackTracker, String str, float f, float f2, Continuation<? super YoutubePlaybackTracker$doWatchTimeTrack$1> continuation) {
        super(2, continuation);
        this.this$0 = youtubePlaybackTracker;
        this.$videoUrl = str;
        this.$st = f;
        this.$et = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new YoutubePlaybackTracker$doWatchTimeTrack$1(this.this$0, this.$videoUrl, this.$st, this.$et, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            try {
                this.this$0.m().trackWatchTime(this.$videoUrl, String.valueOf(this.$st), String.valueOf(this.$et));
                float f = this.$st;
                float f2 = this.$et;
                ProductionEnv.d("YoutubePlaybackTracker", "trackWatchTime： " + f + ", " + f2);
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
        return ((YoutubePlaybackTracker$doWatchTimeTrack$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
