package com.snaptube.player_guide.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.j;
import com.snaptube.premium.NavigationManager;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import o.vc0;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/snaptube/player_guide/broadcast/NotificationLaunchAppReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lo/dd8;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class NotificationLaunchAppReceiver extends BroadcastReceiver {
    public static final a a = new a(null);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(String str) {
            cr3.f(str, "packageName");
            Intent intent = new Intent("phoenix.intent.action.notification.launch");
            intent.putExtra(CampaignEx.JSON_KEY_PACKAGE_NAME, str);
            intent.putExtra("app_start_pos_new", "notification_apk");
            return intent;
        }

        public final void b(Context context) {
            cr3.f(context, "context");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("phoenix.intent.action.notification.launch");
            vc0.a(context.getApplicationContext(), new NotificationLaunchAppReceiver(), intentFilter, 2);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final Intent a(String str) {
        return a.a(str);
    }

    public static final void b(Context context) {
        a.b(context);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!cr3.a("phoenix.intent.action.notification.launch", str)) {
            return;
        }
        j.f("guide_apk_install_succeed", "click");
        String stringExtra = intent.getStringExtra(CampaignEx.JSON_KEY_PACKAGE_NAME);
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        NavigationManager.v1(context, stringExtra);
    }
}
