package com.dayuwuxian.clean.ui.photo;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.SimilarPhotoFragment$subscribeViewModel$1$1", f = "SimilarPhotoFragment.kt", i = {0}, l = {Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE}, m = "emit", n = {"this"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class SimilarPhotoFragment$subscribeViewModel$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SimilarPhotoFragment$subscribeViewModel$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarPhotoFragment$subscribeViewModel$1$1$emit$1(SimilarPhotoFragment$subscribeViewModel$1$1 similarPhotoFragment$subscribeViewModel$1$1, Continuation<? super SimilarPhotoFragment$subscribeViewModel$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = similarPhotoFragment$subscribeViewModel$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
