package com.snaptube.premium.onlineconfig;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import o.pf7;
/* loaded from: classes4.dex */
public class SnapTubeOnlineConfigScheduleReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("phoenix.intent.action.CHECK_ONLINE_CONFIG".equals(intent.getAction())) {
            pf7.b().d("OnlineConfigScheduleReceive");
            pf7.c();
        }
    }
}
