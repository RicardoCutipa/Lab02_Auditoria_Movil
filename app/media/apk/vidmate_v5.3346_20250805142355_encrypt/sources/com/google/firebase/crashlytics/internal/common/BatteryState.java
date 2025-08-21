package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
/* loaded from: classes.dex */
class BatteryState {

    /* renamed from: a  reason: collision with root package name */
    public final Float f496a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f497b;

    public BatteryState(Float f6, boolean z5) {
        this.f497b = z5;
        this.f496a = f6;
    }

    public static BatteryState get(Context context) {
        Float f6 = null;
        Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z5 = false;
        if (registerReceiver != null) {
            int intExtra = registerReceiver.getIntExtra("status", -1);
            if (intExtra != -1 && (intExtra == 2 || intExtra == 5)) {
                z5 = true;
            }
            int intExtra2 = registerReceiver.getIntExtra("level", -1);
            int intExtra3 = registerReceiver.getIntExtra("scale", -1);
            if (intExtra2 != -1 && intExtra3 != -1) {
                f6 = Float.valueOf(intExtra2 / intExtra3);
            }
        }
        return new BatteryState(f6, z5);
    }

    public Float getBatteryLevel() {
        return this.f496a;
    }

    public int getBatteryVelocity() {
        Float f6;
        if (this.f497b && (f6 = this.f496a) != null) {
            if (f6.floatValue() < 0.99d) {
                return 2;
            }
            return 3;
        }
        return 1;
    }
}
