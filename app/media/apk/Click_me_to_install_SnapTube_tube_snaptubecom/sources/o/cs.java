package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public final class cs {
    public static final cs a = new cs();

    public final void a(String str) {
        cr3.f(str, "packageName");
        new ReportPropertyBuilder().setEventName("Click").setAction("application_uninstall_questionnaire_notification_click").setProperty("arg3", str).reportEvent();
    }

    public final void b(String str) {
        cr3.f(str, "packageName");
        new ReportPropertyBuilder().setEventName("Exposure").setAction("application_uninstall_questionnaire_notification_show").setProperty("arg3", str).reportEvent();
    }
}
