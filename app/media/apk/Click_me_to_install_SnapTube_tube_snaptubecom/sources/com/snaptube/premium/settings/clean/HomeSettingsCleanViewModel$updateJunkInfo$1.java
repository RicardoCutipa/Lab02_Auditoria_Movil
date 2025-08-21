package com.snaptube.premium.settings.clean;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel", f = "HomeSettingsCleanViewModel.kt", i = {0, 0}, l = {470, 474}, m = "updateJunkInfo", n = {"this", "largeJunkInfoSize"}, s = {"L$0", "J$0"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$updateJunkInfo$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HomeSettingsCleanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$updateJunkInfo$1(HomeSettingsCleanViewModel homeSettingsCleanViewModel, Continuation<? super HomeSettingsCleanViewModel$updateJunkInfo$1> continuation) {
        super(continuation);
        this.this$0 = homeSettingsCleanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.O0(null, this);
    }
}
