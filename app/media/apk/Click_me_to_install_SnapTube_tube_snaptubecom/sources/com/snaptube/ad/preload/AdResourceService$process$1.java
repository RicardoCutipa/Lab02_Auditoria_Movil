package com.snaptube.ad.preload;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService", f = "AdResourceService.kt", i = {0, 1, 1, 1}, l = {248, 274}, m = "process", n = {"$this$process", "this", "$this$process", "validDuration"}, s = {"L$0", "L$0", "L$1", "J$0"})
/* loaded from: classes3.dex */
public final class AdResourceService$process$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdResourceService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResourceService$process$1(AdResourceService adResourceService, Continuation<? super AdResourceService$process$1> continuation) {
        super(continuation);
        this.this$0 = adResourceService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object N;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        N = this.this$0.N(null, 0L, false, this);
        return N;
    }
}
