package com.snaptube.premium.notification;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.notification.BatteryChargingNotification", f = "BatteryChargingNotification.kt", i = {}, l = {35}, m = "checkIfShow", n = {}, s = {})
/* loaded from: classes4.dex */
public final class BatteryChargingNotification$checkIfShow$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BatteryChargingNotification this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryChargingNotification$checkIfShow$1(BatteryChargingNotification batteryChargingNotification, Continuation<? super BatteryChargingNotification$checkIfShow$1> continuation) {
        super(continuation);
        this.this$0 = batteryChargingNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object d;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        d = this.this$0.d(this);
        return d;
    }
}
