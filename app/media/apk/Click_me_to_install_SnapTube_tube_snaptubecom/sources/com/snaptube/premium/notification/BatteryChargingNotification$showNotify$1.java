package com.snaptube.premium.notification;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.ir0;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.notification.BatteryChargingNotification$showNotify$1", f = "BatteryChargingNotification.kt", i = {}, l = {25, 27}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class BatteryChargingNotification$showNotify$1 extends SuspendLambda implements jv2 {
    Object L$0;
    Object L$1;
    int label;

    public BatteryChargingNotification$showNotify$1(Continuation<? super BatteryChargingNotification$showNotify$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new BatteryChargingNotification$showNotify$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CleanNotification cleanNotification;
        Object c;
        Context context;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    context = (Context) this.L$1;
                    cleanNotification = (CleanNotification) this.L$0;
                    c.b(obj);
                    cleanNotification.notify(context, (NotificationCompat.e) obj);
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
        } else {
            c.b(obj);
            BatteryChargingNotification batteryChargingNotification = BatteryChargingNotification.a;
            this.label = 1;
            obj = batteryChargingNotification.d(this);
            if (obj == f) {
                return f;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            ir0.c("battery_saver_recharge_show");
            cleanNotification = CleanNotification.CHARGING_BATTERY_SAVER;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            BatteryChargingNotification batteryChargingNotification2 = BatteryChargingNotification.a;
            this.L$0 = cleanNotification;
            this.L$1 = appContext;
            this.label = 2;
            c = batteryChargingNotification2.c(this);
            if (c == f) {
                return f;
            }
            context = appContext;
            obj = c;
            cleanNotification.notify(context, (NotificationCompat.e) obj);
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((BatteryChargingNotification$showNotify$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
