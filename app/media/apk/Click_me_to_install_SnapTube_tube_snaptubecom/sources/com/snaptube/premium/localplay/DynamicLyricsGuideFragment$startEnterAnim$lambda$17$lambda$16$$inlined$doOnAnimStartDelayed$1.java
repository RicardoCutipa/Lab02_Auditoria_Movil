package com.snaptube.premium.localplay;

import android.os.Bundle;
import android.view.View;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.preview.guide.view.PlayGuideButton;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V", "com/snaptube/premium/localplay/DynamicLyricsGuideFragment$doOnAnimStartDelayed$1"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.localplay.DynamicLyricsGuideFragment$startEnterAnim$lambda$17$lambda$16$$inlined$doOnAnimStartDelayed$1", f = "DynamicLyricsGuideFragment.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nDynamicLyricsGuideFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicLyricsGuideFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricsGuideFragment$doOnAnimStartDelayed$1\n+ 2 DynamicLyricsGuideFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricsGuideFragment\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,349:1\n274#2:350\n275#2,11:353\n262#3,2:351\n*S KotlinDebug\n*F\n+ 1 DynamicLyricsGuideFragment.kt\ncom/snaptube/premium/localplay/DynamicLyricsGuideFragment\n*L\n274#1:351,2\n*E\n"})
/* loaded from: classes4.dex */
public final class DynamicLyricsGuideFragment$startEnterAnim$lambda$17$lambda$16$$inlined$doOnAnimStartDelayed$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ long $delay;
    int label;
    final /* synthetic */ DynamicLyricsGuideFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicLyricsGuideFragment$startEnterAnim$lambda$17$lambda$16$$inlined$doOnAnimStartDelayed$1(long j, Continuation continuation, DynamicLyricsGuideFragment dynamicLyricsGuideFragment) {
        super(2, continuation);
        this.$delay = j;
        this.this$0 = dynamicLyricsGuideFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DynamicLyricsGuideFragment$startEnterAnim$lambda$17$lambda$16$$inlined$doOnAnimStartDelayed$1(this.$delay, continuation, this.this$0);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IPlayerGuide c3;
        String str;
        IPlayerGuide c32;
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
            this.label = 1;
            if (yi1.a(this.$delay + 30, this) == f) {
                return f;
            }
        }
        PlayGuideButton playGuideButton = this.this$0.a3().l;
        cr3.e(playGuideButton, "binding.playGuideButton");
        playGuideButton.setVisibility(0);
        c3 = this.this$0.c3();
        PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC;
        View view = this.this$0.getView();
        Boolean a = nc0.a(true);
        DynamicLyricsGuideFragment dynamicLyricsGuideFragment = this.this$0;
        Bundle arguments = dynamicLyricsGuideFragment.getArguments();
        if (arguments != null) {
            str = arguments.getString("from");
        } else {
            str = null;
        }
        c3.t(playerGuideAdPos, view, a, DynamicLyricsGuideFragment.e3(dynamicLyricsGuideFragment, str, null, 2, null));
        PlayGuideButton playGuideButton2 = this.this$0.a3().l;
        cr3.e(playGuideButton2, "binding.playGuideButton");
        c32 = this.this$0.c3();
        cr3.e(playerGuideAdPos, "AD_POS_AUDIO_FULL_SCREEN_LYRIC");
        PlayGuideButton.d(playGuideButton2, c32, playerGuideAdPos, this.this$0, null, 8, null);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((DynamicLyricsGuideFragment$startEnterAnim$lambda$17$lambda$16$$inlined$doOnAnimStartDelayed$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
