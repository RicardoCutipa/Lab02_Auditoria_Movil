package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes3.dex */
public final class os7 {
    public static final os7 a = new os7();

    public final void a(boolean z) {
        String str;
        nf3 eventName = new ReportPropertyBuilder().setEventName("Click");
        if (z) {
            str = "check_subtitle";
        } else {
            str = "uncheck_subtitle";
        }
        eventName.setAction(str).reportEvent();
    }

    public final void b() {
        new ReportPropertyBuilder().setEventName("Exposure").setAction("subtitle_detail").reportEvent();
    }
}
