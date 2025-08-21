package o;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.TrackerBuilder;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.Random;
/* loaded from: classes3.dex */
public class s68 {
    public static final Random a = new Random();

    public static String a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        if (TextUtils.isEmpty(stackTraceString)) {
            return th.toString();
        }
        return stackTraceString;
    }

    public static Throwable b(Throwable th) {
        while (th != null && th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    public static void c(String str, String str2, long j) {
        if (a.nextInt(100) > 0) {
            return;
        }
        new TrackerBuilder().setEvent("Api").setAction("inner_end").setProperty("signature", "YouTubeDataEngine").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str).setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty("position_source", str2).report();
    }

    public static void d(String str, String str2, String str3, long j, Throwable th) {
        if (a.nextInt(100) > 0) {
            return;
        }
        Throwable b = b(th);
        new TrackerBuilder().setEvent("Api").setAction("inner_fail").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str).setProperty("signature", "YouTubeDataEngine").setProperty("error_json", str3).setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, a(b)).setProperty("position_source", str2).setProperty("error_no", b.getLocalizedMessage()).report();
    }

    public static void e(String str, Throwable th, String str2, long j) {
        if (!b45.b(nx5.a())) {
            c(str, str2, j);
        }
        d(str, str2, null, j, th);
    }
}
