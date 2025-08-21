package o;

import android.content.Context;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.Map;
/* loaded from: classes4.dex */
public class l04 {
    public static zf3 a(Context context) {
        return ((j10) fb1.a(context.getApplicationContext())).K0();
    }

    public static void b(Context context, String str, String str2) {
        c(context, "try_launch", str, str2, null);
    }

    public static void c(Context context, String str, String str2, String str3, Map map) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Launch");
        reportPropertyBuilder.setAction(str);
        reportPropertyBuilder.setProperty("target_package_name", str2);
        reportPropertyBuilder.setProperty("position_source", str3);
        if (map != null) {
            reportPropertyBuilder.setProperty("server_tag", map.get("server_tag"));
            reportPropertyBuilder.setProperty("content_id", map.get("content_id"));
        }
        a(context).g(reportPropertyBuilder);
    }
}
