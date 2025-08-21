package com.snaptube.premium.preview.bar;

import kotlin.Metadata;
import kotlin.c;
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
@DebugMetadata(c = "com.snaptube.premium.preview.bar.MusicBarFragment$clickRootView$1", f = "MusicBarFragment.kt", i = {}, l = {174, 179}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class MusicBarFragment$clickRootView$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ MusicBarFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBarFragment$clickRootView$1(MusicBarFragment musicBarFragment, Continuation<? super MusicBarFragment$clickRootView$1> continuation) {
        super(2, continuation);
        this.this$0 = musicBarFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MusicBarFragment$clickRootView$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object w3;
        Object v3;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                this.this$0.t3();
            }
        } else {
            c.b(obj);
            MusicBarData musicBarData = (MusicBarData) this.this$0.m3().Z().getValue();
            if (musicBarData != null) {
                this.this$0.s3("click_play_bar", musicBarData);
                int mediaType = musicBarData.getMediaType();
                if (mediaType != 2) {
                    if (mediaType == 3) {
                        MusicBarFragment musicBarFragment = this.this$0;
                        this.label = 2;
                        v3 = musicBarFragment.v3(musicBarData, false, this);
                        if (v3 == f) {
                            return f;
                        }
                    }
                } else {
                    if (musicBarData.getFrom() != MusicBarDataFrom.PLAY) {
                        MusicBarFragment musicBarFragment2 = this.this$0;
                        this.label = 1;
                        w3 = musicBarFragment2.w3(musicBarData, false, this);
                        if (w3 == f) {
                            return f;
                        }
                    }
                    this.this$0.t3();
                }
            } else {
                return dd8.a;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((MusicBarFragment$clickRootView$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
