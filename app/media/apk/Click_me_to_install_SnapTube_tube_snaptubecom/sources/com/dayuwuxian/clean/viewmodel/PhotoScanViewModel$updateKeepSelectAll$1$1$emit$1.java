package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1", f = "PhotoScanViewModel.kt", i = {0, 1}, l = {648, 649}, m = "emit", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhotoScanViewModel$updateKeepSelectAll$1.AnonymousClass1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1(PhotoScanViewModel$updateKeepSelectAll$1.AnonymousClass1 anonymousClass1, Continuation<? super PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(false, this);
    }
}
