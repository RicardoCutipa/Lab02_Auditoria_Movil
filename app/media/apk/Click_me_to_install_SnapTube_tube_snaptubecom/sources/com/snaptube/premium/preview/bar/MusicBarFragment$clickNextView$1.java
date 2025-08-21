package com.snaptube.premium.preview.bar;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.az3;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.jv2;
import o.m03;
import o.nc0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.preview.bar.MusicBarFragment$clickNextView$1", f = "MusicBarFragment.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MusicBarFragment$clickNextView$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ MusicBarData $musicBarData;
    int label;
    final /* synthetic */ MusicBarFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBarFragment$clickNextView$1(MusicBarFragment musicBarFragment, MusicBarData musicBarData, Continuation<? super MusicBarFragment$clickNextView$1> continuation) {
        super(2, continuation);
        this.this$0 = musicBarFragment;
        this.$musicBarData = musicBarData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MusicBarFragment$clickNextView$1(this.this$0, this.$musicBarData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object u3;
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
            PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_MUSIC_BAR_NEXT;
            if (m03.b0().b(playerGuideAdPos)) {
                String h0 = this.this$0.m3().b0().h0();
                IPlayerGuide b0 = m03.b0();
                az3.a aVar = az3.a;
                cr3.e(playerGuideAdPos, AdFbPostKey.AD_POS);
                if (h0 == null) {
                    h0 = this.$musicBarData.getFilePath();
                }
                b0.h(playerGuideAdPos, aVar.k(playerGuideAdPos, h0, nc0.d(0L)), null);
            } else {
                MusicBarFragment musicBarFragment = this.this$0;
                MusicBarData musicBarData = this.$musicBarData;
                this.label = 1;
                u3 = musicBarFragment.u3(musicBarData, this);
                if (u3 == f) {
                    return f;
                }
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MusicBarFragment$clickNextView$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
