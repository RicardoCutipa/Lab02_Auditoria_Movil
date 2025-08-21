package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes3.dex */
public class jo5 {
    public static void a(String str, String str2, String str3, String str4) {
        new ReportPropertyBuilder().setEventName("Permission").setAction(str).setProperty("permission_name", str2).setProperty("type", str3).setProperty("position_source", str4).reportEvent();
    }

    public static void b(String str, String str2) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Dialog").setAction(str).setProperty("type", str2);
        reportPropertyBuilder.reportEvent();
    }

    public static void c(String str, String str2, String str3) {
        new ReportPropertyBuilder().setEventName("Permission").setAction("permission_allow").setProperty("permission_name", str).setProperty("type", str2).setProperty("position_source", str3).reportEvent();
    }

    public static void d(String str, String str2, String str3) {
        new ReportPropertyBuilder().setEventName("Permission").setAction("permission_cancel").setProperty("permission_name", str).setProperty("type", str2).setProperty("position_source", str3).reportEvent();
    }

    public static void e(String str, String str2, String str3) {
        new ReportPropertyBuilder().setEventName("Permission").setAction("permission_request").setProperty("permission_name", str).setProperty("type", str2).setProperty("position_source", str3).reportEvent();
    }

    public static void f(boolean z, String str, String str2, String str3) {
        String str4;
        if (!z) {
            str4 = "permission_denied";
        } else {
            str4 = "permission_granted";
        }
        new ReportPropertyBuilder().setEventName("Permission").setAction(str4).setProperty("permission_name", str).setProperty("type", str2).setProperty("position_source", str3).reportEvent();
    }
}
