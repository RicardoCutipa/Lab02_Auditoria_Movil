package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class k3 {
    public static final k3 a = new k3();

    public static final void c(String str) {
        a.b("enter_login_page", str);
    }

    public static final void d(String str) {
        a.b("click_login_button", str);
    }

    public static final void e(String str) {
        a.b("logout", str);
    }

    public static final void f(String str) {
        a.b("login_success", str);
    }

    public final void a(String str, String str2) {
        ProductionEnv.debugLog("AccountTrackHelper", str + ": " + str2);
    }

    public final void b(String str, String str2) {
        a(str, str2);
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Account");
        e.setAction(str);
        e.setProperty("from", str2);
        e.setProperty("platform", "youtube");
        e.reportEvent();
    }
}
