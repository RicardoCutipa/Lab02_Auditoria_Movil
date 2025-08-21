package com.snaptube.premium.notification;

import com.google.android.gms.common.internal.BaseGmsClient;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.notification.BatteryChargingNotification", f = "BatteryChargingNotification.kt", i = {0, 0}, l = {46}, m = "buildNotification", n = {BaseGmsClient.KEY_PENDING_INTENT, "contentTitle"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
public final class BatteryChargingNotification$buildNotification$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BatteryChargingNotification this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatteryChargingNotification$buildNotification$1(BatteryChargingNotification batteryChargingNotification, Continuation<? super BatteryChargingNotification$buildNotification$1> continuation) {
        super(continuation);
        this.this$0 = batteryChargingNotification;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object c;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        c = this.this$0.c(this);
        return c;
    }
}
