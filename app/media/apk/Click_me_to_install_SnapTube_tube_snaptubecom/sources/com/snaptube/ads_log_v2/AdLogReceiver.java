package com.snaptube.ads_log_v2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class AdLogReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        String dataString;
        boolean z;
        String str = null;
        if (intent == null) {
            action = null;
        } else {
            action = intent.getAction();
        }
        if (intent == null) {
            dataString = null;
        } else {
            dataString = intent.getDataString();
        }
        ProductionEnv.d("AdLogReceiver", "receive : " + action + " : " + dataString);
        if (intent != null && intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
            z = true;
        } else {
            z = false;
        }
        if (TextUtils.equals(action, "android.intent.action.PACKAGE_ADDED") && !z) {
            if (!TextUtils.isEmpty(dataString)) {
                str = dataString.replace("package:", "").trim();
            }
            if (!TextUtils.isEmpty(str)) {
                AdLogAttributionCache.j().m(str, false);
            }
        }
    }
}
