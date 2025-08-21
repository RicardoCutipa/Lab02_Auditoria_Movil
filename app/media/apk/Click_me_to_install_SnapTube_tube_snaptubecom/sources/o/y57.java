package o;

import android.content.Context;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Arrays;
import o.fa5;
/* loaded from: classes4.dex */
public final class y57 {
    public static final y57 a = new y57();
    public static final ih3 b;

    static {
        PhoenixApplication B = PhoenixApplication.B();
        cr3.e(B, "getInstance()");
        b = tg8.a(B);
    }

    public static final String b() {
        ArrayList arrayList = new ArrayList();
        y57 y57Var = a;
        y57Var.a(arrayList, "download_progress_status", ac5.f("A_Channel_Id_Download_Progress"));
        y57Var.a(arrayList, "download_completed_status", ac5.f("B_Channel_Id_Download_Completed"));
        y57Var.a(arrayList, "likes_status", ac5.f("Channel_Id_Like"));
        y57Var.a(arrayList, "comments_status", ac5.f("Channel_Id_Comment"));
        y57Var.a(arrayList, "followers_status", ac5.f("Channel_Id_Follower"));
        y57Var.a(arrayList, "recommended_contents_status", ac5.f("Channel_Id_Push"));
        y57Var.a(arrayList, "tool_notification_status", ac5.f("Channel_Id_Cleaner"));
        y57Var.a(arrayList, "tool_bar_status", ac5.f("Channel_Id_Tools_Bar"));
        y57Var.a(arrayList, "homepage_theme_status", t57.f());
        String arrays = Arrays.toString(arrayList.toArray());
        cr3.e(arrays, "toString(configs.toArray())");
        return arrays;
    }

    public static final String c() {
        ArrayList arrayList = new ArrayList();
        Context appContext = GlobalConfig.getAppContext();
        y57 y57Var = a;
        fa5.a aVar = fa5.a;
        cr3.e(appContext, "context");
        y57Var.a(arrayList, "all_status", aVar.a(appContext));
        y57Var.a(arrayList, "snaptube_group_status", aVar.g(appContext));
        y57Var.a(arrayList, "download_and_play_status", aVar.e(appContext, STNotification.DOWNLOAD_AND_PLAY));
        y57Var.a(arrayList, "tools_bar_status", aVar.e(appContext, STNotification.TOOLS_BAR));
        y57Var.a(arrayList, "chats_and_comments_status", aVar.e(appContext, STNotification.CHATS));
        y57Var.a(arrayList, "likes_and_followers_status", aVar.e(appContext, STNotification.USER_INTERACTION));
        y57Var.a(arrayList, "tool_notification_status", aVar.e(appContext, STNotification.CLEANER));
        y57Var.a(arrayList, "recommended_contents_status", aVar.e(appContext, STNotification.PUSH));
        y57Var.a(arrayList, "snaptube_install_unknown_apps_status", no5.h(GlobalConfig.getAppContext()));
        String arrays = Arrays.toString(arrayList.toArray());
        cr3.e(arrays, "toString(configs.toArray())");
        return arrays;
    }

    public static final void f(boolean z) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        if (z) {
            str = "download_completed_on";
        } else {
            str = "download_completed_off";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportDownloadCompletedAction open = " + z);
    }

    public static final void g(boolean z) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        if (z) {
            str = "download_progress_on";
        } else {
            str = "download_progress_off";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportDownloadProgressAction open = " + z);
    }

