package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$1$1", f = "PhotoScanViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2}, l = {184, 186, 187, 188}, m = "emit", n = {"this", "normalHeaderList", "transferList", "preViewPhotoHeader", "this", "transferList", "preViewPhotoHeader", "this", "preViewPhotoHeader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhotoScanViewModel.AnonymousClass1.C02001 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$1$1$emit$1(PhotoScanViewModel.AnonymousClass1.C02001 c02001, Continuation<? super PhotoScanViewModel$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c02001;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
