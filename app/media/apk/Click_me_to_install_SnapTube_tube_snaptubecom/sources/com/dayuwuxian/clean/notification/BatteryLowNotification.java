package com.dayuwuxian.clean.notification;

import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.dayuwuxian.clean.R$drawable;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import kotlin.jvm.internal.Ref$BooleanRef;
import o.cr3;
import o.d61;
import o.dr0;
import o.ib8;
import o.ir0;
import o.nn1;
import o.yd0;
import o.zd0;
/* loaded from: classes2.dex */
public final class BatteryLowNotification {
    public static final BatteryLowNotification a = new BatteryLowNotification();

    public final NotificationCompat.e c() {
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        CleanNotification cleanNotification = CleanNotification.BATTERY_DRAINING;
        PendingIntent b = dr0.b(appContext, cleanNotification);
        String string = GlobalConfig.getAppContext().getResources().getString(R$string.battery_notification1_title);
        cr3.e(string, "getAppContext().resource…tery_notification1_title)");
        String string2 = GlobalConfig.getAppContext().getResources().getString(R$string.battery_freeze_hint2_);
        cr3.e(string2, "getAppContext().resource…ng.battery_freeze_hint2_)");
        Context appContext2 = GlobalConfig.getAppContext();
        cr3.e(appContext2, "getAppContext()");
        NotificationCompat.e n = cleanNotification.builder(appContext2).p(string).o(string2).x(ib8.a(GlobalConfig.getAppContext(), ContextCompat.getDrawable(GlobalConfig.getAppContext(), R$drawable.ic_battery_low))).n(b);
        cr3.e(n, "BATTERY_DRAINING\n      .…tentIntent(pendingIntent)");
        return n;
    }

    public final boolean d() {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        yd0.b(null, new BatteryLowNotification$checkAndShowNotify$1(ref$BooleanRef, null), 1, null);
        if (!ref$BooleanRef.element) {
            return false;
        }
        ir0.c("battery_saver_run_out_show");
        GlobalConfig.setLastBatteryLowHNotifyShowTime(System.currentTimeMillis());
        NotificationCompat.e c = c();
        CleanNotification cleanNotification = CleanNotification.BATTERY_DRAINING;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        cleanNotification.notify(appContext, c);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        if (((java.lang.Number) r9).intValue() <= 9) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.dayuwuxian.clean.notification.BatteryLowNotification$checkIfShow$1
            if (r0 == 0) goto L13
            r0 = r9
            com.dayuwuxian.clean.notification.BatteryLowNotification$checkIfShow$1 r0 = (com.dayuwuxian.clean.notification.BatteryLowNotification$checkIfShow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.dayuwuxian.clean.notification.BatteryLowNotification$checkIfShow$1 r0 = new com.dayuwuxian.clean.notification.BatteryLowNotification$checkIfShow$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.c.b(r9)
            goto L61
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L31:
            kotlin.c.b(r9)
            com.dayuwuxian.clean.notification.CleanNotification r9 = com.dayuwuxian.clean.notification.CleanNotification.BATTERY_DRAINING
            boolean r9 = r9.canNotify()
            if (r9 == 0) goto L6c
            com.dayuwuxian.clean.util.BatteryUtil r9 = com.dayuwuxian.clean.util.BatteryUtil.a
            int r9 = r9.l()
            r2 = 20
            if (r9 > r2) goto L6c
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = o.xp0.l()
            long r4 = r4 - r6
            int r9 = com.wandoujia.base.config.GlobalConfig.getBatteryCleanInterval()
            long r6 = (long) r9
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 < 0) goto L6c
            r0.label = r3
            java.lang.Object r9 = com.dayuwuxian.clean.util.BatteryUtil.o(r0)
            if (r9 != r1) goto L61
            return r1
        L61:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0 = 9
            if (r9 <= r0) goto L6c
            goto L6d
        L6c:
            r3 = 0
        L6d:
            java.lang.Boolean r9 = o.nc0.a(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.notification.BatteryLowNotification.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void f() {
        zd0.d(d61.a(nn1.b()), null, null, new BatteryLowNotification$showNotify$1(null), 3, null);
    }
}
