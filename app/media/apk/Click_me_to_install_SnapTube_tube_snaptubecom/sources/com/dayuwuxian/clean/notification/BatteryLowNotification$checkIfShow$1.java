package com.dayuwuxian.clean.notification;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.dayuwuxian.clean.notification.BatteryLowNotification", f = "BatteryLowNotification.kt", i = {}, l = {52}, m = "checkIfShow", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BatteryLowNotification$checkIfShow$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BatteryLowNotification this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryLowNotification$checkIfShow$1(BatteryLowNotification batteryLowNotification, Continuation<? super BatteryLowNotification$checkIfShow$1> continuation) {
        super(continuation);
        this.this$0 = batteryLowNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object e;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        e = this.this$0.e(this);
        return e;
    }
}
