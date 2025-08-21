package com.snaptube.premium.shorts.preload;

import com.snaptube.exoplayer.impl.VideoDetailInfo;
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
@DebugMetadata(c = "com.snaptube.premium.shorts.preload.ShortsPreloadHelper$startPreloadTask$1", f = "ShortsPreloadHelper.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ShortsPreloadHelper$startPreloadTask$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ VideoDetailInfo $detailInfo;
    int label;
    final /* synthetic */ ShortsPreloadHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortsPreloadHelper$startPreloadTask$1(ShortsPreloadHelper shortsPreloadHelper, VideoDetailInfo videoDetailInfo, Continuation<? super ShortsPreloadHelper$startPreloadTask$1> continuation) {
        super(2, continuation);
        this.this$0 = shortsPreloadHelper;
        this.$detailInfo = videoDetailInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ShortsPreloadHelper$startPreloadTask$1(this.this$0, this.$detailInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d;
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
            ShortsPreloadHelper shortsPreloadHelper = this.this$0;
            VideoDetailInfo videoDetailInfo = this.$detailInfo;
            this.label = 1;
            d = shortsPreloadHelper.d(videoDetailInfo, this);
            if (d == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ShortsPreloadHelper$startPreloadTask$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
