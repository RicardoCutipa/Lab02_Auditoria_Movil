package com.snaptube.premium.localplay;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.vu2;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.localplay.BlurTransformUtils$transform$1", f = "BlurTransformUtils.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class BlurTransformUtils$transform$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ vu2 $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ int $radius;
    final /* synthetic */ Bitmap $toTransform;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurTransformUtils$transform$1(vu2 vu2Var, Context context, Bitmap bitmap, int i, Continuation<? super BlurTransformUtils$transform$1> continuation) {
        super(2, continuation);
        this.$callback = vu2Var;
        this.$context = context;
        this.$toTransform = bitmap;
        this.$radius = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BlurTransformUtils$transform$1(this.$callback, this.$context, this.$toTransform, this.$radius, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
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
            CoroutineDispatcher a = nn1.a();
            BlurTransformUtils$transform$1$bitmap$1 blurTransformUtils$transform$1$bitmap$1 = new BlurTransformUtils$transform$1$bitmap$1(this.$context, this.$toTransform, this.$radius, null);
            this.label = 1;
            obj = xd0.g(a, blurTransformUtils$transform$1$bitmap$1, this);
            if (obj == f) {
                return f;
            }
        }
        this.$callback.invoke((Bitmap) obj);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((BlurTransformUtils$transform$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
