package com.snaptube.ads.infomobi.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import o.yl3;
/* loaded from: classes3.dex */
public class InitReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (TextUtils.equals("com.snaptube.ads.infomobi.TRY_INIT", intent.getAction())) {
            yl3.e(context.getApplicationContext());
        }
    }
}
