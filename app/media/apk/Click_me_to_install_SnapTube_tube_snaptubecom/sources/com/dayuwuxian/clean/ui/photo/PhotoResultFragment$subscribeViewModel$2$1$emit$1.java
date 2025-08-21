package com.dayuwuxian.clean.ui.photo;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.ui.photo.PhotoResultFragment$subscribeViewModel$2$1", f = "PhotoResultFragment.kt", i = {0}, l = {233}, m = "emit", n = {"photoTotalAmount"}, s = {"I$0"})
/* loaded from: classes2.dex */
public final class PhotoResultFragment$subscribeViewModel$2$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhotoResultFragment$subscribeViewModel$2$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoResultFragment$subscribeViewModel$2$1$emit$1(PhotoResultFragment$subscribeViewModel$2$1 photoResultFragment$subscribeViewModel$2$1, Continuation<? super PhotoResultFragment$subscribeViewModel$2$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = photoResultFragment$subscribeViewModel$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(0, this);
    }
}
