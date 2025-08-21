package com.snaptube.premium.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.services.AlarmService;
/* loaded from: classes4.dex */
public class ConnectivityChangedReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AlarmService.m(context, "CONNECTION_ACTION", com.snaptube.premium.alarm.AlarmService.class);
        ReceiverMonitor.d().j(context);
        ProductionEnv.debugLog("ReceiverManager", "ConnectivityChangedReceiver on receive.");
    }
}
