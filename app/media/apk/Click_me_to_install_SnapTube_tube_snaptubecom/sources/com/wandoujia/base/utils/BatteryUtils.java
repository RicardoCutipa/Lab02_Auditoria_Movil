package com.wandoujia.base.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
/* loaded from: classes4.dex */
public class BatteryUtils extends BroadcastReceiver {
    public int a = 100;
    public int b = 100;
    public boolean c = false;

    private BatteryUtils() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z;
        if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
            this.a = intent.getExtras().getInt("level");
            this.b = intent.getExtras().getInt("scale");
            if (intent.getExtras().getInt("plugged", 0) != 0) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.c;
            if (z2 && !z) {
                this.c = false;
            } else if (!z2 && z) {
                this.c = true;
            }
        }
    }
}
