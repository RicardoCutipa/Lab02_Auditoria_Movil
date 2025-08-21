package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
/* loaded from: classes3.dex */
public abstract class la1 {
    public static final void a(String str, String str2, int i, long j) {
        cr3.f(str, "action");
        cr3.f(str2, "from");
        new ReportPropertyBuilder().setEventName("DownloaderGuide").setAction(str).setProperty("type", Integer.valueOf(i)).setProperty("from", str2).setProperty("exposure_time", Long.valueOf(j)).reportEvent();
    }
}
