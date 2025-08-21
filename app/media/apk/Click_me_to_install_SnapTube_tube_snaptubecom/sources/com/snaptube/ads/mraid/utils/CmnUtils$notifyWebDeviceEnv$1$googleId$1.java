package com.snaptube.ads.mraid.utils;

import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "", "kotlin.jvm.PlatformType", "<anonymous>", "(Lo/c61;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ads.mraid.utils.CmnUtils$notifyWebDeviceEnv$1$googleId$1", f = "CmnUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CmnUtils$notifyWebDeviceEnv$1$googleId$1 extends SuspendLambda implements jv2 {
    int label;

    public CmnUtils$notifyWebDeviceEnv$1$googleId$1(Continuation<? super CmnUtils$notifyWebDeviceEnv$1$googleId$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CmnUtils$notifyWebDeviceEnv$1$googleId$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            return GlobalConfig.getGAID();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super String> continuation) {
        return ((CmnUtils$notifyWebDeviceEnv$1$googleId$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
