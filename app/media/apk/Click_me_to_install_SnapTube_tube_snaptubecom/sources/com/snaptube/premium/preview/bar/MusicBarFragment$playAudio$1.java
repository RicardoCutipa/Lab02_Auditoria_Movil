package com.snaptube.premium.preview.bar;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.preview.bar.MusicBarFragment", f = "MusicBarFragment.kt", i = {0, 0, 0}, l = {246}, m = "playAudio", n = {"this", "musicBarData", "playWhenReady"}, s = {"L$0", "L$1", "Z$0"})
/* loaded from: classes4.dex */
public final class MusicBarFragment$playAudio$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MusicBarFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBarFragment$playAudio$1(MusicBarFragment musicBarFragment, Continuation<? super MusicBarFragment$playAudio$1> continuation) {
        super(continuation);
        this.this$0 = musicBarFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object w3;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        w3 = this.this$0.w3(null, false, this);
        return w3;
    }
}
