package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes4.dex */
public abstract class ph6 {
    public static final void a(String str) {
        cr3.f(str, "action");
        new ReportPropertyBuilder().setEventName("Click").setAction(str).reportEvent();
    }
}
