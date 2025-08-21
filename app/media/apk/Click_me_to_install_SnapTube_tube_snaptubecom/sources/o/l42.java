package o;

import android.util.Log;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.util.Map;
/* loaded from: classes4.dex */
public final class l42 {
    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        return Log.getStackTraceString(th);
    }

    public static void b(String str, String str2, Throwable th, Map map) {
        if (th == null) {
            return;
        }
        Throwable a = x18.a(th);
        nf3 action = ReportPropertyBuilder.e().setEventName("AppError").setAction(str);
        StringBuilder sb = new StringBuilder();
        if (a == null) {
            sb.append(th.getCause());
            sb.append(";");
            sb.append(th.getMessage());
        } else {
            sb.append(th.getCause());
            sb.append(";");
            sb.append(a.getCause());
            sb.append(";");
            sb.append(th.getMessage());
        }
        action.setProperty("error", sb.toString()).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, a(a)).setProperty("event_url", str2).b(map).reportEvent();
    }
}
