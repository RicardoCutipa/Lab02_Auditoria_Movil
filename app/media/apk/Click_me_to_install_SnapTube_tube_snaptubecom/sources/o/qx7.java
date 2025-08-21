package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public class qx7 {
    public static void a(String str) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("Task").setAction(str));
    }

    public static void b(String str, String str2, boolean z) {
        new ReportPropertyBuilder().setEventName("Task").setAction("download_button_click").setProperty("position_source", str).setProperty(SiteExtractLog.INFO_HOST, str2).setProperty("is_playlist_list_batch_download", Boolean.valueOf(z)).reportEvent();
    }
}
