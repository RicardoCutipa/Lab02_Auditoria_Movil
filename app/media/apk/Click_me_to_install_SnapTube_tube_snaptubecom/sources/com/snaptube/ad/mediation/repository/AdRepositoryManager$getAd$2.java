package com.snaptube.ad.mediation.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.ad.mediation.repository.AdRepositoryManager", f = "AdRepositoryManager.kt", i = {0}, l = {Token.SETELEM_OP}, m = "getAd", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class AdRepositoryManager$getAd$2 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AdRepositoryManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRepositoryManager$getAd$2(AdRepositoryManager adRepositoryManager, Continuation<? super AdRepositoryManager$getAd$2> continuation) {
        super(continuation);
        this.this$0 = adRepositoryManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k(null, 0L, this);
    }
}
