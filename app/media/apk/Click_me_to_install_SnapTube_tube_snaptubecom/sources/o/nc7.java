package o;

import android.text.TextUtils;
import com.phoenix.slog.SnapTubeLoggerManager;
import com.phoenix.slog.record.log.ILog;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import retrofit2.Response;
/* loaded from: classes3.dex */
public class nc7 {
    public static final fp4 c = fp4.h("application/octet-stream");
    public static final long d = TimeUnit.DAYS.toMillis(7);
    public zh6 a;
    public boolean b;

    public nc7(zh6 zh6Var, boolean z) {
        this.a = zh6Var;
        this.b = z;
    }

    public static long i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = Pattern.compile("Expires=(\\d{10})").matcher(str);
        if (!matcher.find() || TextUtils.isEmpty(matcher.group(1))) {
            return -1L;
        }
        return lc5.f(matcher.group(1), -1L);
    }

    public static boolean l(zh6 zh6Var) {
        if (di2.v(zh6Var.J()) && zh6Var.H() < 5 && System.currentTimeMillis() - zh6Var.G() < d) {
            return false;
        }
        return true;
    }

    public final boolean a(zh6 zh6Var) {
        try {
            String e = e(zh6Var);
            if (TextUtils.isEmpty(e)) {
                return false;
            }
            if (!z35.B(PhoenixApplication.y())) {
                zh6Var.F();
                return false;
            }
            Response<Void> execute = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).U().a(zh6Var.getUrl(), fi6.create(c, new File(e))).execute();
            di2.s(e);
            return execute.isSuccessful();
        } catch (IOException e2) {
            k();
            e2.printStackTrace();
            return false;
        } catch (Exception e3) {
            ProductionEnv.logException("SlogUploadException", e3);
            return false;
        }
    }

    public String b() {
        String L = this.a.L();
        L.hashCode();
        char c2 = 65535;
        switch (L.hashCode()) {
            case -1305289599:
                if (L.equals("extract")) {
                    c2 = 0;
                    break;
                }
                break;
            case -906336856:
                if (L.equals("search")) {
                    c2 = 1;
                    break;
                }
                break;
            case 165310754:
                if (L.equals("youtubeDataAdapter")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return c(this.a.K(), PluginId.SITE_EXTRACTOR.getCurrentVersion());
            case 1:
                return c(this.a.getUrl(), PluginId.VIDEO_SEARCH_ENGINE.getCurrentVersion());
            case 2:
                return d(this.a.getUrl(), "v1.0", PluginId.YOUTUBE_DATA_ADAPTER.getCurrentVersion());
            default:
                return null;
        }
    }

    public final String c(String str, String str2) {
        if (str2 == null) {
            str2 = "debugInLocal";
        }
        return str + "/" + str2;
    }

    public final String d(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "debugInLocal";
        }
        return str + "/" + str2 + "/" + str3;
    }

    public String e(zh6 zh6Var) {
        return m(zh6Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        nc7 nc7Var = (nc7) obj;
        zh6 zh6Var = this.a;
        if (zh6Var != null) {
            return zh6Var.equals(nc7Var.a);
        }
        if (nc7Var.a == null) {
            return true;
        }
        return false;
    }

    public final String f(zh6 zh6Var) {
        String I;
        if (!TextUtils.isEmpty(zh6Var.getUrl()) && TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) < i(zh6Var.getUrl())) {
            return zh6Var.getUrl();
        }
        if (!z35.B(PhoenixApplication.y())) {
            zh6Var.F();
            return "";
        }
        ho6 U = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).U();
        String L = zh6Var.L();
        String g = eb8.g(PhoenixApplication.y());
        String b = b();
        String fp4Var = c.toString();
        String g2 = g();
        if (zh6Var.I() == null) {
            I = "";
        } else {
            I = zh6Var.I();
        }
        try {
            Response<hk6> execute = U.b(L, g, b, fp4Var, g2, I).execute();
            if (execute.isSuccessful() && execute.body() != null) {
                zh6Var.M(execute.body().string());
                SnapTubeLoggerManager.Instance.updateReportWrapper(zh6Var);
                return zh6Var.getUrl();
            }
        } catch (IOException e) {
            k();
            e.printStackTrace();
        }
        return "";
    }

    public String g() {
        if ("youtubeDataAdapter".equals(this.a.L())) {
            String d2 = rh2.d(this.a.J());
            if (TextUtils.isEmpty(d2)) {
                return "";
            }
            return d2.replace(".log", "");
        }
        return null;
    }

    public final String h(String str, String str2) {
        return str + "/" + str2 + "_" + System.currentTimeMillis() + ".zip";
    }

    public int hashCode() {
        zh6 zh6Var = this.a;
        if (zh6Var != null) {
            return zh6Var.hashCode();
        }
        return 0;
    }

    public void j() {
        if (!no6.i(this.b)) {
            return;
        }
        if (di2.v(this.a.J()) && !l(this.a)) {
            this.a.N();
            zh6 zh6Var = this.a;
            zh6Var.M(f(zh6Var));
            if (TextUtils.isEmpty(this.a.getUrl())) {
                return;
            }
            if (a(this.a)) {
                di2.p(new File(this.a.J()).getParent());
                SnapTubeLoggerManager.Instance.clearReportWrapperByTag(this.a.K());
                return;
            } else if (l(this.a)) {
                SnapTubeLoggerManager.Instance.clearReportWrapper(this.a);
                return;
            } else {
                SnapTubeLoggerManager.Instance.updateReportWrapper(this.a);
                k();
                return;
            }
        }
        SnapTubeLoggerManager.Instance.clearReportWrapper(this.a);
    }

    public final void k() {
        SnapTubeLoggerManager.Instance.report(false, TimeUnit.MINUTES.toMillis(1L));
    }

    public final String m(zh6 zh6Var) {
        if (di2.v(zh6Var.J())) {
            String parent = new File(zh6Var.J()).getParent();
            String h = h(ILog.a0, zh6Var.K());
            ge9.d(parent, h, false);
            return h;
        }
        return "";
    }
}
