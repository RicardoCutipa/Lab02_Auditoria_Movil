package com.snaptube.ads.selfbuild;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.ads.selfbuild.request.model.api.Notification;
import com.snaptube.base.BaseService;
import o.d03;
import o.l04;
/* loaded from: classes3.dex */
public class AdRedirectService extends BaseService {

    /* loaded from: classes3.dex */
    public enum Source {
        NOTIFICATION("notification");
        
        public final String name;

        Source(String str) {
            this.name = str;
        }
    }

    public static Intent c(Context context, String str, Notification notification) {
        if (context != null && !TextUtils.isEmpty(str) && notification != null) {
            Intent intent = new Intent(context, AdRedirectService.class);
            intent.putExtra(CampaignEx.JSON_KEY_PACKAGE_NAME, str);
            intent.putExtra("source", Source.NOTIFICATION.name);
            intent.putExtra("data", d03.h(notification));
            return intent;
        }
        return null;
    }

    private void d(Intent intent) {
        Notification notification;
        if (intent == null) {
            return;
        }
        if (TextUtils.equals(Source.NOTIFICATION.name, intent.getStringExtra("source"))) {
            String stringExtra = intent.getStringExtra(CampaignEx.JSON_KEY_PACKAGE_NAME);
            Intent intent2 = null;
            try {
                notification = (Notification) d03.c(intent.getStringExtra("data"), new TypeToken<Notification>() { // from class: com.snaptube.ads.selfbuild.AdRedirectService.1
                }.getType());
            } catch (Throwable unused) {
                notification = null;
            }
            if (notification != null) {
                boolean z = true;
                try {
                    intent2 = Intent.parseUri(notification.clickIntent, 1);
                } catch (Throwable unused2) {
                }
                if (intent2 == null) {
                    intent2 = getApplicationContext().getPackageManager().getLaunchIntentForPackage(stringExtra);
                } else {
                    z = false;
                }
                if (intent2 != null) {
                    intent2.addFlags(268435456);
                    try {
                        getApplicationContext().startActivity(intent2);
                        if (z) {
                            l04.b(getApplicationContext(), stringExtra, "ad_notification");
                        }
                    } catch (Exception unused3) {
                    }
                    AdNotificationManager.d().l("click", notification);
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        d(intent);
        return 2;
    }
}
