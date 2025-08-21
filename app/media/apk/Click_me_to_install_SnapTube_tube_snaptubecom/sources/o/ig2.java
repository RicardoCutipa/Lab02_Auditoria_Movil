package o;

import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.ReportPropertyBuilder;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Response;
/* loaded from: classes3.dex */
public class ig2 {
    public static final fp4 d = fp4.h("application/octet-stream");
    public static final long e = TimeUnit.DAYS.toMillis(7);
    public zh6 a;
    public boolean b;
    @Inject
    zf3 c;

    /* loaded from: classes3.dex */
    public interface a {
        void p(ig2 ig2Var);
    }

    public ig2(zh6 zh6Var, boolean z) {
        ((a) fb1.a(PhoenixApplication.y())).p(this);
        this.a = zh6Var;
        this.b = z;
    }

    public static long h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = Pattern.compile("Expires=(\\d{10})").matcher(str);
        if (!matcher.find() || TextUtils.isEmpty(matcher.group(1))) {
            return -1L;
        }
        return lc5.f(matcher.group(1), -1L);
    }

    public static boolean m(zh6 zh6Var) {
        if (di2.v(zh6Var.J()) && zh6Var.H() < 5 && System.currentTimeMillis() - zh6Var.G() < e) {
            return false;
        }
        return true;
    }

    public final void a(zh6 zh6Var) {
        SnapTubeLoggerManager.Instance.clearReportWrapper(zh6Var);
        if (!"fb_common".equals(zh6Var.K())) {
            di2.s(zh6Var.J());
        }
    }

    public final boolean b(zh6 zh6Var) {
        try {
            if (!z35.B(PhoenixApplication.y())) {
                zh6Var.F();
                return false;
            }
            String d2 = d(zh6Var);
            if (!di2.v(d2)) {
                di2.s(d2);
                return false;
            }
            boolean isSuccessful = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).U().a(zh6Var.getUrl(), fi6.create(d, new File(d2))).execute().isSuccessful();
            di2.s(d2);
            return isSuccessful;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        } finally {
            di2.s(null);
        }
    }

    public String c() {
        return "";
    }

    public String d(zh6 zh6Var) {
        return n(zh6Var);
    }

    public final String e(zh6 zh6Var) {
        String I;
        if (!TextUtils.isEmpty(zh6Var.getUrl()) && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) < h(zh6Var.getUrl())) {
            return zh6Var.getUrl();
        }
        if (!z35.B(PhoenixApplication.y())) {
            zh6Var.F();
            SnapTubeLoggerManager.Instance.updateReportWrapper(zh6Var);
            return "";
        }
        ho6 U = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).U();
        String g = eb8.g(PhoenixApplication.y());
        String c = c();
        String fp4Var = d.toString();
        String f = f();
        if (zh6Var.I() == null) {
            I = "";
        } else {
            I = zh6Var.I();
        }
        try {
            Response<hk6> execute = U.d("feedback", g, c, fp4Var, f, I).execute();
            if (execute.isSuccessful() && execute.body() != null) {
                JSONObject jSONObject = new JSONObject(execute.body().string());
                String string = jSONObject.getString("uploadUrl");
                String string2 = jSONObject.getString(Format.Fields.DOWNLOAD_URL);
                zh6Var.M(string);
                l(string2);
                SnapTubeLoggerManager.Instance.updateReportWrapper(zh6Var);
                return zh6Var.getUrl();
            }
        } catch (IOException | JSONException e2) {
            k();
            e2.printStackTrace();
        }
        return "";
    }

    public String f() {
        if ("youtubeDataAdapter".equals(this.a.L())) {
            String d2 = rh2.d(this.a.J());
            if (TextUtils.isEmpty(d2)) {
                return "";
            }
            return d2.replace(".log", "");
        }
        return null;
    }

    public final String g(String str, String str2) {
        return rh2.i(str, str2 + "_" + System.currentTimeMillis() + ".zip");
    }

    public void i() {
        if (this.a.H() > 5) {
            a(this.a);
        } else if (!no6.i(this.b)) {
        } else {
            if (di2.v(this.a.J()) && !m(this.a)) {
                this.a.N();
                zh6 zh6Var = this.a;
                zh6Var.M(e(zh6Var));
                if (TextUtils.isEmpty(this.a.getUrl())) {
                    return;
                }
                if (b(this.a)) {
                    if ("fb_common".equals(this.a.K())) {
                        di2.p(this.a.J());
                    } else {
                        di2.p(new File(this.a.J()).getParent());
                    }
                    SnapTubeLoggerManager.Instance.clearReportWrapperByTag(this.a.K());
                    j();
                    return;
                } else if (m(this.a)) {
                    a(this.a);
                    return;
                } else {
                    SnapTubeLoggerManager.Instance.updateReportWrapper(this.a);
                    k();
                    return;
                }
            }
            a(this.a);
        }
    }

    public final void j() {
        jt1 queryDownloadWrapperByFile = SnapTubeLoggerManager.Instance.queryDownloadWrapperByFile(this.a.J());
        if (queryDownloadWrapperByFile == null) {
            return;
        }
        nf3 property = new ReportPropertyBuilder().setEventName("Feedback").setProperty("action", "Ok").setProperty("type", queryDownloadWrapperByFile.H()).setProperty("log_download_url", queryDownloadWrapperByFile.F()).setProperty("event_url", queryDownloadWrapperByFile.G());
        StringBuilder sb = new StringBuilder();
        PluginId pluginId = PluginId.SITE_EXTRACTOR;
        sb.append(pluginId.getName());
        sb.append(":");
        sb.append(pluginId.getCurrentVersion());
        this.c.g(property.setProperty("plugin", sb.toString()).setProperty(SiteExtractLog.INFO_HOST, og8.j(queryDownloadWrapperByFile.G())));
    }

    public final void k() {
        SnapTubeLoggerManager.Instance.reportFeedbackLog(this.a.J(), TimeUnit.MINUTES.toMillis(1L));
    }

    public final void l(String str) {
        SnapTubeLoggerManager snapTubeLoggerManager;
        jt1 queryDownloadWrapperByFile;
        if (!TextUtils.isEmpty(str) && (queryDownloadWrapperByFile = (snapTubeLoggerManager = SnapTubeLoggerManager.Instance).queryDownloadWrapperByFile(this.a.J())) != null) {
            queryDownloadWrapperByFile.I(str);
            snapTubeLoggerManager.updateDownloadWrapper(queryDownloadWrapperByFile);
        }
    }

    public final String n(zh6 zh6Var) {
        if (di2.v(zh6Var.J())) {
            if ("fb_common".equals(zh6Var.K())) {
                String g = g(ILog.a0, zh6Var.K());
                ge9.d(zh6Var.J(), g, true);
                return g;
            }
            String g2 = g(ILog.a0, zh6Var.K());
            ge9.b(zh6Var.J(), g2);
            return g2;
        }
        return "";
    }
}
