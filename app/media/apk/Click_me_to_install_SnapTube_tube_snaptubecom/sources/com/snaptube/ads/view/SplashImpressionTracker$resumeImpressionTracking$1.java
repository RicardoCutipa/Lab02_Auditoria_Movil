package com.snaptube.ads.view;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.tu2;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.view.SplashImpressionTracker$resumeImpressionTracking$1", f = "SplashImpressionTracker.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class SplashImpressionTracker$resumeImpressionTracking$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ long $remainingMillis;
    int label;
    final /* synthetic */ SplashImpressionTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashImpressionTracker$resumeImpressionTracking$1(long j, SplashImpressionTracker splashImpressionTracker, Continuation<? super SplashImpressionTracker$resumeImpressionTracking$1> continuation) {
        super(2, continuation);
        this.$remainingMillis = j;
        this.this$0 = splashImpressionTracker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SplashImpressionTracker$resumeImpressionTracking$1(this.$remainingMillis, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        tu2 tu2Var;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            long j = this.$remainingMillis;
            this.label = 1;
            if (yi1.a(j, this) == f) {
                return f;
            }
        }
        this.this$0.g = true;
        tu2Var = this.this$0.c;
        tu2Var.invoke();
        this.this$0.k();
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SplashImpressionTracker$resumeImpressionTracking$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
