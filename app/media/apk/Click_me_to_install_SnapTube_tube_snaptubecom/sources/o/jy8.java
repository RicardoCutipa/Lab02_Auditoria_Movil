package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public final class jy8 {
    public static final jy8 a = new jy8();

    public final void a(String str, String str2) {
        cr3.f(str, "action");
        new ReportPropertyBuilder().setEventName("Trigger").setAction(str).setProperty("content_url", str2).reportEvent();
    }
}
