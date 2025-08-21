package com.snaptube.premium.preview.audio;

import com.snaptube.premium.lyric.model.LyricsInfo;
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
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snaptube/premium/lyric/model/LyricsInfo;", "it", "Lo/dd8;", "<anonymous>", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment$displayLyricsOrPlaylist$2", f = "AudioPreviewFragment.kt", i = {}, l = {716}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment$displayLyricsOrPlaylist$2 extends SuspendLambda implements jv2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewFragment$displayLyricsOrPlaylist$2(AudioPreviewFragment audioPreviewFragment, Continuation<? super AudioPreviewFragment$displayLyricsOrPlaylist$2> continuation) {
        super(2, continuation);
        this.this$0 = audioPreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AudioPreviewFragment$displayLyricsOrPlaylist$2 audioPreviewFragment$displayLyricsOrPlaylist$2 = new AudioPreviewFragment$displayLyricsOrPlaylist$2(this.this$0, continuation);
        audioPreviewFragment$displayLyricsOrPlaylist$2.L$0 = obj;
        return audioPreviewFragment$displayLyricsOrPlaylist$2;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull LyricsInfo lyricsInfo, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewFragment$displayLyricsOrPlaylist$2) create(lyricsInfo, continuation)).invokeSuspend(dd8.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object a5;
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
            AudioPreviewFragment audioPreviewFragment = this.this$0;
            this.label = 1;
            a5 = audioPreviewFragment.a5((LyricsInfo) this.L$0, this);
            if (a5 == f) {
                return f;
            }
        }
        return dd8.a;
    }
}
