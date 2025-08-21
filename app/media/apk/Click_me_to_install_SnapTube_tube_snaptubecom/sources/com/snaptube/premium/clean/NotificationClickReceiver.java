package com.snaptube.premium.clean;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.dayuwuxian.clean.notification.CleanNotification;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import o.ar0;
import o.g6;
import o.ir0;
import o.nf3;
import o.xj7;
import o.xp0;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/clean/NotificationClickReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "Lo/dd8;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "", "isPercent", "b", "(Z)V", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class NotificationClickReceiver extends BroadcastReceiver {
    public final void a(Context context, Intent intent) {
        String action = intent.getAction();
        Intent intent2 = null;
        if (action != null) {
            switch (action.hashCode()) {
                case -1672715719:
                    if (action.equals("phoenix.intent.action.SELDOM_APP_NOTIFY")) {
                        intent2 = NavigationManager.k(context, "low_frequency_notification_entrance", CleanBaseActivity.h);
                        break;
                    }
                    break;
                case -1518285184:
                    if (action.equals("phoenix.intent.action.APP_MANAGER_NOTIFICATION")) {
                        intent2 = NavigationManager.k(context, "app_manager_notification_entrance", CleanBaseActivity.h);
                        break;
                    }
                    break;
                case -934123712:
                    if (action.equals("phoenix.intent.action.BATTERY_CHARGING_NOTIFY")) {
                        intent2 = NavigationManager.j(context, "recharge_notification_entrance");
                        break;
                    }
                    break;
                case -767222191:
                    if (action.equals("phoenix.intent.action.WHATSAPP_NOTIFY")) {
                        intent2 = NavigationManager.v(context, "notification");
                        break;
                    }
                    break;
                case -308725406:
                    if (action.equals("phoenix.intent.action.TOOL_BAR_SETTING")) {
                        NotificationToolBarHelper.Companion.s(NotificationToolBarHelper.a, false, 1, null);
                        break;
                    }
                    break;
                case 617239620:
                    if (action.equals("phoenix.intent.action.CLEAN_NOTIFY")) {
                        intent2 = NavigationManager.s(context, "clean_from_notify");
                        break;
                    }
                    break;
                case 733248835:
                    if (action.equals("phoenix.intent.action.LARGE_FILE_NOTIFY")) {
                        intent2 = NavigationManager.n(context, "large_files_found_notification_entrance");
                        break;
                    }
                    break;
                case 1050042027:
                    if (action.equals("phoenix.intent.action.BATTERY_LOW_NOTIFY")) {
                        intent2 = NavigationManager.j(context, "run_out_notification_entrance");
                        break;
                    }
                    break;
                case 1119620522:
                    if (action.equals("phoenix.intent.action.BOOST_NOTIFY")) {
                        intent2 = NavigationManager.k(context, "boost_from_notify", CleanBaseActivity.f);
                        break;
                    }
                    break;
            }
        }
        xj7.a.d(intent2);
        if (intent2 != null) {
            intent2.putExtra("is_back_to_business_home", true);
            NavigationManager.q1(context, intent2);
        }
    }

    public final void b(boolean z) {
        String str;
        nf3 eventName = ReportPropertyBuilder.e().setEventName("Clean");
        if (z) {
            str = "storage_percent";
        } else {
            str = "junk_size";
        }
        nf3 action = eventName.setProperty("type", str).setAction("whatsapp_cleaner_notification_click");
        ProductionEnv.debugLog("SpecialClean", action.toString());
        action.reportEvent();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        boolean z = false;
        if (action != null) {
            switch (action.hashCode()) {
                case -1672715719:
                    if (action.equals("phoenix.intent.action.SELDOM_APP_NOTIFY")) {
                        CleanNotification.SELDOM_APP_CLEAN.onNotificationClicked();
                        ir0.c("seldom_used_notifcation_click");
                        break;
                    }
                    break;
                case -1518285184:
                    if (action.equals("phoenix.intent.action.APP_MANAGER_NOTIFICATION")) {
                        CleanNotification.APP_MANAGER.onNotificationClicked();
                        ir0.c("app_manager_notification_click");
                        break;
                    }
                    break;
                case -934123712:
                    if (action.equals("phoenix.intent.action.BATTERY_CHARGING_NOTIFY")) {
                        CleanNotification.CHARGING_BATTERY_SAVER.onNotificationClicked();
                        ir0.c("battery_saver_recharge_click");
                        break;
                    }
                    break;
                case -767222191:
                    if (action.equals("phoenix.intent.action.WHATSAPP_NOTIFY")) {
                        CleanNotification.WHATSAPP_CLEAN.onNotificationClicked();
                        b(intent.getBooleanExtra("isPercent", false));
                        break;
                    }
                    break;
                case 617239620:
                    if (action.equals("phoenix.intent.action.CLEAN_NOTIFY")) {
                        CleanNotification.CLEAN_JUNK.onNotificationClicked();
                        ar0.r("clean_notification_click");
                        break;
                    }
                    break;
                case 733248835:
                    if (action.equals("phoenix.intent.action.LARGE_FILE_NOTIFY")) {
                        CleanNotification.CLEAN_LARGE_FILE.onNotificationClicked();
                        ir0.c("large_files_found_popup_click");
                        ir0.F("large_files_found_notification_entrance");
                        break;
                    }
                    break;
                case 1050042027:
                    if (action.equals("phoenix.intent.action.BATTERY_LOW_NOTIFY")) {
                        CleanNotification.BATTERY_DRAINING.onNotificationClicked();
                        ir0.c("battery_saver_run_out_click");
                        break;
                    }
                    break;
                case 1119620522:
                    if (action.equals("phoenix.intent.action.BOOST_NOTIFY")) {
                        CleanNotification.PHONE_BOOST.onNotificationClicked();
                        ar0.r("boost_notification_click");
                        break;
                    }
                    break;
            }
        }
        a(context, intent);
        xp0.u0(((g6.d() instanceof ExploreActivity) || (g6.d() instanceof CleanBaseActivity)) ? true : true);
    }
}
