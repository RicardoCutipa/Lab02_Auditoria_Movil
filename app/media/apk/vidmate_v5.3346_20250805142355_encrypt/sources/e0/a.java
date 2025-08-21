package e0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import x.h;
/* compiled from: BatteryChargingTracker.java */
/* loaded from: classes.dex */
public final class a extends c<Boolean> {
    static {
        h.b("BatteryChrgTracker");
    }

    public a(Context context, j0.a aVar) {
        super(context, aVar);
    }

    @Override // e0.d
    public final Object a() {
        int intExtra;
        Intent registerReceiver = this.f1166b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            h.a().getClass();
            return null;
        }
        boolean z5 = true;
        if (Build.VERSION.SDK_INT < 23 ? registerReceiver.getIntExtra("plugged", 0) == 0 : (intExtra = registerReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5) {
            z5 = false;
        }
        return Boolean.valueOf(z5);
    }

    @Override // e0.c
    public final IntentFilter e() {
        IntentFilter intentFilter = new IntentFilter();
        if (Build.VERSION.SDK_INT >= 23) {
            intentFilter.addAction("android.os.action.CHARGING");
            intentFilter.addAction("android.os.action.DISCHARGING");
        } else {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        return intentFilter;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r6.equals("android.intent.action.ACTION_POWER_DISCONNECTED") == false) goto L31;
     */
    @Override // e0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.content.Intent r6) {
        /*
            r5 = this;
            java.lang.String r6 = r6.getAction()
            if (r6 != 0) goto L7
            return
        L7:
            x.h r0 = x.h.a()
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r6
            java.lang.String r4 = "Received %s"
            java.lang.String.format(r4, r2)
            r0.getClass()
            int r0 = r6.hashCode()
            r2 = 3
            r4 = 2
            switch(r0) {
                case -1886648615: goto L44;
                case -54942926: goto L39;
                case 948344062: goto L2e;
                case 1019184907: goto L23;
                default: goto L22;
            }
        L22:
            goto L4c
        L23:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L2c
            goto L4c
        L2c:
            r3 = 3
            goto L4d
        L2e:
            java.lang.String r0 = "android.os.action.CHARGING"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L37
            goto L4c
        L37:
            r3 = 2
            goto L4d
        L39:
            java.lang.String r0 = "android.os.action.DISCHARGING"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L42
            goto L4c
        L42:
            r3 = 1
            goto L4d
        L44:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L4d
        L4c:
            r3 = -1
        L4d:
            if (r3 == 0) goto L68
            if (r3 == r1) goto L62
            if (r3 == r4) goto L5c
            if (r3 == r2) goto L56
            goto L6d
        L56:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r5.b(r6)
            goto L6d
        L5c:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r5.b(r6)
            goto L6d
        L62:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.b(r6)
            goto L6d
        L68:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            r5.b(r6)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.a.f(android.content.Intent):void");
    }
}
