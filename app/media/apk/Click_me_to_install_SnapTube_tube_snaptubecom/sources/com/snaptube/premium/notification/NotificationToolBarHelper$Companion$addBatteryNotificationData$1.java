package com.snaptube.premium.notification;

import com.snaptube.premium.notification.NotificationToolBarHelper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.snaptube.premium.notification.NotificationToolBarHelper$Companion", f = "NotificationToolBarHelper.kt", i = {0, 0}, l = {535}, m = "addBatteryNotificationData", n = {"list", "context"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
public final class NotificationToolBarHelper$Companion$addBatteryNotificationData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NotificationToolBarHelper.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationToolBarHelper$Companion$addBatteryNotificationData$1(NotificationToolBarHelper.Companion companion, Continuation<? super NotificationToolBarHelper$Companion$addBatteryNotificationData$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object n;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        n = this.this$0.n(null, null, this);
        return n;
    }
}
