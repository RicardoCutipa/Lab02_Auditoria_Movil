package com.dayuwuxian.clean.photo.scan;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.PhotoMediaStoreScanWorker", f = "PhotoMediaStoreScanWorker.kt", i = {}, l = {26}, m = "doWork", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoMediaStoreScanWorker$doWork$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhotoMediaStoreScanWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoMediaStoreScanWorker$doWork$1(PhotoMediaStoreScanWorker photoMediaStoreScanWorker, Continuation<? super PhotoMediaStoreScanWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = photoMediaStoreScanWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
