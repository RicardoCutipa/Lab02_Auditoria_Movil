package o;

import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class m97 {
    public static final m97 a = new m97();

    public static final void a(String str) {
        String str2 = str + "/shorts_video_detail";
        zf3 K = bo6.K();
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("$AppViewScreen");
        K.h(str2, reportPropertyBuilder.setProperty("$url", str2));
        ProductionEnv.d("ShortsPlayReporter", "reportSettingScreenExposure pageUrl = " + str2);
    }
}
