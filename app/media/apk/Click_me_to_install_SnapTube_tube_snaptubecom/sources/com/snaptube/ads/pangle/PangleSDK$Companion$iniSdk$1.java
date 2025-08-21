package com.snaptube.ads.pangle;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.pangle.PangleSDK$Companion$iniSdk$1", f = "PangleSDK.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class PangleSDK$Companion$iniSdk$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PangleSDK$Companion$iniSdk$1(Context context, Continuation<? super PangleSDK$Companion$iniSdk$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PangleSDK$Companion$iniSdk$1(this.$context, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                Context context = this.$context;
                Result.a aVar = Result.Companion;
                PangleSDK b = PangleSDK.c.b(context);
                this.label = 1;
                obj = b.f(this);
                if (obj == f) {
                    return f;
                }
            }
            Result.m508constructorimpl(nc0.a(((Boolean) obj).booleanValue()));
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            Result.m508constructorimpl(c.a(th));
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PangleSDK$Companion$iniSdk$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
