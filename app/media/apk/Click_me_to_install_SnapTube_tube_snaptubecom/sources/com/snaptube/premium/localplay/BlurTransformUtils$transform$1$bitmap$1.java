package com.snaptube.premium.localplay;

import android.content.Context;
import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.ta0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Landroid/graphics/Bitmap;", "<anonymous>", "(Lo/c61;)Landroid/graphics/Bitmap;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.localplay.BlurTransformUtils$transform$1$bitmap$1", f = "BlurTransformUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class BlurTransformUtils$transform$1$bitmap$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $radius;
    final /* synthetic */ Bitmap $toTransform;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlurTransformUtils$transform$1$bitmap$1(Context context, Bitmap bitmap, int i, Continuation<? super BlurTransformUtils$transform$1$bitmap$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$toTransform = bitmap;
        this.$radius = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BlurTransformUtils$transform$1$bitmap$1(this.$context, this.$toTransform, this.$radius, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            try {
                return ta0.f(com.bumptech.glide.a.c(this.$context).f(), this.$toTransform, this.$radius);
            } catch (Throwable unused) {
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super Bitmap> continuation) {
        return ((BlurTransformUtils$transform$1$bitmap$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
