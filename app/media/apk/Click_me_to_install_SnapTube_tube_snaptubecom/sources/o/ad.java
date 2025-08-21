package o;

import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.NonFatalConsts;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class ad implements sc3 {
    @Inject
    gg3 a;

    /* loaded from: classes3.dex */
    public interface a {
        void r0(ad adVar);
    }

    public ad() {
        ((a) fb1.a(GlobalConfig.getAppContext())).r0(this);
    }

    @Override // o.sc3
    public void b(String str, String str2) {
        nf3 property = new ReportPropertyBuilder().setEventName("Api").setAction("start").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str).setProperty("signature", "YoutubeDataAdapter").setProperty("position_source", str2);
        if (Log.isLoggable("YoutubeDataAdapter", 2)) {
            Log.v("YoutubeDataAdapter", "logStart:" + property.build());
        }
        property.reportEvent();
    }

    @Override // o.sc3
    public void c(String str, String str2, long j, boolean z) {
        nf3 property = new ReportPropertyBuilder().setEventName("Api").setAction(TtmlNode.END).setProperty("signature", "YoutubeDataAdapter").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str).setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty("position_source", str2).setProperty("is_result_empty", Boolean.valueOf(z));
        if (TextUtils.equals(str, "getHomeContents")) {
            property.setProperty("arg_bool", Boolean.valueOf(d79.K0()));
        }
        if (Log.isLoggable("YoutubeDataAdapter", 2)) {
            Log.v("YoutubeDataAdapter", "logEnd:" + property.build());
        }
        property.reportEvent();
    }

    public final String d() {
        return System.currentTimeMillis() + "";
    }

    public String e(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        if (TextUtils.isEmpty(stackTraceString)) {
            return th.toString();
        }
        return stackTraceString;
    }

    public final Throwable f(Throwable th) {
        while (th != null && th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    public void g(String str, String str2, String str3, String str4, long j, Throwable th) {
        Throwable f = f(th);
        String d = d();
        String localizedMessage = f.getLocalizedMessage();
        if (TextUtils.isEmpty(localizedMessage)) {
            localizedMessage = "empty_" + f.getClass().getSimpleName();
        }
        nf3 property = new ReportPropertyBuilder().setEventName("Api").setAction("fail").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str).setProperty("signature", "YoutubeDataAdapter").setProperty("error_json", str4).setProperty(IntentUtil.DURATION, Long.valueOf(j)).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, e(f)).setProperty("position_source", str3).setProperty("error_no", localizedMessage);
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.v("YoutubeDataAdapter", "logFail:" + property.build());
        }
        property.reportEvent();
        if (!h(f)) {
            this.a.logYoutubeDataAdapterFail(d, str, th);
            if (!NonFatalConsts.g(f)) {
                ProductionEnv.logException("YoutubeDataAdapterException", th);
            }
        }
    }

    public final boolean h(Throwable th) {
        String name = th.getClass().getName();
        if (!"java.io.InterruptedIOException".equals(name) && !"android.system.GaiException".equals(name) && !"libcore.io.GaiException".equals(name) && !"android.system.ErrnoException".equals(name)) {
            return false;
        }
        return true;
    }
}
