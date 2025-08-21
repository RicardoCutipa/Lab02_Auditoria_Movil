package com.snaptube.premium.preview.audio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.preview.audio.AudioPreviewFragment", f = "AudioPreviewFragment.kt", i = {0, 0, 0}, l = {728}, m = "updateLyricsWithLimitedLines", n = {"this", "source", "lineSpaceExtra"}, s = {"L$0", "L$1", "F$0"})
/* loaded from: classes4.dex */
public final class AudioPreviewFragment$updateLyricsWithLimitedLines$1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AudioPreviewFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioPreviewFragment$updateLyricsWithLimitedLines$1(AudioPreviewFragment audioPreviewFragment, Continuation<? super AudioPreviewFragment$updateLyricsWithLimitedLines$1> continuation) {
        super(continuation);
        this.this$0 = audioPreviewFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object a5;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        a5 = this.this$0.a5(null, this);
        return a5;
    }
}
