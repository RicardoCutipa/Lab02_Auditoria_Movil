package com.snaptube.premium.preview.bar;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.preview.bar.MusicBarViewModel", f = "MusicBarViewModel.kt", i = {0}, l = {117}, m = "getLastPlayData", n = {"this"}, s = {"L$0"})
/* loaded from: classes4.dex */
public final class MusicBarViewModel$getLastPlayData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MusicBarViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicBarViewModel$getLastPlayData$1(MusicBarViewModel musicBarViewModel, Continuation<? super MusicBarViewModel$getLastPlayData$1> continuation) {
        super(continuation);
        this.this$0 = musicBarViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object X;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        X = this.this$0.X(this);
        return X;
    }
}
