package com.tencent.shadow.core.runtime;

import android.annotation.TargetApi;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
/* loaded from: classes.dex */
public class ShadowPendingIntent {
    public static PendingIntent getActivity(Context context, int i6, Intent intent, int i7) {
        return getActivity(context, i6, intent, i7, null);
    }

    public static PendingIntent getBroadcast(Context context, int i6, Intent intent, int i7) {
        ShadowContext shadowContext;
        Intent registerReceiver;
        if ((context instanceof ShadowContext) && intent.getComponent() != null && (registerReceiver = SenderBroadcastReceiver.Companion.registerReceiver((shadowContext = (ShadowContext) context), intent)) != null) {
            context = shadowContext.getBaseContext();
            intent = registerReceiver;
        }
        return PendingIntent.getBroadcast(context, i6, intent, i7);
    }

    public static PendingIntent getService(Context context, int i6, Intent intent, int i7) {
        return PendingIntent.getService(context, i6, intent, i7);
    }

    @TargetApi(CommonUtils.DEVICE_STATE_VENDORINTERNAL)
    public static PendingIntent getActivity(Context context, int i6, Intent intent, int i7, Bundle bundle) {
        if ((context instanceof ShadowContext) && intent.getComponent() != null) {
            ShadowContext shadowContext = (ShadowContext) context;
            if (shadowContext.getPendingIntentConverter() != null) {
                intent = shadowContext.getPendingIntentConverter().convertPluginActivityIntent(intent);
            }
            context = shadowContext.getBaseContext();
        }
        return PendingIntent.getActivity(context, i6, intent, i7, bundle);
    }
}
