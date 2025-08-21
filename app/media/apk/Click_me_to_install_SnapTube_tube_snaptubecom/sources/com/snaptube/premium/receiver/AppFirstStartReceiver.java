package com.snaptube.premium.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.d;
import com.snaptube.util.ProductionEnv;
import o.dq3;
/* loaded from: classes4.dex */
public class AppFirstStartReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ProductionEnv.d("UTM_SOURCE", "onReceive() intent = " + dq3.a(intent));
        if (intent != null && TextUtils.equals(intent.getAction(), "com.snaptube.premium.APP_FIRST_START") && TextUtils.equals(intent.getAction(), "com.dywx.growth.APP_FIRST_START")) {
            d.f(context, intent.getStringExtra(CampaignEx.JSON_KEY_PACKAGE_NAME));
        }
    }
}