    public static final void h(boolean z) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        reportPropertyBuilder.setAction("feedback_badge_exposure");
        reportPropertyBuilder.setProperty("is_have_guide_badge", Boolean.valueOf(z));
        reportPropertyBuilder.reportEvent();
    }

    public static final void j(boolean z) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        if (z) {
            str = "recommended_contents_on";
        } else {
            str = "recommended_contents_off";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportRecommendedContentsAction open = " + z);
    }

    public static final void r(String str) {
        cr3.f(str, "pageUrl");
        zf3 K = bo6.K();
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("$AppViewScreen");
        reportPropertyBuilder.setProperty("$url", str);
        reportPropertyBuilder.setProperty("from", "new_setting");
        K.h(str, reportPropertyBuilder.setProperty("youtube_login_status", Boolean.valueOf(b.d())));
        ProductionEnv.d("SettingsReporter", "reportSettingScreenExposure pageUrl = " + str);
    }

    public static final void s(boolean z) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        if (z) {
            str = "tool_notifications_on";
        } else {
            str = "tool_notifications_off";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportToolNotificationsAction open = " + z);
    }

    public static final void t(boolean z) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        if (z) {
            str = "use_tools_bar_on";
        } else {
            str = "use_tools_bar_off";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportToolsBarAction open = " + z);
    }

    public final void a(ArrayList arrayList, String str, boolean z) {
        arrayList.add(str + ": " + z);
    }

    public final void d(String str, String str2, boolean z) {
        cr3.f(str, "actionName");
        cr3.f(str2, "badgeType");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Clean");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.setProperty("position_source", "new_setting");
        reportPropertyBuilder.setProperty("is_have_guide_badge", Boolean.valueOf(z));
        reportPropertyBuilder.setProperty("guide_badge_type", str2);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportNightModeClick reportCleanClickAction = " + str);
    }

    public final void e(String str, String str2, boolean z) {
        cr3.f(str, "actionName");
        cr3.f(str2, "badgeType");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.setProperty("position_source", "new_setting");
        reportPropertyBuilder.setProperty("is_have_guide_badge", Boolean.valueOf(z));
        reportPropertyBuilder.setProperty("guide_badge_type", str2);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportNightModeClick reportCleanExposureAction = " + str);
    }

    public final void i(int i) {
        String str;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    str = "";
                } else {
                    str = "dark_theme_on";
                }
            } else {
                str = "dark_theme_off";
            }
        } else {
            str = "dark_theme_auto";
        }
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.reportEvent();
        ProductionEnv.d("SettingsReporter", "reportNightModeClick nightMode = " + i);
    }

    public final void k(int i) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_setting_recover_deleted_files_delete");
        reportPropertyBuilder.setProperty("get_meta_count", Integer.valueOf(i));
        reportPropertyBuilder.reportEvent();
    }

    public final void l() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_setting_recover_deleted_files_delete_entrance");
        reportPropertyBuilder.reportEvent();
    }

    public final void m(int i) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_setting_recover_deleted_files_confirm_popup_cancel");
        reportPropertyBuilder.setProperty("get_meta_count", Integer.valueOf(i));
        reportPropertyBuilder.reportEvent();
    }

    public final void n(int i) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_setting_recover_deleted_files_confirm_popup_confirm");
        reportPropertyBuilder.setProperty("get_meta_count", Integer.valueOf(i));
        reportPropertyBuilder.reportEvent();
    }

    public final void o(int i) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure");
        reportPropertyBuilder.setAction("setting_recover_deleted_files_confirm_popup");
        reportPropertyBuilder.setProperty("get_meta_count", Integer.valueOf(i));
        reportPropertyBuilder.reportEvent();
    }

    public final void p(int i, int i2) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_download_setting_page_download_again");
        if (i > 0) {
            reportPropertyBuilder.setProperty("music_task_amount", Integer.valueOf(i));
        }
        if (i2 > 0) {
            reportPropertyBuilder.setProperty("video_task_amount", Integer.valueOf(i2));
        }
        reportPropertyBuilder.reportEvent();
    }

    public final void q(String str) {
        cr3.f(str, "from");
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Click");
        reportPropertyBuilder.setAction("click_official_website");
        reportPropertyBuilder.setProperty("position_source", str);
        reportPropertyBuilder.reportEvent();
    }
}
