package com.snaptube.premium.preview.audio;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.snaptube.premium.localplay.DynamicLyricFragment;
import com.snaptube.premium.log.model.DismissReason;
import com.snaptube.premium.preview.guide.PlaylistGuideFragment;
import com.snaptube.premium.preview.video.LocalPlaybackViewModel;
import com.snaptube.premium.views.CommonPopupView;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment$showPlaylistGuide$1", f = "AudioPreviewFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment$showPlaylistGuide$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ LocalPlaybackViewModel.b $guideParams;
    int label;
    final /* synthetic */ AudioPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewFragment$showPlaylistGuide$1(AudioPreviewFragment audioPreviewFragment, LocalPlaybackViewModel.b bVar, Continuation<? super AudioPreviewFragment$showPlaylistGuide$1> continuation) {
        super(2, continuation);
        this.this$0 = audioPreviewFragment;
        this.$guideParams = bVar;
    }

    public static final void h(AudioPreviewFragment audioPreviewFragment, DismissReason dismissReason) {
        audioPreviewFragment.O4(1.0f);
        audioPreviewFragment.E = null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPreviewFragment$showPlaylistGuide$1(this.this$0, this.$guideParams, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PlaylistGuideFragment playlistGuideFragment;
        boolean z;
        String str;
        int d4;
        PlaylistGuideFragment playlistGuideFragment2;
        BottomSheetBehavior m4;
        BottomSheetBehavior m42;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            DynamicLyricFragment.a aVar = DynamicLyricFragment.y;
            FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
            cr3.e(childFragmentManager, "childFragmentManager");
            if (!aVar.b(childFragmentManager)) {
                playlistGuideFragment = this.this$0.E;
                if (playlistGuideFragment == null) {
                    z = this.this$0.P;
                    if (z) {
                        str = this.this$0.j4();
                    } else {
                        str = "music_detail";
                    }
                    String str2 = str;
                    this.this$0.P = false;
                    AudioPreviewFragment audioPreviewFragment = this.this$0;
                    PlaylistGuideFragment.a aVar2 = PlaylistGuideFragment.A;
                    String b = this.$guideParams.b();
                    d4 = this.this$0.d4();
                    Bundle bundle = new Bundle();
                    bundle.putString("trigger_pos", this.$guideParams.a());
                    dd8 dd8Var = dd8.a;
                    PlaylistGuideFragment a = aVar2.a(true, b, d4, str2, bundle);
                    final AudioPreviewFragment audioPreviewFragment2 = this.this$0;
                    a.U2(new CommonPopupView.g() { // from class: com.snaptube.premium.preview.audio.a
                        @Override // com.snaptube.premium.views.CommonPopupView.g
                        public final void H0(DismissReason dismissReason) {
                            AudioPreviewFragment$showPlaylistGuide$1.h(AudioPreviewFragment.this, dismissReason);
                        }
                    });
                    audioPreviewFragment.E = a;
                    playlistGuideFragment2 = this.this$0.E;
                    if (playlistGuideFragment2 != null) {
                        playlistGuideFragment2.show(this.this$0.getChildFragmentManager(), "playlist_guide");
                    }
                    this.this$0.O4(0.9f);
                    m4 = this.this$0.m4();
                    if (m4.g0() == 3) {
                        m42 = this.this$0.m4();
                        m42.A0(4);
                    }
                }
                return dd8.a;
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AudioPreviewFragment$showPlaylistGuide$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
