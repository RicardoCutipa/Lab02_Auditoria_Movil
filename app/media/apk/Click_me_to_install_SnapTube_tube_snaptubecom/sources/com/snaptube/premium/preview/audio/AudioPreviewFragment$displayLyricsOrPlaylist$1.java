package com.snaptube.premium.preview.audio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.snaptube.premium.lyric.model.LyricsInfo;
import com.snaptube.premium.preview.log.PreviewTracker;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.wh7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/snaptube/premium/lyric/model/LyricsInfo;", "it", "Lo/dd8;", "<anonymous>", "(Lcom/snaptube/premium/lyric/model/LyricsInfo;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment$displayLyricsOrPlaylist$1", f = "AudioPreviewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAudioPreviewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioPreviewFragment.kt\ncom/snaptube/premium/preview/audio/AudioPreviewFragment$displayLyricsOrPlaylist$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,927:1\n260#2:928\n262#2,2:929\n*S KotlinDebug\n*F\n+ 1 AudioPreviewFragment.kt\ncom/snaptube/premium/preview/audio/AudioPreviewFragment$displayLyricsOrPlaylist$1\n*L\n704#1:928\n705#1:929,2\n*E\n"})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment$displayLyricsOrPlaylist$1 extends SuspendLambda implements jv2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewFragment$displayLyricsOrPlaylist$1(AudioPreviewFragment audioPreviewFragment, Continuation<? super AudioPreviewFragment$displayLyricsOrPlaylist$1> continuation) {
        super(2, continuation);
        this.this$0 = audioPreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AudioPreviewFragment$displayLyricsOrPlaylist$1 audioPreviewFragment$displayLyricsOrPlaylist$1 = new AudioPreviewFragment$displayLyricsOrPlaylist$1(this.this$0, continuation);
        audioPreviewFragment$displayLyricsOrPlaylist$1.L$0 = obj;
        return audioPreviewFragment$displayLyricsOrPlaylist$1;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@Nullable LyricsInfo lyricsInfo, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewFragment$displayLyricsOrPlaylist$1) create(lyricsInfo, continuation)).invokeSuspend(dd8.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        boolean z2;
        int i;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            LyricsInfo lyricsInfo = (LyricsInfo) this.L$0;
            ConstraintLayout constraintLayout = this.this$0.n4().u;
            cr3.e(constraintLayout, "binding.lyricBox");
            boolean z3 = true;
            if (constraintLayout.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            ConstraintLayout constraintLayout2 = this.this$0.n4().u;
            cr3.e(constraintLayout2, "binding.lyricBox");
            if (lyricsInfo != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            constraintLayout2.setVisibility(i);
            AudioPreviewFragment audioPreviewFragment = this.this$0;
            if (lyricsInfo != null) {
                z3 = false;
            }
            audioPreviewFragment.t4(z3);
            if (lyricsInfo != null && !z) {
                PreviewTracker.b.b("music_detail_full_lyrics_card_exposure", wh7.a.i(lyricsInfo.d())).i();
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
