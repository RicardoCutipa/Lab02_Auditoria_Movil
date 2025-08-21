package o;

import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.log.counter.EventCounterManager;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import java.io.File;
import java.util.Map;
/* loaded from: classes4.dex */
public class es1 {
    public static void a(nf3 nf3Var) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null && externalStorageDirectory.exists()) {
            long x = di2.x(externalStorageDirectory.getAbsolutePath());
            nf3Var.setProperty("internal_total_storage_size", Long.valueOf(b(x))).setProperty("used_internal_storage_size", Long.valueOf(b(x - di2.y(externalStorageDirectory.getAbsolutePath()))));
        }
    }

    public static long b(long j) {
        return (j / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
    }

    public static void c(String str, boolean z, long j) {
        String str2;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        nf3 property = reportPropertyBuilder.setEventName("Click").setAction("change_download_path").setProperty("position_source", str);
        if (z) {
            str2 = "internal_storage";
        } else {
            str2 = "sd_card";
        }
        property.setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str2);
        a(reportPropertyBuilder);
        if (j >= 0) {
            reportPropertyBuilder.setProperty("total_scan_size", Long.valueOf(b(j)));
        }
        reportPropertyBuilder.reportEvent();
    }

    public static void d(long j) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Clean").setAction("click_clean_entrance").setProperty("position_source", "download_no_enough_space_popup");
        a(reportPropertyBuilder);
        if (j >= 0) {
            reportPropertyBuilder.setProperty("total_scan_size", Long.valueOf(b(j)));
        }
        reportPropertyBuilder.reportEvent();
    }

    public static void e() {
        new ReportPropertyBuilder().setEventName("Click").setAction("download_path_entance").setProperty("position_source", "setting").reportEvent();
    }

    public static void f(long j, String str) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Exposure").setAction("download_no_enough_space_popup");
        a(reportPropertyBuilder);
        if (j >= 0) {
            reportPropertyBuilder.setProperty("total_scan_size", Long.valueOf(b(j)));
        }
        reportPropertyBuilder.setProperty("position_source", str);
        reportPropertyBuilder.reportEvent();
    }

    public static void g() {
        new ReportPropertyBuilder().setEventName("Click").setProperty("action", "sd_card_remove").reportEvent();
    }

    public static void h(String str, boolean z) {
        String str2;
        nf3 eventName = new ReportPropertyBuilder().setEventName("Task");
        if (z) {
            str2 = "vault";
        } else {
            str2 = "normal";
        }
        eventName.setProperty("type", str2).setAction(str).reportEvent();
    }

    public static void i(TaskInfo taskInfo, String str) {
        String str2;
        String str3;
        TaskInfo.ContentType contentType = taskInfo.B;
        if (contentType == null) {
            contentType = TaskInfo.ContentType.UNKNOWN;
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        nf3 property = reportPropertyBuilder.setEventName("Task").setAction(str).setProperty("is_private_content", Boolean.valueOf(Config.m().matches(taskInfo.n())));
        if (taskInfo.G) {
            str2 = "vault";
        } else {
            str2 = "normal";
        }
        nf3 property2 = property.setProperty("type", str2).setProperty("category", taskInfo.e()).setProperty("format_tag", bw2.k(taskInfo.p)).setProperty("video_duration", Long.valueOf(taskInfo.s)).setProperty("content_url", taskInfo.n()).setProperty("file_type", contentType.name()).setProperty("title", taskInfo.k).setProperty("scenes", taskInfo.q()).setProperty("fail_times", Integer.valueOf(taskInfo.C)).setProperty("file_extension", di2.C(taskInfo.i())).setProperty("is_snaptube_internal", Boolean.valueOf(taskInfo.D())).setProperty("arg3", taskInfo.Y).setProperty(SiteExtractLog.INFO_HOST, og8.j(taskInfo.n())).setProperty("content_source", taskInfo.I).setProperty("video_source", taskInfo.J).setProperty("position_source", taskInfo.V).setProperty("file_plan_project", TaskInfoDBUtils.C(taskInfo)).setProperty("is_fast_download", Boolean.valueOf(taskInfo.e0)).setProperty("is_batch_download", Boolean.valueOf(taskInfo.f0)).setProperty("is_playlist_list_batch_download", Boolean.valueOf(taskInfo.c0));
        if (gb9.i(taskInfo.n())) {
            str3 = "shorts_video";
        } else {
            str3 = "non_shorts_video";
        }
        property2.setProperty("ytb_content_type", str3);
        if (!TextUtils.isEmpty(taskInfo.l0)) {
            reportPropertyBuilder.addAllProperties(taskInfo.l0);
        }
        if (!TextUtils.isEmpty(taskInfo.b0)) {
            reportPropertyBuilder.setProperty("playlist_id", taskInfo.m()).setProperty("list_url", taskInfo.b0).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, taskInfo.a0);
        }
        if (!TextUtils.isEmpty(taskInfo.L)) {
            reportPropertyBuilder.setProperty("guide_app_installed", Boolean.valueOf(ho3.k(PhoenixApplication.y(), taskInfo.L)));
        }
        Map o2 = taskInfo.o();
        if (o2 != null) {
            for (Map.Entry entry : o2.entrySet()) {
                reportPropertyBuilder.setProperty((String) entry.getKey(), entry.getValue());
            }
        }
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
            AdLogV2Event l = AdLogAttributionCache.j().l(aVar.getPackageName());
            if (l != null) {
                l.setAction(AdLogV2Action.AD_DOWNLOAD_START);
                com.snaptube.ads_log_v2.b.g().j(l);
                h27.c(l.getOriginalAdString());
            }
            reportPropertyBuilder.addAllProperties(taskInfo.y);
            reportPropertyBuilder.setProperty("guide_app_installed", Boolean.valueOf(ho3.k(PhoenixApplication.y(), aVar.getPackageName())));
        }
        if (TextUtils.equals(str, "start")) {
            reportPropertyBuilder.setProperty("inside_download_count", Integer.valueOf(EventCounterManager.a("inside_download").getCount())).setProperty("outside_download_count", Integer.valueOf(EventCounterManager.a("outside_download").getCount()));
        }
        if (gb9.p(taskInfo.n())) {
            reportPropertyBuilder.setProperty("content_id", gb9.f(taskInfo.n()));
        }
        bo6.K().g(reportPropertyBuilder);
    }

    public static void j(TaskInfo taskInfo) {
        i(taskInfo, "auto_retry_new_dir");
    }

    public static void k(TaskInfo taskInfo) {
        i(taskInfo, "manual_retry_new_dir");
    }

    public static void l(TaskInfo taskInfo) {
        i(taskInfo, "start");
    }

    public static void m(String str, String str2, String str3) {
        n(str, str2, str3, null);
    }

    public static void n(String str, String str2, String str3, String str4) {
        new ReportPropertyBuilder().setEventName("Task").setAction(str).setProperty("position_source", str3).setProperty("content_url", str2).setProperty(SiteExtractLog.INFO_HOST, og8.j(str2)).setProperty("is_support", Boolean.valueOf(PhoenixApplication.N().e(str2))).setProperty("arg3", og8.q(str2)).setProperty("from", str4).reportEvent();
    }
}
