package o;

import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.io.IOException;
/* loaded from: classes3.dex */
public final class fp1 {
    public static final fp1 a = new fp1();

    public static final void b(final String str, final String str2, final m73 m73Var, final IOException iOException, final String str3, final boolean z) {
        cr3.f(str, "nextHost");
        cr3.f(m73Var, "url");
        cr3.f(iOException, "exception");
        cr3.f(str3, "backupHostListStr");
        o18.h(new Runnable() { // from class: o.ep1
            @Override // java.lang.Runnable
            public final void run() {
                fp1.c(str2, m73Var, iOException, str, str3, z);
            }
        });
    }

    public static final void c(String str, m73 m73Var, IOException iOException, String str2, String str3, boolean z) {
        String str4;
        cr3.f(m73Var, "$url");
        cr3.f(iOException, "$exception");
        cr3.f(str2, "$nextHost");
        cr3.f(str3, "$backupHostListStr");
        nf3 property = ReportPropertyBuilder.e().setEventName("TimeStatistics").setAction("host_change").setProperty("server_ip", str).setProperty("event_url", m73Var.toString()).setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, m73Var.d());
        fp1 fp1Var = a;
        nf3 property2 = property.setProperty("error", fp1Var.d(iOException));
        Throwable cause = iOException.getCause();
        if (cause != null) {
            str4 = fp1Var.d(cause);
        } else {
            str4 = null;
        }
        property2.setProperty("cause", str4).setProperty(SiteExtractLog.INFO_HOST, m73Var.i()).setProperty("arg1", str2).setProperty("arg3", str3).setProperty("arg_bool", Boolean.valueOf(z)).reportEvent();
    }

    public final String d(Throwable th) {
        String simpleName = th.getClass().getSimpleName();
        String message = th.getMessage();
        return simpleName + ": " + message;
    }
}
