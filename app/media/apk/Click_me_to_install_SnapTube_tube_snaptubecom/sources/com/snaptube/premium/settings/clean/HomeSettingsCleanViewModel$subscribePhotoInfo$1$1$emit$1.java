package com.snaptube.premium.settings.clean;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$subscribePhotoInfo$1$1", f = "HomeSettingsCleanViewModel.kt", i = {0, 0, 1}, l = {593, 397}, m = "emit", n = {"infos", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HomeSettingsCleanViewModel$subscribePhotoInfo$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1(HomeSettingsCleanViewModel$subscribePhotoInfo$1$1 homeSettingsCleanViewModel$subscribePhotoInfo$1$1, Continuation<? super HomeSettingsCleanViewModel$subscribePhotoInfo$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = homeSettingsCleanViewModel$subscribePhotoInfo$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
