package com.snaptube.premium.notification;

import o.d61;
import o.nn1;
import o.zd0;
/* loaded from: classes4.dex */
public final class BatteryChargingNotification {
    public static final BatteryChargingNotification a = new BatteryChargingNotification();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.snaptube.premium.notification.BatteryChargingNotification$buildNotification$1
            if (r0 == 0) goto L13
            r0 = r9
            com.snaptube.premium.notification.BatteryChargingNotification$buildNotification$1 r0 = (com.snaptube.premium.notification.BatteryChargingNotification$buildNotification$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.notification.BatteryChargingNotification$buildNotification$1 r0 = new com.snaptube.premium.notification.BatteryChargingNotification$buildNotification$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            java.lang.String r3 = "getAppContext()"
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 != r4) goto L3d
            int r1 = r0.I$0
            java.lang.Object r2 = r0.L$3
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.Object r4 = r0.L$2
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            java.lang.Object r5 = r0.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.L$0
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0
            kotlin.c.b(r9)
            goto L86
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L45:
            kotlin.c.b(r9)
            android.content.Context r9 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            o.cr3.e(r9, r3)
            com.dayuwuxian.clean.notification.CleanNotification r2 = com.dayuwuxian.clean.notification.CleanNotification.CHARGING_BATTERY_SAVER
            android.app.PendingIntent r9 = o.dr0.b(r9, r2)
            android.content.Context r2 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            android.content.res.Resources r2 = r2.getResources()
            r5 = 2131820702(0x7f11009e, float:1.9274126E38)
            java.lang.String r5 = r2.getString(r5)
            java.lang.String r2 = "getAppContext().resource…tery_notification2_title)"
            o.cr3.e(r5, r2)
            o.zp7 r2 = o.zp7.a
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r0.L$0 = r9
            r0.L$1 = r5
            r0.L$2 = r2
            r0.L$3 = r2
            r6 = 0
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r0 = com.dayuwuxian.clean.util.BatteryUtil.o(r0)
            if (r0 != r1) goto L81
            return r1
        L81:
            r4 = r2
            r1 = 0
            r7 = r0
            r0 = r9
            r9 = r7
        L86:
            r2[r1] = r9
            int r9 = r4.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r4, r9)
            java.lang.String r9 = java.lang.String.format(r5, r9)
            java.lang.String r1 = "format(...)"
            o.cr3.e(r9, r1)
            android.content.Context r1 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131820701(0x7f11009d, float:1.9274124E38)
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = "getAppContext().resource…ttery_notification2_hint)"
            o.cr3.e(r1, r2)
            com.dayuwuxian.clean.notification.CleanNotification r2 = com.dayuwuxian.clean.notification.CleanNotification.CHARGING_BATTERY_SAVER
            android.content.Context r4 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            o.cr3.e(r4, r3)
            androidx.core.app.NotificationCompat$e r2 = r2.builder(r4)
            androidx.core.app.NotificationCompat$e r9 = r2.p(r9)
            androidx.core.app.NotificationCompat$e r9 = r9.o(r1)
            android.content.Context r1 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            android.content.Context r2 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            r3 = 2131231289(0x7f080239, float:1.8078655E38)
            android.graphics.drawable.Drawable r2 = androidx.core.content.ContextCompat.getDrawable(r2, r3)
            android.graphics.Bitmap r1 = o.ib8.a(r1, r2)
            androidx.core.app.NotificationCompat$e r9 = r9.x(r1)
            androidx.core.app.NotificationCompat$e r9 = r9.n(r0)
            java.lang.String r0 = "CHARGING_BATTERY_SAVER.b…tentIntent(pendingIntent)"
            o.cr3.e(r9, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.notification.BatteryChargingNotification.c(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0069, code lost:
        if (com.dayuwuxian.clean.util.BatteryUtil.a.l() <= 20) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.snaptube.premium.notification.BatteryChargingNotification$checkIfShow$1
            if (r0 == 0) goto L13
            r0 = r9
            com.snaptube.premium.notification.BatteryChargingNotification$checkIfShow$1 r0 = (com.snaptube.premium.notification.BatteryChargingNotification$checkIfShow$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.notification.BatteryChargingNotification$checkIfShow$1 r0 = new com.snaptube.premium.notification.BatteryChargingNotification$checkIfShow$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.c.b(r9)
            goto L57
        L29:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L31:
            kotlin.c.b(r9)
            com.dayuwuxian.clean.notification.CleanNotification r9 = com.dayuwuxian.clean.notification.CleanNotification.CHARGING_BATTERY_SAVER
            boolean r9 = r9.canNotify()
            if (r9 == 0) goto L6c
            long r4 = java.lang.System.currentTimeMillis()
            long r6 = o.xp0.l()
            long r4 = r4 - r6
            int r9 = com.wandoujia.base.config.GlobalConfig.getBatteryCleanInterval()
            long r6 = (long) r9
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 < 0) goto L6c
            r0.label = r3
            java.lang.Object r9 = com.dayuwuxian.clean.util.BatteryUtil.o(r0)
            if (r9 != r1) goto L57
            return r1
        L57:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0 = 9
            if (r9 <= r0) goto L6c
            com.dayuwuxian.clean.util.BatteryUtil r9 = com.dayuwuxian.clean.util.BatteryUtil.a
            int r9 = r9.l()
            r0 = 20
            if (r9 > r0) goto L6c
            goto L6d
        L6c:
            r3 = 0
        L6d:
            java.lang.Boolean r9 = o.nc0.a(r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.notification.BatteryChargingNotification.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e() {
        zd0.d(d61.a(nn1.a()), null, null, new BatteryChargingNotification$showNotify$1(null), 3, null);
    }
}
