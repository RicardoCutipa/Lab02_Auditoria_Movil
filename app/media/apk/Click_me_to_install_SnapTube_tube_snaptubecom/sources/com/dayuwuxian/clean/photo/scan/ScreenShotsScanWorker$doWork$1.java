package com.dayuwuxian.clean.photo.scan;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.ScreenShotsScanWorker", f = "ScreenShotsScanWorker.kt", i = {}, l = {25}, m = "doWork", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ScreenShotsScanWorker$doWork$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenShotsScanWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenShotsScanWorker$doWork$1(ScreenShotsScanWorker screenShotsScanWorker, Continuation<? super ScreenShotsScanWorker$doWork$1> continuation) {
        super(continuation);
        this.this$0 = screenShotsScanWorker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
