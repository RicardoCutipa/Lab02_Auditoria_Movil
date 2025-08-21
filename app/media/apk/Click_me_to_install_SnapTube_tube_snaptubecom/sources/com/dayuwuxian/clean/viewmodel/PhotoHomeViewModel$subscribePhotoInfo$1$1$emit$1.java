package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1", f = "PhotoHomeViewModel.kt", i = {0, 0, 1, 1, 2}, l = {135, 341, 137}, m = "emit", n = {"this", "infos", "infos", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
/* loaded from: classes2.dex */
public final class PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhotoHomeViewModel$subscribePhotoInfo$1.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1(PhotoHomeViewModel$subscribePhotoInfo$1.AnonymousClass1 anonymousClass1, Continuation<? super PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
