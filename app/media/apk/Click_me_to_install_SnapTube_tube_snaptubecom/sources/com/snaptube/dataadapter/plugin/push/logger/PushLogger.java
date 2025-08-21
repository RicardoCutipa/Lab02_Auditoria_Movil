package com.snaptube.dataadapter.plugin.push.logger;

import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.util.MIUIUtil;
import o.nx5;
/* loaded from: classes3.dex */
public class PushLogger {
    private static final String KEY_PLUGIN_PUSH_LAST_CLICK_TIME = "plugin_push_last_click_time";
    private static final String KEY_PLUGIN_PUSH_LAST_CLICK_URL = "plugin_push_last_click_url";
    private static final String PLUGIN_PUSH_PREFERENCE_NAME = "plugin_push";

    private void reportPushEvent(String str, String str2, String str3) {
        reportPushEvent(str, str2, str3, null);
    }

    public static void trackYTBPClick(String str) {
        nx5.a().getSharedPreferences(PLUGIN_PUSH_PREFERENCE_NAME, 0).edit().putString(KEY_PLUGIN_PUSH_LAST_CLICK_URL, str).putLong(KEY_PLUGIN_PUSH_LAST_CLICK_TIME, System.currentTimeMillis()).commit();
    }

    public void trackArrive(String str, String str2) {
        reportPushEvent(str, str2, "arrive");
    }

    public void trackMIUIDisable(String str) {
        if (MIUIUtil.isMIUI()) {
            reportPushEvent(str, null, "disable_by_miui", MIUIUtil.getMIUIInfo());
        }
    }

    public void trackPermissionDisable(String str, String str2) {
        reportPushEvent(str, str2, "permission_denied");
    }

    public void trackSettingDisable(String str, String str2) {
        reportPushEvent(str, str2, "setting_disabled");
    }

    public void trackShow(String str, String str2) {
        reportPushEvent(str, str2, "show");
    }

    private void reportPushEvent(String str, String str2, String str3, String str4) {
        IReportPropertyBuilder property = new ReportPropertyBuilder().setEventName("Push").setProperty("action", str3).setProperty("content_url", str2).setProperty("push_campaign_id", str);
        if (!TextUtils.isEmpty(str4)) {
            property.setProperty("extra_info", str4);
        }
        property.reportEvent();
    }
}
